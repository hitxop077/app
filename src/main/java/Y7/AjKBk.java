package Y7;

import com.paytmbank.commontools.bankcachemanager.data.model.entities.BankCacheDetailsEntity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AjKBk extends androidx.room.GU39Hcg {
    @Override // androidx.room.GU39Hcg
    public final void bind(subv8.LNd998w lNd998w, Object obj) {
        BankCacheDetailsEntity bankCacheDetailsEntity = (BankCacheDetailsEntity) obj;
        if (bankCacheDetailsEntity.getUniqueCacheKey() == null) {
            lNd998w.eImdmIyv(1);
        } else {
            lNd998w.mdZSo(1, bankCacheDetailsEntity.getUniqueCacheKey());
        }
        if (bankCacheDetailsEntity.getUrl() == null) {
            lNd998w.eImdmIyv(2);
        } else {
            lNd998w.mdZSo(2, bankCacheDetailsEntity.getUrl());
        }
        if (bankCacheDetailsEntity.getResponse() == null) {
            lNd998w.eImdmIyv(3);
        } else {
            lNd998w.mdZSo(3, bankCacheDetailsEntity.getResponse());
        }
        if (bankCacheDetailsEntity.getCacheExpiry() == null) {
            lNd998w.eImdmIyv(4);
        } else {
            lNd998w.sMxPLer(4, bankCacheDetailsEntity.getCacheExpiry().longValue());
        }
        lNd998w.sMxPLer(5, bankCacheDetailsEntity.getLastUpdatedAt());
        if (bankCacheDetailsEntity.getVertical() == null) {
            lNd998w.eImdmIyv(6);
        } else {
            lNd998w.mdZSo(6, bankCacheDetailsEntity.getVertical());
        }
        if (bankCacheDetailsEntity.getUserMobile() == null) {
            lNd998w.eImdmIyv(7);
        } else {
            lNd998w.mdZSo(7, bankCacheDetailsEntity.getUserMobile());
        }
        if (bankCacheDetailsEntity.getUniqueCacheKey() == null) {
            lNd998w.eImdmIyv(8);
        } else {
            lNd998w.mdZSo(8, bankCacheDetailsEntity.getUniqueCacheKey());
        }
    }

    @Override // androidx.room.GU39Hcg
    public final String createQuery() {
        return "UPDATE OR REPLACE `BankCacheDetailsEntity` SET `uniqueCacheKey` = ?,`url` = ?,`response` = ?,`cacheExpiry` = ?,`lastUpdatedAt` = ?,`vertical` = ?,`userMobile` = ? WHERE `uniqueCacheKey` = ?";
    }
}
