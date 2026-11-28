package Y7;

import com.paytmbank.commontools.appmanager.model.KeyValueModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Db8eU7XV extends androidx.room.JQAVH {
    @Override // androidx.room.JQAVH
    public final void bind(subv8.LNd998w lNd998w, Object obj) {
        KeyValueModel keyValueModel = (KeyValueModel) obj;
        if (keyValueModel.getKey() == null) {
            lNd998w.eImdmIyv(1);
        } else {
            lNd998w.mdZSo(1, keyValueModel.getKey());
        }
        if (keyValueModel.getValue() == null) {
            lNd998w.eImdmIyv(2);
        } else {
            lNd998w.mdZSo(2, keyValueModel.getValue());
        }
    }

    @Override // androidx.room.JQAVH
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `bankAppManagerTable` (`key`,`value`) VALUES (?,?)";
    }
}
