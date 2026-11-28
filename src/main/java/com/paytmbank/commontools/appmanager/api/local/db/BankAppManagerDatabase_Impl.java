package com.paytmbank.commontools.appmanager.api.local.db;

import Y7.CuakH3s9;
import Y7.ZnYtB8l;
import androidx.room.NUIvmoc;
import androidx.room.O0DWnU;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p012a8.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class BankAppManagerDatabase_Impl extends BankAppManagerDatabase {
    public volatile CuakH3s9 zDWsfFRp;

    @Override // androidx.room.Qq2TyU2J
    public final void clearAllTables() {
        performClear(false, "bankAppManagerTable");
    }

    @Override // androidx.room.Qq2TyU2J
    public final NUIvmoc createInvalidationTracker() {
        return new NUIvmoc(this, new HashMap(0), new HashMap(0), "bankAppManagerTable");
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

    @Override // com.paytmbank.commontools.appmanager.api.local.db.BankAppManagerDatabase
    public final ZnYtB8l jAM6dcNA() {
        CuakH3s9 cuakH3s9;
        if (this.zDWsfFRp != null) {
            return this.zDWsfFRp;
        }
        synchronized (this) {
            try {
                if (this.zDWsfFRp == null) {
                    this.zDWsfFRp = new CuakH3s9(this);
                }
                cuakH3s9 = this.zDWsfFRp;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cuakH3s9;
    }
}
