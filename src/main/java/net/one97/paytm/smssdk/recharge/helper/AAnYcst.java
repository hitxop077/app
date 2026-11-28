package net.one97.paytm.smssdk.recharge.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.JQAVH;
import p692wn.RechargeSmsData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    /* JADX INFO: renamed from: net.one97.paytm.smssdk.recharge.helper.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC2032AAnYcst {
        SENDER_REGEX_MATCH,
        DEFAULT_REGEX_MATCH;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EnumC2032AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        SENDER_FAIL,
        BODY_NEGATIVE_CHECK_FAIL,
        BODY_POSITIVE_CHECK_FAIL,
        DEFAULT_POSITIVE_REGEX_MISSING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public final p572sn.MY3jR aXYSYCVY(RechargeSmsData smsData, EnumC2032AAnYcst passReason) {
        Intrinsics.checkNotNullParameter(smsData, "smsData");
        Intrinsics.checkNotNullParameter(passReason, "passReason");
        return new p572sn.MY3jR("recharge_sms", "regex_match_success", "recharge_sms", passReason.name(), smsData.getSmsSenderID(), null);
    }

    public final p572sn.MY3jR eLbhX59K(RechargeSmsData smsData, String reason, boolean z10) {
        Intrinsics.checkNotNullParameter(smsData, "smsData");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new p572sn.MY3jR("recharge_sms", "sms_push_failed", "recharge_sms", reason, smsData.getSmsSenderID(), Boolean.valueOf(z10));
    }

    public final p572sn.MY3jR eszJ2B0a(RechargeSmsData smsData, MY3jR failReason) {
        Intrinsics.checkNotNullParameter(smsData, "smsData");
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        return new p572sn.MY3jR("recharge_sms", "regex_match_failed", "recharge_sms", failReason.name(), smsData.getSmsSenderID(), null);
    }

    public final void zDWsfFRp(p572sn.MY3jR pulseEvent) {
        Intrinsics.checkNotNullParameter(pulseEvent, "pulseEvent");
        JQAVH.eszJ2B0a.oyaOvpOs().sendPulseEvent(pulseEvent);
    }
}
