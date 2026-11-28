package p528r8;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.UvR31Td;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.ZKBAd;
import by9d0b1.MY3jR;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.utility.permission.VVpVRy;
import com.paytmbank.oauth.interfaces.DeviceBindingCallback;
import com.paytmbank.oauth.models.DeviceBindingError;
import com.paytmbank.oauth.viewmodel.BankOauthDeBVM;
import g13xi.W7Cnq5;
import java.util.Map;
import java.util.Objects;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.utils.SFConstants;
import p678w8.BgOcqi;
import p678w8.GMtmhHQ;
import p678w8.JQAVH;
import p678w8.LksRT6;
import p678w8.O5Z56VT6;
import p678w8.PGzD6265;
import p678w8.VI3TfJlk;
import p765z8.Bv3FS;
import p765z8.InitiateDebAPIModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000¥\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\b\u0007*\u0001k\u0018\u0000 o2\u00020\u0001:\u0001pB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J#\u0010\u0012\u001a\u00020\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010\fJ\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0004H\u0002¢\u0006\u0004\b,\u0010\u0003J\u001f\u00101\u001a\u00020\u00042\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0004H\u0002¢\u0006\u0004\b7\u0010\u0003J'\u0010;\u001a\u00020\u00042\u0006\u00108\u001a\u00020\t2\u0006\u00109\u001a\u00020\t2\u0006\u0010:\u001a\u00020\tH\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020\u00042\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u001f\u0010C\u001a\u00020\u00042\u0006\u0010A\u001a\u00020\t2\u0006\u0010B\u001a\u00020\tH\u0002¢\u0006\u0004\bC\u0010DJ#\u0010E\u001a\u00020\u00042\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\bE\u00102J\u0017\u0010H\u001a\u00020\u00042\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ\u0019\u0010K\u001a\u00020\u00042\b\u0010J\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\bK\u0010LJ+\u0010R\u001a\u00020Q2\u0006\u0010N\u001a\u00020M2\b\u0010P\u001a\u0004\u0018\u00010O2\b\u0010J\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\bR\u0010SJ!\u0010U\u001a\u00020\u00042\u0006\u0010T\u001a\u00020Q2\b\u0010J\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\bU\u0010VR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010a\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010d\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR.\u0010j\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\t g*\n\u0012\u0004\u0012\u00020\t\u0018\u00010f0f0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010n\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010m¨\u0006q"}, d2 = {"Lr8/GU39Hcg;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "<init>", "()V", "", "zqnm7T", "kNsovV", "nZA6mbkU", "gPR8wSDL", "", "permissionType", "bbm3Ae8Q", "(Ljava/lang/String;)V", "awwDYus", "cHqesYC", "Lkotlin/Function1;", "", "onPermission", "bPMWP", "(Lkotlin/jvm/functions/Function1;)V", "kizXFy", "xUx1Ru", "isUserAgree", "xdu68", "(Z)V", "Lcom/paytmbank/oauth/viewmodel/BankOauthDeBVM$AAnYcst;", "state", "l67YuttP", "(Lcom/paytmbank/oauth/viewmodel/BankOauthDeBVM$AAnYcst;)V", "iQdQxA", "oTNo2", "msg", "zHXKq7", "Lcom/paytmbank/oauth/viewmodel/BankOauthDeBVM$AAnYcst$LNd998w;", "proceedToSendExtra", "rVUZ0kT", "(Lcom/paytmbank/oauth/viewmodel/BankOauthDeBVM$AAnYcst$LNd998w;)V", "Lw8/AAnYcst;", "fragment", "b2Rm3GCi", "(Lw8/AAnYcst;)V", "Landroid/os/Bundle;", "egPsQi", "()Landroid/os/Bundle;", "k5jtefQd", "Lz8/W7Cnq5;", "initSmsData", "Lz8/Bv3FS;", "inputData", "nixfT0", "(Lz8/W7Cnq5;Lz8/Bv3FS;)V", "Lcom/paytmbank/oauth/viewmodel/BankOauthDeBVM$N1vNRFSd;", "debError", "aDAs2Wj", "(Lcom/paytmbank/oauth/viewmodel/BankOauthDeBVM$N1vNRFSd;)V", "eKMa02P", "ssId", "iccId", "carrier", "verQq", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/paytmbank/oauth/models/DeviceBindingError;", "errorType", "ii763sXT", "(Lcom/paytmbank/oauth/models/DeviceBindingError;)V", "errorCode", "errorMsg", "ujRx4Hw0", "(Ljava/lang/String;Ljava/lang/String;)V", "wfoNLtWI", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/paytmbank/oauth/viewmodel/BankOauthDeBVM;", "njNibPNp", "Lcom/paytmbank/oauth/viewmodel/BankOauthDeBVM;", "viewModel", "Lcom/paytmbank/oauth/interfaces/DeviceBindingCallback;", "vo5p9AUA", "Lcom/paytmbank/oauth/interfaces/DeviceBindingCallback;", "deviceBindingCallback", "gmzPK", "Z", "isUserCanceled", "zYD7SXW6", "Ljava/lang/String;", "canceledOnScreen", "Lby9d0b1/AAnYcst;", "", "kotlin.jvm.PlatformType", "xINpNt2d", "Lby9d0b1/AAnYcst;", "permissionRequest", "r8/GU39Hcg$AAnYcst", "fdmP9GD", "Lr8/GU39Hcg$AAnYcst;", "permissionDialogListener", "vskcqLTQ", "MY3jR", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GU39Hcg extends com.google.android.material.bottomsheet.RFQ3AA8 {

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final AAnYcst permissionDialogListener;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean isUserCanceled;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public BankOauthDeBVM viewModel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public DeviceBindingCallback deviceBindingCallback;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final by9d0b1.AAnYcst permissionRequest;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String canceledOnScreen = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements VI3TfJlk.AAnYcst {
        public AAnYcst() {
        }

        @Override // w8.VI3TfJlk.AAnYcst
        public void aXYSYCVY() {
            GU39Hcg.INSTANCE.aXYSYCVY("onCancelPermission");
            GU39Hcg.this.eKMa02P();
        }

        @Override // w8.VI3TfJlk.AAnYcst
        public void eszJ2B0a() {
            GU39Hcg.INSTANCE.aXYSYCVY("onGrantForPermission");
            GU39Hcg.this.kizXFy();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public LNd998w(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: r8.GU39Hcg$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GU39Hcg eLbhX59K(Bundle bundle, DeviceBindingCallback deviceBindingCallback) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            GU39Hcg gU39Hcg = new GU39Hcg();
            gU39Hcg.setArguments(bundle);
            gU39Hcg.deviceBindingCallback = deviceBindingCallback;
            return gU39Hcg;
        }

        public Companion() {
        }

        public final void aXYSYCVY(String str) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        public int label;

        public RFQ3AA8(Continuation continuation) {
            super(2, continuation);
        }

        public static final Unit invokeSuspend$lambda$1(final GU39Hcg gU39Hcg, final BankOauthDeBVM.AAnYcst aAnYcst) {
            GU39Hcg.INSTANCE.aXYSYCVY("debUIState: " + aAnYcst);
            if (aAnYcst instanceof BankOauthDeBVM.AAnYcst.MY3jR) {
                BankOauthDeBVM.AAnYcst.MY3jR mY3jR = (BankOauthDeBVM.AAnYcst.MY3jR) aAnYcst;
                if (mY3jR.aXYSYCVY()) {
                    gU39Hcg.isUserCanceled = true;
                    gU39Hcg.canceledOnScreen = mY3jR.eLbhX59K();
                    gU39Hcg.eKMa02P();
                }
            } else if (!(aAnYcst instanceof BankOauthDeBVM.AAnYcst.RFQ3AA8)) {
                gU39Hcg.bPMWP(new Function1() { // from class: r8.HicDZW
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GU39Hcg.RFQ3AA8.invokeSuspend$lambda$1$lambda$0(gU39Hcg, aAnYcst, ((Boolean) obj).booleanValue());
                    }
                });
            }
            return Unit.INSTANCE;
        }

        public static final Unit invokeSuspend$lambda$1$lambda$0(GU39Hcg gU39Hcg, BankOauthDeBVM.AAnYcst aAnYcst, boolean z10) {
            if (z10) {
                Intrinsics.checkNotNull(aAnYcst);
                gU39Hcg.l67YuttP(aAnYcst);
            }
            return Unit.INSTANCE;
        }

        public static final Unit invokeSuspend$lambda$2(GU39Hcg gU39Hcg, BankOauthDeBVM.XbU7b xbU7b) {
            GU39Hcg.INSTANCE.aXYSYCVY("permissionStateData: " + xbU7b);
            if (xbU7b instanceof BankOauthDeBVM.XbU7b.MY3jR) {
                gU39Hcg.xdu68(((BankOauthDeBVM.XbU7b.MY3jR) xbU7b).eszJ2B0a());
            } else if (xbU7b instanceof BankOauthDeBVM.XbU7b.RFQ3AA8) {
                gU39Hcg.iQdQxA();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GU39Hcg.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ZKBAd zKBAdI8UtiT;
            ZKBAd zKBAdVY04b;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BankOauthDeBVM bankOauthDeBVM = GU39Hcg.this.viewModel;
            if (bankOauthDeBVM != null && (zKBAdVY04b = bankOauthDeBVM.vY04b()) != null) {
                RkdvoZ viewLifecycleOwner = GU39Hcg.this.getViewLifecycleOwner();
                final GU39Hcg gU39Hcg = GU39Hcg.this;
                zKBAdVY04b.observe(viewLifecycleOwner, new LNd998w(new Function1() { // from class: r8.JQAVH
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return GU39Hcg.RFQ3AA8.invokeSuspend$lambda$1(gU39Hcg, (BankOauthDeBVM.AAnYcst) obj2);
                    }
                }));
            }
            BankOauthDeBVM bankOauthDeBVM2 = GU39Hcg.this.viewModel;
            if (bankOauthDeBVM2 != null && (zKBAdI8UtiT = bankOauthDeBVM2.i8UtiT()) != null) {
                RkdvoZ viewLifecycleOwner2 = GU39Hcg.this.getViewLifecycleOwner();
                final GU39Hcg gU39Hcg2 = GU39Hcg.this;
                zKBAdI8UtiT.observe(viewLifecycleOwner2, new LNd998w(new Function1() { // from class: r8.Lx1jI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return GU39Hcg.RFQ3AA8.invokeSuspend$lambda$2(gU39Hcg2, (BankOauthDeBVM.XbU7b) obj2);
                    }
                }));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public GU39Hcg() {
        by9d0b1.AAnYcst aAnYcstRegisterForActivityResult = registerForActivityResult(new bvyou.GU39Hcg(), new MY3jR() { // from class: r8.N1vNRFSd
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                GU39Hcg.eLTtT(this.eszJ2B0a, (Map) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(aAnYcstRegisterForActivityResult, "registerForActivityResult(...)");
        this.permissionRequest = aAnYcstRegisterForActivityResult;
        this.permissionDialogListener = new AAnYcst();
    }

    public static final void dtqdTx(DialogInterface dialogInterface) {
        View viewFindViewById;
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        Window window = bottomSheetDialog.getWindow();
        if (window != null && (viewFindViewById = window.findViewById(W7Cnq5.design_bottom_sheet)) != null) {
            viewFindViewById.setBackgroundResource(R.color.transparent);
        }
        View viewFindViewById2 = bottomSheetDialog.findViewById(W7Cnq5.design_bottom_sheet);
        if (viewFindViewById2 != null) {
            BottomSheetBehavior.from(viewFindViewById2).setState(3);
        }
    }

    public static final void eLTtT(GU39Hcg gU39Hcg, Map permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        for (Map.Entry entry : permissions.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            Objects.toString(key);
            Objects.toString(value);
        }
        Boolean bool = Boolean.FALSE;
        if (!((Boolean) permissions.getOrDefault("android.permission.READ_PHONE_STATE", bool)).booleanValue()) {
            gU39Hcg.zqnm7T();
            return;
        }
        if (!((Boolean) permissions.getOrDefault("android.permission.SEND_SMS", bool)).booleanValue()) {
            gU39Hcg.kNsovV();
            return;
        }
        if (!((Boolean) permissions.getOrDefault("android.permission.READ_SMS", bool)).booleanValue()) {
            gU39Hcg.gPR8wSDL();
            return;
        }
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "permission READ_PHONE_STATE|SEND_SMS|READ_SMS [true]", null, null, "MediatorParentFragment | permissionRequest[allowed]", 6, null);
        BankOauthDeBVM bankOauthDeBVM = gU39Hcg.viewModel;
        if (bankOauthDeBVM != null) {
            BankOauthDeBVM.p5ixf7A(bankOauthDeBVM, new BankOauthDeBVM.AAnYcst.LNd998w(false, null, null, null, 15, null), false, 2, null);
        }
    }

    public static final Unit eYV4OT(String str, GU39Hcg gU39Hcg) {
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "permission " + str + " not available", "onCancel", null, "MediatorParentFragment | forcePermissionDialog", 4, null);
        gU39Hcg.eKMa02P();
        return Unit.INSTANCE;
    }

    public static final Unit sxFvHXY(String str, GU39Hcg gU39Hcg) {
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "permission " + str + " not available", "onProceed", null, "MediatorParentFragment | forcePermissionDialog", 4, null);
        gU39Hcg.eKMa02P();
        return Unit.INSTANCE;
    }

    public static final Unit y2LsG(GU39Hcg gU39Hcg, boolean z10) {
        Companion companion = INSTANCE;
        companion.aXYSYCVY("init: permissionGranted " + z10);
        if (z10) {
            BankOauthDeBVM bankOauthDeBVM = gU39Hcg.viewModel;
            if (bankOauthDeBVM != null) {
                bankOauthDeBVM.vZ7b2();
            }
        } else {
            companion.aXYSYCVY("init: permissionGranted false");
        }
        return Unit.INSTANCE;
    }

    public final void aDAs2Wj(BankOauthDeBVM.N1vNRFSd debError) {
        if (debError instanceof BankOauthDeBVM.N1vNRFSd.C1272N1vNRFSd) {
            ii763sXT(DeviceBindingError.NETWORK_FAILED);
            return;
        }
        if (debError instanceof BankOauthDeBVM.N1vNRFSd.MY3jR) {
            ii763sXT(DeviceBindingError.AIRPLANE_MODE_ON);
            return;
        }
        if (debError instanceof BankOauthDeBVM.N1vNRFSd.XbU7b) {
            ii763sXT(DeviceBindingError.NETWORK_TIMEOUT);
            return;
        }
        if (debError instanceof BankOauthDeBVM.N1vNRFSd.W7Cnq5) {
            ii763sXT(DeviceBindingError.NO_SIM_CARD_FOUND);
            return;
        }
        if (debError instanceof BankOauthDeBVM.N1vNRFSd.GU39Hcg) {
            ii763sXT(DeviceBindingError.SIM_MISMATCH);
            return;
        }
        if (debError instanceof BankOauthDeBVM.N1vNRFSd.RFQ3AA8) {
            ii763sXT(DeviceBindingError.LIMIT_REACHED);
            return;
        }
        if (debError instanceof BankOauthDeBVM.N1vNRFSd.AAnYcst) {
            ii763sXT(DeviceBindingError.INTERVENE_FAIL);
            return;
        }
        if (debError instanceof BankOauthDeBVM.N1vNRFSd.LNd998w) {
            BankOauthDeBVM.N1vNRFSd.LNd998w lNd998w = (BankOauthDeBVM.N1vNRFSd.LNd998w) debError;
            verQq(lNd998w.zDWsfFRp(), lNd998w.eLbhX59K(), lNd998w.aXYSYCVY());
            return;
        }
        if (debError instanceof BankOauthDeBVM.N1vNRFSd.Lx1jI) {
            BankOauthDeBVM.N1vNRFSd.Lx1jI lx1jI = (BankOauthDeBVM.N1vNRFSd.Lx1jI) debError;
            ujRx4Hw0(lx1jI.aXYSYCVY(), lx1jI.eLbhX59K());
        } else if (debError instanceof BankOauthDeBVM.N1vNRFSd.HicDZW) {
            BankOauthDeBVM.N1vNRFSd.HicDZW hicDZW = (BankOauthDeBVM.N1vNRFSd.HicDZW) debError;
            wfoNLtWI(hicDZW.aXYSYCVY(), hicDZW.eLbhX59K());
        } else {
            if (!(debError instanceof BankOauthDeBVM.N1vNRFSd.JQAVH)) {
                throw new NoWhenBranchMatchedException();
            }
            ii763sXT(DeviceBindingError.UNDEFINED);
        }
    }

    public final void awwDYus(final String permissionType) {
        if (isAdded()) {
            C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "permission " + permissionType + " not available", null, null, "MediatorParentFragment | forcePermissionDialog", 6, null);
            C8.W7Cnq5.eszJ2B0a.dUI84(requireActivity(), new Function0() { // from class: r8.XbU7b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GU39Hcg.sxFvHXY(permissionType, this);
                }
            }, new Function0() { // from class: r8.W7Cnq5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GU39Hcg.eYV4OT(permissionType, this);
                }
            }, permissionType);
        }
    }

    public final void b2Rm3GCi(p678w8.AAnYcst fragment) {
        UvR31Td uvR31TdRtsRj = getChildFragmentManager().rtsRj();
        uvR31TdRtsRj.oyaOvpOs(p498q8.W7Cnq5.container, fragment);
        uvR31TdRtsRj.qLLw0g();
    }

    public final void bPMWP(Function1 onPermission) {
        if (isAdded()) {
            if (VVpVRy.zDWsfFRp(requireContext(), CollectionsKt.mutableListOf("android.permission.READ_PHONE_STATE", "android.permission.SEND_SMS", "android.permission.READ_SMS"))) {
                onPermission.invoke(Boolean.TRUE);
            } else {
                iQdQxA();
            }
        }
    }

    public final void bbm3Ae8Q(String permissionType) {
        if (isAdded()) {
            VI3TfJlk vI3TfJlkEszJ2B0a = VI3TfJlk.INSTANCE.eszJ2B0a(this.permissionDialogListener);
            setArguments(egPsQi());
            Bundle arguments = getArguments();
            if (arguments != null) {
                arguments.putString("permissionstate", permissionType);
            }
            UvR31Td uvR31TdRtsRj = getChildFragmentManager().rtsRj();
            uvR31TdRtsRj.ivfTYNl(vI3TfJlkEszJ2B0a, VI3TfJlk.class.getName());
            uvR31TdRtsRj.qLLw0g();
        }
    }

    public final void cHqesYC() {
        bPMWP(new Function1() { // from class: r8.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.y2LsG(this.njNibPNp, ((Boolean) obj).booleanValue());
            }
        });
    }

    public final void eKMa02P() {
        if (!isAdded() || requireActivity().isFinishing()) {
            return;
        }
        dismissAllowingStateLoss();
    }

    public final Bundle egPsQi() {
        return getArguments();
    }

    public final void gPR8wSDL() {
        INSTANCE.aXYSYCVY("validateReadSMSPermission");
        boolean zShouldShowRequestPermissionRationale = shouldShowRequestPermissionRationale("android.permission.READ_SMS");
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "permission READ_SMS [false]", "shouldShowRequestPermissionRationale [" + zShouldShowRequestPermissionRationale + "]", null, "MediatorParentFragment | validateReadSMSPermission", 4, null);
        if (zShouldShowRequestPermissionRationale) {
            bbm3Ae8Q("sms_state");
        } else {
            awwDYus("sms_state");
        }
    }

    public final void iQdQxA() {
        INSTANCE.aXYSYCVY("openConsentSheet");
        p678w8.VVpVRy vVpVRyEszJ2B0a = p678w8.VVpVRy.INSTANCE.eszJ2B0a();
        vVpVRyEszJ2B0a.setArguments(egPsQi());
        b2Rm3GCi(vVpVRyEszJ2B0a);
    }

    public final void ii763sXT(DeviceBindingError errorType) {
        p678w8.GU39Hcg gU39HcgAXYSYCVY = p678w8.GU39Hcg.INSTANCE.aXYSYCVY();
        gU39HcgAXYSYCVY.setArguments(egPsQi());
        Bundle arguments = gU39HcgAXYSYCVY.getArguments();
        if (arguments != null) {
            arguments.putSerializable("deb_error_type", errorType);
        }
        b2Rm3GCi(gU39HcgAXYSYCVY);
    }

    public final void k5jtefQd() {
        LksRT6 lksRT6EszJ2B0a = LksRT6.INSTANCE.eszJ2B0a();
        lksRT6EszJ2B0a.setArguments(egPsQi());
        b2Rm3GCi(lksRT6EszJ2B0a);
    }

    public final void kNsovV() {
        INSTANCE.aXYSYCVY("validateSendSMSPermission");
        boolean zShouldShowRequestPermissionRationale = shouldShowRequestPermissionRationale("android.permission.SEND_SMS");
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "permission SEND_SMS [false]", "shouldShowRequestPermissionRationale [" + zShouldShowRequestPermissionRationale + "]", null, "MediatorParentFragment | validateSendSMSPermission", 4, null);
        if (zShouldShowRequestPermissionRationale) {
            bbm3Ae8Q("sms_state");
        } else {
            awwDYus("sms_state");
        }
    }

    public final void kizXFy() {
        INSTANCE.aXYSYCVY("askForPermission");
        this.permissionRequest.aXYSYCVY(new String[]{"android.permission.READ_PHONE_STATE", "android.permission.SEND_SMS", "android.permission.READ_SMS"});
    }

    public final void l67YuttP(BankOauthDeBVM.AAnYcst state) {
        INSTANCE.aXYSYCVY("state: " + state.eszJ2B0a());
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "nextUIScreenState [" + state.eszJ2B0a() + "]", null, null, "MediatorParentFragment | nextUIScreenState", 6, null);
        if (state instanceof BankOauthDeBVM.AAnYcst.XbU7b) {
            oTNo2();
            return;
        }
        if (state instanceof BankOauthDeBVM.AAnYcst.GU39Hcg) {
            zHXKq7(((BankOauthDeBVM.AAnYcst.GU39Hcg) state).aXYSYCVY());
            return;
        }
        if (state instanceof BankOauthDeBVM.AAnYcst.LNd998w) {
            rVUZ0kT((BankOauthDeBVM.AAnYcst.LNd998w) state);
            return;
        }
        if (state instanceof BankOauthDeBVM.AAnYcst.N1vNRFSd) {
            k5jtefQd();
            return;
        }
        if (state instanceof BankOauthDeBVM.AAnYcst.W7Cnq5) {
            BankOauthDeBVM.AAnYcst.W7Cnq5 w7Cnq5 = (BankOauthDeBVM.AAnYcst.W7Cnq5) state;
            nixfT0(w7Cnq5.aXYSYCVY(), w7Cnq5.eLbhX59K());
        } else if (state instanceof BankOauthDeBVM.AAnYcst.C1271AAnYcst) {
            aDAs2Wj(((BankOauthDeBVM.AAnYcst.C1271AAnYcst) state).aXYSYCVY());
        }
    }

    public final void nZA6mbkU() {
        if (!isAdded() || requireActivity().isFinishing()) {
            return;
        }
        dismissAllowingStateLoss();
    }

    public final void nixfT0(InitiateDebAPIModel initSmsData, Bv3FS inputData) {
        BgOcqi bgOcqiAXYSYCVY = BgOcqi.INSTANCE.aXYSYCVY();
        Bundle bundleEgPsQi = egPsQi();
        if (bundleEgPsQi != null) {
            bundleEgPsQi.putString("key_extra_ssid", inputData.getSsId());
        }
        if (bundleEgPsQi != null) {
            bundleEgPsQi.putString("key_extra_icc_id", inputData.getIccId());
        }
        if (bundleEgPsQi != null) {
            bundleEgPsQi.putString("key_extra_carrier", inputData.getCarrier());
        }
        bgOcqiAXYSYCVY.setArguments(bundleEgPsQi);
        Bundle arguments = bgOcqiAXYSYCVY.getArguments();
        if (arguments != null) {
            arguments.putSerializable("key_extra_sms_data", initSmsData);
        }
        Bundle arguments2 = bgOcqiAXYSYCVY.getArguments();
        if (arguments2 != null) {
            arguments2.putSerializable("key_extra_verify_input_data", inputData);
        }
        b2Rm3GCi(bgOcqiAXYSYCVY);
    }

    public final void oTNo2() {
        JQAVH jqavhAXYSYCVY = JQAVH.INSTANCE.aXYSYCVY();
        jqavhAXYSYCVY.setArguments(egPsQi());
        b2Rm3GCi(jqavhAXYSYCVY);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        BankOauthDeBVM bankOauthDeBVM = (BankOauthDeBVM) new KpPYc30(this, new E8.MY3jR()).eszJ2B0a(BankOauthDeBVM.class);
        this.viewModel = bankOauthDeBVM;
        INSTANCE.aXYSYCVY("VM init in parent with instance " + bankOauthDeBVM);
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "", null, null, "MediatorParentFragment | onCreate", 6, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setCancelable(false);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: r8.RFQ3AA8
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    GU39Hcg.dtqdTx(dialogInterface);
                }
            });
        }
        View viewInflate = inflater.inflate(p498q8.GU39Hcg.fragment_dialog_login_parent, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        DeviceBindingCallback deviceBindingCallback;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        INSTANCE.aXYSYCVY("Parent dismiss isUserCanceled: " + this.isUserCanceled);
        if (this.isUserCanceled && (deviceBindingCallback = this.deviceBindingCallback) != null) {
            deviceBindingCallback.onFailure(true, this.canceledOnScreen, DeviceBindingError.POPUP_CLOSED);
        }
        nZA6mbkU();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        xUx1Ru();
        cHqesYC();
    }

    public final void rVUZ0kT(BankOauthDeBVM.AAnYcst.LNd998w proceedToSendExtra) {
        O5Z56VT6 o5z56vt6AXYSYCVY = O5Z56VT6.INSTANCE.aXYSYCVY();
        o5z56vt6AXYSYCVY.setArguments(egPsQi());
        Bundle arguments = o5z56vt6AXYSYCVY.getArguments();
        if (arguments != null) {
            if (proceedToSendExtra.zDWsfFRp()) {
                arguments.putBoolean("key_extra_init_deb_flag", true);
                arguments.putString("key_extra_ssid", proceedToSendExtra.ivfTYNl());
                arguments.putString("key_extra_icc_id", proceedToSendExtra.eLbhX59K());
                arguments.putString("key_extra_carrier", proceedToSendExtra.aXYSYCVY());
            } else {
                arguments.putBoolean("key_extra_init_deb_flag", false);
            }
        }
        b2Rm3GCi(o5z56vt6AXYSYCVY);
    }

    public final void ujRx4Hw0(String errorCode, String errorMsg) {
        GMtmhHQ gMtmhHQAXYSYCVY = GMtmhHQ.INSTANCE.aXYSYCVY();
        gMtmhHQAXYSYCVY.setArguments(egPsQi());
        Bundle arguments = gMtmhHQAXYSYCVY.getArguments();
        if (arguments != null) {
            arguments.putString("deb_error_code", errorCode);
        }
        Bundle arguments2 = gMtmhHQAXYSYCVY.getArguments();
        if (arguments2 != null) {
            arguments2.putString("deb_error_msg", errorMsg);
        }
        b2Rm3GCi(gMtmhHQAXYSYCVY);
    }

    public final void verQq(String ssId, String iccId, String carrier) {
        p678w8.GU39Hcg gU39HcgAXYSYCVY = p678w8.GU39Hcg.INSTANCE.aXYSYCVY();
        gU39HcgAXYSYCVY.setArguments(egPsQi());
        Bundle arguments = gU39HcgAXYSYCVY.getArguments();
        if (arguments != null) {
            arguments.putString("key_extra_ssid", ssId);
        }
        Bundle arguments2 = gU39HcgAXYSYCVY.getArguments();
        if (arguments2 != null) {
            arguments2.putString("key_extra_icc_id", iccId);
        }
        Bundle arguments3 = gU39HcgAXYSYCVY.getArguments();
        if (arguments3 != null) {
            arguments3.putString("key_extra_carrier", carrier);
        }
        Bundle arguments4 = gU39HcgAXYSYCVY.getArguments();
        if (arguments4 != null) {
            arguments4.putSerializable("deb_error_type", DeviceBindingError.DUAL_SIM_MISMATCH);
        }
        b2Rm3GCi(gU39HcgAXYSYCVY);
    }

    public final void wfoNLtWI(InitiateDebAPIModel initSmsData, Bv3FS inputData) {
        PGzD6265 pGzD6265AXYSYCVY = PGzD6265.INSTANCE.aXYSYCVY();
        pGzD6265AXYSYCVY.setArguments(egPsQi());
        Bundle arguments = pGzD6265AXYSYCVY.getArguments();
        if (arguments != null) {
            arguments.putSerializable("key_extra_sms_data", initSmsData);
        }
        Bundle arguments2 = pGzD6265AXYSYCVY.getArguments();
        if (arguments2 != null) {
            arguments2.putSerializable("key_extra_verify_input_data", inputData);
        }
        b2Rm3GCi(pGzD6265AXYSYCVY);
    }

    public final void xUx1Ru() {
        INSTANCE.aXYSYCVY("VM register in Parent");
        Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new RFQ3AA8(null), 3, null);
    }

    public final void xdu68(boolean isUserAgree) {
        if (isUserAgree) {
            kizXFy();
        }
    }

    public final void zHXKq7(String msg) {
        DeviceBindingCallback deviceBindingCallback = this.deviceBindingCallback;
        if (deviceBindingCallback != null) {
            Bundle bundle = new Bundle();
            bundle.putString("key_extra_deb_success_msg", msg);
            deviceBindingCallback.onSuccess(bundle);
        }
        this.isUserCanceled = false;
        eKMa02P();
    }

    public final void zqnm7T() {
        INSTANCE.aXYSYCVY("validatePhonePermission");
        boolean zShouldShowRequestPermissionRationale = shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE");
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "permission READ_PHONE_STATE [false]", "shouldShowRequestPermissionRationale [" + zShouldShowRequestPermissionRationale + "]", null, "MediatorParentFragment | validatePhonePermission", 4, null);
        if (zShouldShowRequestPermissionRationale) {
            bbm3Ae8Q("phone_state");
        } else {
            awwDYus("phone_state");
        }
    }
}
