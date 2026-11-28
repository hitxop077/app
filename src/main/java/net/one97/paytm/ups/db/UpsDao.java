package net.one97.paytm.ups.db;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0016\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tH'J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\tH'J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\f\u001a\u00020\rH'J\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H'J\b\u0010\u0011\u001a\u00020\u0007H'¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/ups/db/UpsDao;", "", "insertConsent", "", "consent", "Lnet/one97/paytm/ups/db/ConsentItem;", "insertConsentList", "", "consentList", "", "getAllAvailableConsent", "getConsent", "consentKey", "", "getConsentNeededToSyncWithServer", "syncedWithServer", "", "deleteTable", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface UpsDao {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ List getConsentNeededToSyncWithServer$default(UpsDao upsDao, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getConsentNeededToSyncWithServer");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return upsDao.getConsentNeededToSyncWithServer(z10);
        }
    }

    void deleteTable();

    List<ConsentItem> getAllAvailableConsent();

    List<ConsentItem> getConsent(String consentKey);

    List<ConsentItem> getConsentNeededToSyncWithServer(boolean syncedWithServer);

    long insertConsent(ConsentItem consent);

    void insertConsentList(List<ConsentItem> consentList);
}
