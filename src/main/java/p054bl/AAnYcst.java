package p054bl;

import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.postpaymentsdk.share.model.ShareMediaFlowModel;
import net.one97.paytm.postpaymentsdk.util.O5Z56VT6;
import p297jl.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final boolean eszJ2B0a(ShareMediaFlowModel data, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(data, "data");
        String userPhone = data.getUserPhone();
        if (userPhone != null) {
            userPhone.length();
        }
        XbU7b.eszJ2B0a.osx7Pl0E(data.getUserPhone());
        data.getIsSelfTransfer();
        net.one97.paytm.postpaymentsdk.share.util.AAnYcst.MY3jR mY3jR = net.one97.paytm.postpaymentsdk.share.util.AAnYcst.eszJ2B0a;
        mY3jR.eszJ2B0a(fragmentActivity);
        if (fragmentActivity != null) {
            O5Z56VT6.eszJ2B0a.r1Qlf(fragmentActivity, "com.whatsapp");
        }
        data.getIsNormalFlow();
        String userPhone2 = data.getUserPhone();
        if (userPhone2 == null || userPhone2.length() == 0 || data.getIsSelfTransfer() || !mY3jR.eszJ2B0a(fragmentActivity)) {
            return false;
        }
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type android.content.Context");
        return o5z56vt6.r1Qlf(fragmentActivity, "com.whatsapp") && !data.getIsNormalFlow();
    }
}
