package p361ln;

import Ac.HicDZW;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.consent.LNd998w;
import p482pn.ConsentMetaData;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lln/N1vNRFSd;", "Lln/LNd998w;", "Lnet/one97/paytm/smssdk/consent/LNd998w;", "listener", "<init>", "(Lnet/one97/paytm/smssdk/consent/LNd998w;)V", "()V", "", "yhZm6", "()I", "zigsCJW", "MY3jR", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N1vNRFSd extends LNd998w {

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ln.N1vNRFSd$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(FragmentActivity activity, ConsentMetaData consentMetaData, LNd998w listener) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(consentMetaData, "consentMetaData");
            Intrinsics.checkNotNullParameter(listener, "listener");
            N1vNRFSd n1vNRFSd = new N1vNRFSd(listener);
            Bundle bundle = new Bundle();
            bundle.putSerializable("key_extra_sms_consent_meta", consentMetaData);
            n1vNRFSd.setArguments(bundle);
            if (!Intrinsics.areEqual(Thread.currentThread().getName(), SFMiYa.URL_TYPE_MAIN)) {
                n1vNRFSd.show(activity.getSupportFragmentManager(), "SeekConsentDialogFragment");
                return;
            }
            Thread.currentThread().getName();
            try {
                n1vNRFSd.showNow(activity.getSupportFragmentManager(), "SeekConsentDialogFragment");
            } catch (IllegalStateException e10) {
                e10.getMessage();
                HicDZW.zDWsfFRp(e10);
                n1vNRFSd.show(activity.getSupportFragmentManager(), "SeekConsentDialogFragment");
            }
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(LNd998w listener) {
        super(listener);
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // p361ln.LNd998w
    public int yhZm6() {
        return net.one97.paytm.smssdk.N1vNRFSd.consent_bottom_sheet_layout;
    }

    public N1vNRFSd() {
        this(W7Cnq5.eszJ2B0a.eszJ2B0a());
    }
}
