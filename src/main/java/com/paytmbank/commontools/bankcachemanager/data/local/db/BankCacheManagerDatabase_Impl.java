package com.paytmbank.commontools.bankcachemanager.data.local.db;

import Y7.CPitRVD;
import Y7.LzHtV;
import androidx.room.NUIvmoc;
import androidx.room.O0DWnU;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p042b8.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class BankCacheManagerDatabase_Impl extends BankCacheManagerDatabase {
    public volatile LzHtV zDWsfFRp;

    @Override // androidx.room.Qq2TyU2J
    public final void clearAllTables() {
        performClear(false, "BankCacheDetailsEntity");
    }

    @Override // androidx.room.Qq2TyU2J
    public final NUIvmoc createInvalidationTracker() {
        return new NUIvmoc(this, new HashMap(0), new HashMap(0), "BankCacheDetailsEntity");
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
        map.put(CPitRVD.class, Collections.EMPTY_LIST);
        return map;
    }

    @Override // com.paytmbank.commontools.bankcachemanager.data.local.db.BankCacheManagerDatabase
    public final CPitRVD rJCQt16() {
        LzHtV lzHtV;
        if (this.zDWsfFRp != null) {
            return this.zDWsfFRp;
        }
        synchronized (this) {
            try {
                if (this.zDWsfFRp == null) {
                    this.zDWsfFRp = new LzHtV(this);
                }
                lzHtV = this.zDWsfFRp;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return lzHtV;
    }
}
