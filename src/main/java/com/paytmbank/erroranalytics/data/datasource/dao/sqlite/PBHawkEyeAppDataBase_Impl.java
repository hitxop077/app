package com.paytmbank.erroranalytics.data.datasource.dao.sqlite;

import androidx.room.NUIvmoc;
import androidx.room.O0DWnU;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p254i8.IJQvNt;
import p254i8.ZnYtB8l;
import p284j8.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PBHawkEyeAppDataBase_Impl extends PBHawkEyeAppDataBase {
    public volatile IJQvNt eLbhX59K;

    @Override // androidx.room.Qq2TyU2J
    public final void clearAllTables() {
        performClear(false, "PBHawkEyeEvent");
    }

    @Override // androidx.room.Qq2TyU2J
    public final NUIvmoc createInvalidationTracker() {
        return new NUIvmoc(this, new HashMap(0), new HashMap(0), "PBHawkEyeEvent");
    }

    @Override // androidx.room.Qq2TyU2J
    public final O0DWnU createOpenDelegate() {
        return new AAnYcst(this);
    }

    @Override // androidx.room.Qq2TyU2J
    public final List getAutoMigrations(Map map) {
        return new ArrayList();
    }

    @Override // androidx.room.Qq2TyU2J
    public final Set getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.Qq2TyU2J
    public final Map getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(ZnYtB8l.class, Collections.EMPTY_LIST);
        return map;
    }

    @Override // com.paytmbank.erroranalytics.data.datasource.dao.sqlite.PBHawkEyeAppDataBase
    public final ZnYtB8l jAM6dcNA() {
        IJQvNt iJQvNt;
        if (this.eLbhX59K != null) {
            return this.eLbhX59K;
        }
        synchronized (this) {
            try {
                if (this.eLbhX59K == null) {
                    this.eLbhX59K = new IJQvNt(this);
                }
                iJQvNt = this.eLbhX59K;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iJQvNt;
    }
}
