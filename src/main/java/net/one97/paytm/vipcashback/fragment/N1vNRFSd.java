package net.one97.paytm.vipcashback.fragment;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000f\b'\u0018\u0000 ;2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H$¢\u0006\u0004\b\n\u0010\u0003J\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010!\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R$\u0010'\u001a\u0004\u0018\u00010\u000f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\u0012R\"\u0010-\u001a\u00020\u00178\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010\u001aR$\u00105\u001a\u0004\u0018\u00010.8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010:\u001a\u0004\u0018\u00010\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b6\u0010\u001e\u001a\u0004\b7\u0010 \"\u0004\b8\u00109¨\u0006="}, d2 = {"Lnet/one97/paytm/vipcashback/fragment/N1vNRFSd;", "Lsd/HicDZW;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onActivityCreated", "initUI", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "zECWbFJ", "(Lcom/paytm/network/model/NetworkCustomError;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lcom/paytm/network/CJRCommonNetworkCall;", "networkCall", "tGEOvI2", "(Lcom/paytm/network/CJRCommonNetworkCall;)V", "", "showLoader", "wPmIc", "(Z)V", "", "kotlin.jvm.PlatformType", "njNibPNp", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", RkpDetection.RKP_TAG, "vo5p9AUA", "Landroid/content/Context;", "mEx3H", "()Landroid/content/Context;", "setMContext", "mContext", "gmzPK", "Z", "fNlKEW8", "()Z", "oXxpXY", "loadOnCreate", "Landroidx/appcompat/app/AppCompatActivity;", "zYD7SXW6", "Landroidx/appcompat/app/AppCompatActivity;", "k1LND7E1", "()Landroidx/appcompat/app/AppCompatActivity;", "setMActivity", "(Landroidx/appcompat/app/AppCompatActivity;)V", "mActivity", "xINpNt2d", "lF33E", "oBgel", "(Ljava/lang/String;)V", "offerTagVal", "fdmP9GD", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class N1vNRFSd extends p562sd.HicDZW {
    public static boolean pz7TsV;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean loadOnCreate;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String TAG = getClass().getSimpleName();

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Context mContext;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String offerTagVal;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public AppCompatActivity mActivity;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int vskcqLTQ = 8;

    /* JADX INFO: renamed from: net.one97.paytm.vipcashback.fragment.N1vNRFSd$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(boolean z10) {
            N1vNRFSd.pz7TsV = z10;
        }

        public final boolean eszJ2B0a() {
            return N1vNRFSd.pz7TsV;
        }

        public Companion() {
        }
    }

    public static /* synthetic */ void dxmdhl6(N1vNRFSd n1vNRFSd, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadData");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        n1vNRFSd.wPmIc(z10);
    }

    /* JADX INFO: renamed from: fNlKEW8, reason: from getter */
    public final boolean getLoadOnCreate() {
        return this.loadOnCreate;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public abstract void initUI();

    /* JADX INFO: renamed from: k1LND7E1, reason: from getter */
    public final AppCompatActivity getMActivity() {
        return this.mActivity;
    }

    /* JADX INFO: renamed from: lF33E, reason: from getter */
    public final String getOfferTagVal() {
        return this.offerTagVal;
    }

    /* JADX INFO: renamed from: mEx3H, reason: from getter */
    public final Context getMContext() {
        return this.mContext;
    }

    public final void oBgel(String str) {
        this.offerTagVal = str;
    }

    public final void oXxpXY(boolean z10) {
        this.loadOnCreate = z10;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.mContext = getActivity();
        initUI();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ssvz6b3.MY3jR.aXYSYCVY(context);
        if (context instanceof AppCompatActivity) {
            this.mActivity = (AppCompatActivity) context;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setHasOptionsMenu(true);
    }

    public void tGEOvI2(CJRCommonNetworkCall networkCall) {
        Intrinsics.checkNotNullParameter(networkCall, "networkCall");
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        Context context = this.mContext;
        Intrinsics.checkNotNull(context);
        companion.pwNLHN6(context, networkCall, false);
    }

    public abstract void wPmIc(boolean showLoader);

    public final void zECWbFJ(NetworkCustomError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (isAdded()) {
            CommonMethods.Companion.e13FQ6(CommonMethods.eszJ2B0a, error, this.mActivity, null, null, 12, null);
        }
    }
}
