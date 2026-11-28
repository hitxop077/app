package p571sm;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import izbzua8.MY3jR;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.referral.model.RkdvoZ;
import p632um.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class XR9Xco extends MY3jR {
    public Bundle bBHqyf;
    public ArrayList ca3iT;
    public FragmentActivity i2VlO;
    public RkdvoZ zigsCJW;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XR9Xco(FragmentActivity fragmentActivity, RkdvoZ referralsInfo, ArrayList bonusArray, Bundle bundle) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(referralsInfo, "referralsInfo");
        Intrinsics.checkNotNullParameter(bonusArray, "bonusArray");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.i2VlO = fragmentActivity;
        this.zigsCJW = referralsInfo;
        this.ca3iT = bonusArray;
        this.bBHqyf = bundle;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.zigsCJW.getReferral_status_types().size();
    }

    @Override // izbzua8.MY3jR
    public Fragment qLLw0g(int i10) {
        XbU7b.Companion companion = XbU7b.INSTANCE;
        net.one97.paytm.referral.model.XR9Xco xR9Xco = this.zigsCJW.getReferral_status_types().get(i10);
        Intrinsics.checkNotNullExpressionValue(xR9Xco, "get(...)");
        return companion.eszJ2B0a(xR9Xco, this.ca3iT, this.bBHqyf);
    }
}
