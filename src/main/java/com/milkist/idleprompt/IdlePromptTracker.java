/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.SnapshotMutationPolicy
 *  androidx.compose.runtime.SnapshotStateKt
 *  com.corrodinggames.rts.game.Team
 *  com.corrodinggames.rts.game.units.MovementType
 *  com.corrodinggames.rts.game.units.OrderableUnit
 *  com.corrodinggames.rts.game.units.Unit
 *  com.corrodinggames.rts.game.units.UnitTypeInterface
 *  com.corrodinggames.rts.gameFramework.GameEngine
 *  com.corrodinggames.rts.gameFramework.GameObject
 */
package com.milkist.idleprompt;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import com.corrodinggames.rts.game.Team;
import com.corrodinggames.rts.game.units.MovementType;
import com.corrodinggames.rts.game.units.OrderableUnit;
import com.corrodinggames.rts.game.units.Unit;
import com.corrodinggames.rts.game.units.UnitTypeInterface;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.GameObject;
import com.milkist.idleprompt.IdlePromptSettings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class IdlePromptTracker {
    private static final MutableState<String> DISPLAY_STATE = SnapshotStateKt.mutableStateOf((Object)"\u6682\u65e0\u53d1\u5446\u5355\u4f4d", (SnapshotMutationPolicy)SnapshotStateKt.structuralEqualityPolicy());
    private static final MutableState<List<Entry>> DISPLAY_ENTRIES = SnapshotStateKt.mutableStateOf(Collections.emptyList(), (SnapshotMutationPolicy)SnapshotStateKt.structuralEqualityPolicy());
    private static String lastHudSignature = "";
    private static long lastIconRefreshWallClock = 0L;
    private static final Map<Long, Long> STILL_SINCE = new HashMap<Long, Long>();
    private static final Map<String, Entry> GROUPS = new LinkedHashMap<String, Entry>();
    private static long lastSample = -1L;
    private static long lastAlert = -1L;
    private static volatile long jumpUnitId = -1L;

    public static void updateHudState() {
        try {
            boolean bl;
            String string = IdlePromptTracker.displayText();
            DISPLAY_STATE.setValue(string);
            List<Entry> list = IdlePromptTracker.snapshot();
            StringBuilder stringBuilder = new StringBuilder();
            for (Entry entry : list) {
                stringBuilder.append(entry.key).append('#').append(entry.count).append('#').append(entry.firstUnit).append(';');
            }
            String string2 = stringBuilder.toString();
            long l = System.currentTimeMillis();
            boolean bl2 = !string2.equals(lastHudSignature);
            boolean bl3 = bl = !list.isEmpty() && l - lastIconRefreshWallClock >= 250L;
            if (bl2 || bl) {
                lastHudSignature = string2;
                DISPLAY_ENTRIES.setValue(Collections.unmodifiableList(new ArrayList<Entry>(list)));
                if (bl) {
                    lastIconRefreshWallClock = l;
                }
            }
        }
        catch (Throwable throwable) {
            IdlePromptSettings.log("\u66f4\u65b0\u53d1\u5446\u63d0\u793a\u5668\u663e\u793a\u72b6\u6001\u5931\u8d25", throwable);
        }
    }

    public static String observedDisplayText() {
        return (String)DISPLAY_STATE.getValue();
    }

    public static List<Entry> observedEntries() {
        return (List)DISPLAY_ENTRIES.getValue();
    }

    public static synchronized List<Entry> snapshot() {
        if (!IdlePromptSettings.enabled) {
            STILL_SINCE.clear();
            GROUPS.clear();
            lastHudSignature = "";
            lastAlert = -1L;
            jumpUnitId = -1L;
            return Collections.emptyList();
        }
        try {
            GameEngine gameEngine = GameEngine.getInstance();
            if (gameEngine == null || gameEngine.playerTeam == null) {
                return Collections.emptyList();
            }
            long l = gameEngine.gameTimeMillis;
            if (lastSample == l) {
                return new ArrayList<Entry>(GROUPS.values());
            }
            lastSample = l;
            HashSet<Long> hashSet = new HashSet<Long>();
            GROUPS.clear();
            Unit[] unitArray = Unit.unitList.items();
            int n = Unit.unitList.size;
            for (int i = 0; i < n; ++i) {
                boolean bl;
                Unit unit = unitArray[i];
                if (unit == null || unit.removed || unit.dead || unit.isVirtualUnit() || unit.team != gameEngine.playerTeam || unit.transportedBy != null) continue;
                MovementType movementType = unit.getMovementType();
                if (movementType == null || movementType == MovementType.NONE || movementType == MovementType.BUILDING) {
                    STILL_SINCE.remove(unit.id);
                    continue;
                }
                hashSet.add(unit.id);
                if (unit instanceof OrderableUnit && ((OrderableUnit)unit).getWaypointCount() > 0) {
                    STILL_SINCE.remove(unit.id);
                    continue;
                }
                boolean bl2 = bl = !unit.isMoving && Math.abs(unit.speedX) < 0.015f && Math.abs(unit.speedY) < 0.015f;
                if (!bl) {
                    STILL_SINCE.remove(unit.id);
                    continue;
                }
                Long l2 = STILL_SINCE.get(unit.id);
                if (l2 == null) {
                    l2 = l;
                    STILL_SINCE.put(unit.id, l2);
                }
                if ((float)(l - l2) < IdlePromptSettings.idleSeconds * 1000.0f) continue;
                UnitTypeInterface unitTypeInterface = unit.getUnitTypeInterface();
                String string = unitTypeInterface == null ? unit.getClass().getName() : unitTypeInterface.getInternalName();
                String string2 = unitTypeInterface == null ? unit.getClass().getSimpleName() : unitTypeInterface.getDisplayName();
                Entry entry = GROUPS.get(string);
                if (entry == null) {
                    GROUPS.put(string, new Entry(string, string2, unitTypeInterface, unit.team, unit.id));
                    continue;
                }
                ++entry.count;
            }
            STILL_SINCE.keySet().retainAll(hashSet);
            if (!GROUPS.isEmpty()) {
                lastAlert = l;
            }
            if (!IdlePromptSettings.alwaysVisible && (lastAlert < 0L || (float)(l - lastAlert) > IdlePromptSettings.durationSeconds * 1000.0f)) {
                return Collections.emptyList();
            }
            ArrayList<Entry> arrayList = new ArrayList<Entry>(GROUPS.values());
            if (arrayList.size() > IdlePromptSettings.maxRows) {
                return new ArrayList<Entry>(arrayList.subList(0, IdlePromptSettings.maxRows));
            }
            if (!arrayList.isEmpty()) {
                jumpUnitId = arrayList.get((int)0).firstUnit;
            }
            return arrayList;
        }
        catch (Throwable throwable) {
            IdlePromptSettings.log("\u626b\u63cf\u53d1\u5446\u5355\u4f4d\u65f6\u53d1\u751f\u5f02\u5e38", throwable);
            return Collections.emptyList();
        }
    }

    public static void jumpToFirstIdleUnit() {
        try {
            if (!IdlePromptSettings.mouseInteraction || jumpUnitId < 0L) {
                return;
            }
            Unit unit = GameObject.getUnitFromId((long)jumpUnitId, (boolean)false);
            if (unit != null) {
                GameEngine.getInstance().centerCameraOn(unit.x, unit.y);
            }
        }
        catch (Throwable throwable) {
            IdlePromptSettings.log("\u8df3\u8f6c\u5230\u53d1\u5446\u5355\u4f4d\u5931\u8d25", throwable);
        }
    }

    public static String displayText() {
        if (!IdlePromptSettings.enabled) {
            return "";
        }
        List<Entry> list = IdlePromptTracker.snapshot();
        if (list.isEmpty()) {
            return "\u6682\u65e0\u53d1\u5446\u5355\u4f4d";
        }
        StringBuilder stringBuilder = new StringBuilder();
        int n = 0;
        for (Entry entry : list) {
            if (n++ > 0) {
                stringBuilder.append('\n');
            }
            stringBuilder.append(entry.name).append("  \u00d7").append(entry.count);
        }
        return stringBuilder.toString();
    }

    public static final class Entry {
        public final String key;
        public final String name;
        public final UnitTypeInterface type;
        public final Team team;
        public int count;
        public long firstUnit;

        Entry(String string, String string2, UnitTypeInterface unitTypeInterface, Team team, long l) {
            this.key = string;
            this.name = string2;
            this.type = unitTypeInterface;
            this.team = team;
            this.firstUnit = l;
            this.count = 1;
        }
    }
}

