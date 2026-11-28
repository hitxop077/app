package net.one97.paytm.utils;

import com.paytm.android.chat.work.DBCleanUpWorker;
import com.paytm.contactsSdk.workManager.ContactsSyncWorker;
import com.paytm.contactsSdk.workManager.HealthApiWorker;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.passbook.syncmanager.app.UTHSyncManagerWorker;
import net.one97.paytm.recharge.common.utils.CJRRecentsLazyLoader;
import net.one97.paytm.smssdk.workman.SmsProcessWorker;
import net.one97.paytm.storefront.FireSignalOnFinishWork;
import net.one97.paytm.storefront.RemoveExpireItemWork;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class B7jyquGm implements p222h7.RFQ3AA8 {
    @Override // p222h7.RFQ3AA8
    public boolean aXYSYCVY() {
        return Ad.AAnYcst.eszJ2B0a.zDWsfFRp();
    }

    @Override // p222h7.RFQ3AA8
    public Map eszJ2B0a() {
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to(SmsProcessWorker.class.getName(), p376m7.MY3jR.SMS_SDK_PERIODIC.getUniqueName()), TuplesKt.to(HealthApiWorker.class.getName(), p376m7.MY3jR.HEALTH_API_SYNC_WORKER_COMS.getUniqueName()), TuplesKt.to(ContactsSyncWorker.class.getName(), p376m7.MY3jR.CONTACTS_SYNC_WORKER_COMS.getUniqueName()), TuplesKt.to(RemoveExpireItemWork.class.getName(), p376m7.MY3jR.REMOVE_EXPIRED_ITEM.getUniqueName()), TuplesKt.to(CJRRecentsLazyLoader.class.getName(), p376m7.MY3jR.RECHARGE_RECENTS.getUniqueName()), TuplesKt.to(DBCleanUpWorker.class.getName(), p376m7.MY3jR.CHAT_DB_CLEANUP.getUniqueName()), TuplesKt.to(UTHSyncManagerWorker.class.getName(), p376m7.MY3jR.PASSBOOK_SYNC_MANAGER.getUniqueName()), TuplesKt.to(FireSignalOnFinishWork.class.getName(), p376m7.MY3jR.FIRE_SIGNAL_ON_FINISH.getUniqueName()));
        Objects.toString(mapMapOf);
        return mapMapOf;
    }

    @Override // p222h7.RFQ3AA8
    public boolean getBoolean(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().mK94T(key, z10);
    }

    @Override // p222h7.RFQ3AA8
    public String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().mO2eijT(key);
    }

    @Override // p222h7.RFQ3AA8
    public String getString(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(key, defaultValue);
        Intrinsics.checkNotNullExpressionValue(strKHUok5hr, "getString(...)");
        return strKHUok5hr;
    }
}
