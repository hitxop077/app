package net.one97.paytm.upi.onboarding.profile.setpin.view;

import Hj.AXWzg4r;
import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import Nj.UpiBankAccount;
import Nj.UpiRefreshAccountRespDetails;
import Nj.UpiRefreshAccountResponse;
import Yn.U080F;
import Yn.VVpVRy;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LksRT6;
import androidx.recyclerview.widget.RecyclerView;
import bvyou.JQAVH;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.IMpOqqn;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.onboarding.view.UpiPluginMblCongratsActivity;
import net.one97.paytm.pluginupi.selectbank.data.models.UpiPluginLogoDisplayInfo;
import net.one97.paytm.pluginupi.setmpin.view.UpiPluginSetMPINDebitCardActivity;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.Lx1jI;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.onboarding.profile.adhaar.presentation.SetPinAadhaarCardActivity;
import net.one97.paytm.upi.onboarding.profile.adhaar.utils.AOTPBottomSheetDetails;
import net.one97.paytm.upi.onboarding.profile.adhaar.utils.ButtonDetails;
import net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.UpiSetMPinOptionViewModel;
import net.one97.paytm.upi.onboarding.profile.setpin.view.MY3jR;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import p087co.GMtmhHQ;
import p087co.PGzD6265;
import p562sd.HicDZW;
import p746yj.AfGFIA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 v2\u00020\u0001:\u0001wB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0015\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\u0003J=\u0010/\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00132\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010,\u001a\u00020*2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0013H\u0002¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u00020\u00042\u0006\u00103\u001a\u00020*2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0004H\u0002¢\u0006\u0004\b6\u0010\u0003J\u0017\u00107\u001a\u00020\u00042\u0006\u00103\u001a\u00020*H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020-H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0004H\u0002¢\u0006\u0004\b;\u0010\u0003J\u0019\u0010<\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b<\u0010\u000fJ\u000f\u0010=\u001a\u00020\u0004H\u0002¢\u0006\u0004\b=\u0010\u0003J\u0017\u0010@\u001a\u00020\u00042\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ(\u0010F\u001a\u00020\u00042\u0017\u0010E\u001a\u0013\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u00040B¢\u0006\u0002\bDH\u0002¢\u0006\u0004\bF\u0010GJ\u0019\u0010J\u001a\u00020\u00042\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bJ\u0010KJ+\u0010Q\u001a\u00020P2\u0006\u0010M\u001a\u00020L2\b\u0010O\u001a\u0004\u0018\u00010N2\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bQ\u0010RJ!\u0010T\u001a\u00020\u00042\u0006\u0010S\u001a\u00020P2\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bT\u0010UJ\r\u0010V\u001a\u00020\u0004¢\u0006\u0004\bV\u0010\u0003J\r\u0010W\u001a\u00020\u0004¢\u0006\u0004\bW\u0010\u0003R\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010_\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010c\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010g\u001a\u00020d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010fR\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010l\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010o\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010nR\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010r¨\u0006x"}, d2 = {"Lnet/one97/paytm/upi/onboarding/profile/setpin/view/MY3jR;", "Lsd/HicDZW;", "<init>", "()V", "", "initView", "yx4qN1St", "Lnet/one97/paytm/upi/onboarding/profile/setpin/model/viewmodel/MY3jR;", GAUtil.EVENT, "fXhhr6w", "(Lnet/one97/paytm/upi/onboarding/profile/setpin/model/viewmodel/MY3jR;)V", "xUx1Ru", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", AddMoneyConstants.THIRD_PARTY_ERROR, "eLTtT", "(Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;)V", "Lby9d0b1/AAnYcst;", "Landroid/content/Intent;", "activityResultLauncher", "", "flowName", "iQdQxA", "(Lby9d0b1/AAnYcst;Ljava/lang/String;)V", "egPsQi", "()Ljava/lang/String;", "ujRx4Hw0", "LNj/RFQ3AA8;", "successModel", "lJbmTkk", "(LNj/RFQ3AA8;)V", "zLvhw", "Lnet/one97/paytm/upi/onboarding/profile/adhaar/utils/AOTPBottomSheetDetails;", "btmDetails", "bnJzqfq", "(Lnet/one97/paytm/upi/onboarding/profile/adhaar/utils/AOTPBottomSheetDetails;)V", "dismissBottomSheet", "ot8ywK", "aI4k8", "r3XKhbvb", "selectedBank", "last4Digit", "", "Lbo/MY3jR;", "options", "default", "", "isChangePin", "yuVF0a", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbo/MY3jR;Z)V", "xpUQKT", "(Ljava/lang/String;)V", "option", "m4NIP", "(Lbo/MY3jR;Z)V", "bPMWP", "hjl7J", "(Lbo/MY3jR;)V", "gVPJ4", "()Z", "ydWkWRd", "b2Rm3GCi", "ag50RLn1", "", SDKConstants.GA_KEY_RESULT_CODE, "vpxfL5", "(I)V", "Lkotlin/Function1;", "Landroid/content/Context;", "Lkotlin/ExtensionFunctionType;", "operation", "ii763sXT", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "eeNMl", "qi41xwp", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "njNibPNp", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "upiDetails", "Lco/GMtmhHQ;", "vo5p9AUA", "Lco/GMtmhHQ;", "setMPinOptionAdapter", "Lnet/one97/paytm/upi/onboarding/profile/setpin/model/viewmodel/UpiSetMPinOptionViewModel;", "gmzPK", "Lnet/one97/paytm/upi/onboarding/profile/setpin/model/viewmodel/UpiSetMPinOptionViewModel;", "setMPinOptionViewModel", "Lnet/one97/paytm/upi/databinding/ItX6BnZf;", "zYD7SXW6", "Lnet/one97/paytm/upi/databinding/ItX6BnZf;", "binding", "xINpNt2d", "Ljava/util/List;", "fdmP9GD", "I", SDKConstants.SELECTED, "vskcqLTQ", "Z", "isConsentChecked", "pz7TsV", "dNE3s", "Lby9d0b1/AAnYcst;", "launchForChangePinDeB", "i2VlO", "launchForRefreshAccountDeB", "zigsCJW", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends HicDZW {

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final by9d0b1.AAnYcst launchForChangePinDeB;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public int selected;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public UpiSetMPinOptionViewModel setMPinOptionViewModel;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final by9d0b1.AAnYcst launchForRefreshAccountDeB;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ItX6BnZf upiDetails;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean isChangePin;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public GMtmhHQ setMPinOptionAdapter;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean isConsentChecked;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public List options = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public net.one97.paytm.upi.databinding.ItX6BnZf binding;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ClickableSpan {
        public AAnYcst() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            if (MY3jR.this.isAdded() && MY3jR.this.getContext() != null) {
                AfGFIA afGFIA = AfGFIA.eszJ2B0a;
                Context contextRequireContext = MY3jR.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "tnc_clicked", null, null, "/aadhaar_dc_selection_screen", 12, null);
            }
            new PGzD6265().show(MY3jR.this.requireActivity().getSupportFragmentManager(), PGzD6265.class.getName());
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            Context context = MY3jR.this.getContext();
            if (context != null) {
                ds2.setColor(Xn.MY3jR.aXYSYCVY(context, net.one97.paytm.upi.W7Cnq5.textPrimaryStrong));
            }
            ds2.setUnderlineText(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Zj.RFQ3AA8 {
        public LNd998w() {
        }

        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
            MY3jR.this.requireActivity().setResult(0);
            MY3jR.this.requireActivity().finish();
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            if (!z10) {
                MY3jR.this.requireActivity().setResult(0);
                MY3jR.this.requireActivity().finish();
            } else if (MY3jR.this.setMPinOptionViewModel != null) {
                UpiSetMPinOptionViewModel upiSetMPinOptionViewModel = MY3jR.this.setMPinOptionViewModel;
                if (upiSetMPinOptionViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("setMPinOptionViewModel");
                    upiSetMPinOptionViewModel = null;
                }
                Context contextRequireContext = MY3jR.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                UpiSetMPinOptionViewModel.n40GqHTQ(upiSetMPinOptionViewModel, contextRequireContext, MY3jR.this.upiDetails, "", false, 8, null);
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.profile.setpin.view.MY3jR$MY3jR, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a() {
            return new MY3jR();
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements p027ao.MY3jR {
        public N1vNRFSd() {
        }

        @Override // p027ao.MY3jR
        public void eszJ2B0a(int i10) {
            ((p057bo.MY3jR) MY3jR.this.options.get(MY3jR.this.selected)).dUI84(false);
            ((p057bo.MY3jR) MY3jR.this.options.get(i10)).dUI84(true);
            GMtmhHQ gMtmhHQ = MY3jR.this.setMPinOptionAdapter;
            GMtmhHQ gMtmhHQ2 = null;
            if (gMtmhHQ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("setMPinOptionAdapter");
                gMtmhHQ = null;
            }
            gMtmhHQ.q1ORKN(MY3jR.this.selected);
            GMtmhHQ gMtmhHQ3 = MY3jR.this.setMPinOptionAdapter;
            if (gMtmhHQ3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("setMPinOptionAdapter");
            } else {
                gMtmhHQ2 = gMtmhHQ3;
            }
            gMtmhHQ2.q1ORKN(i10);
            MY3jR mY3jR = MY3jR.this;
            mY3jR.m4NIP((p057bo.MY3jR) mY3jR.options.get(i10), MY3jR.this.isChangePin);
            MY3jR.this.selected = i10;
            if (!MY3jR.this.isAdded() || MY3jR.this.getContext() == null) {
                return;
            }
            AfGFIA afGFIA = AfGFIA.eszJ2B0a;
            Context contextRequireContext = MY3jR.this.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, ((p057bo.MY3jR) MY3jR.this.options.get(i10)).osx7Pl0E() == p057bo.AAnYcst.AADHAAR ? "aadhaar_option_selected" : "debit_card_option_selected", null, null, "/aadhaar_dc_selection_screen", 12, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ClickableSpan {
        public RFQ3AA8() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf = MY3jR.this.binding;
            net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf2 = null;
            if (itX6BnZf == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                itX6BnZf = null;
            }
            AppCompatCheckBox appCompatCheckBox = itX6BnZf.vo5p9AUA;
            net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf3 = MY3jR.this.binding;
            if (itX6BnZf3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                itX6BnZf2 = itX6BnZf3;
            }
            appCompatCheckBox.setChecked(!itX6BnZf2.vo5p9AUA.isChecked());
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            Context context = MY3jR.this.getContext();
            if (context != null) {
                ds2.setColor(Xn.MY3jR.aXYSYCVY(context, net.one97.paytm.upi.W7Cnq5.textNeutralModerate));
            }
            ds2.setUnderlineText(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ClickableSpan {
        public W7Cnq5() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            if (!MY3jR.this.isAdded() || MY3jR.this.getContext() == null) {
                return;
            }
            AfGFIA afGFIA = AfGFIA.eszJ2B0a;
            Context contextRequireContext = MY3jR.this.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            afGFIA.ivfTYNl(contextRequireContext, "remember_old_pin_cta_clicked", "", "", "/aadhaar_dc_selection_screen");
            UpiSetMPinOptionViewModel upiSetMPinOptionViewModel = MY3jR.this.setMPinOptionViewModel;
            if (upiSetMPinOptionViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("setMPinOptionViewModel");
                upiSetMPinOptionViewModel = null;
            }
            Context contextRequireContext2 = MY3jR.this.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            upiSetMPinOptionViewModel.pRC4y(contextRequireContext2, MY3jR.this.upiDetails, "", true);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            Context context = MY3jR.this.getContext();
            if (context != null) {
                ds2.setColor(Xn.MY3jR.aXYSYCVY(context, net.one97.paytm.upi.W7Cnq5.textPrimaryVariant));
            }
            ds2.setUnderlineText(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public XbU7b(Function1 function) {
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

    public MY3jR() {
        by9d0b1.AAnYcst aAnYcstRegisterForActivityResult = registerForActivityResult(new JQAVH(), new by9d0b1.MY3jR() { // from class: co.Bv3FS
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                MY3jR.qCGxj(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(aAnYcstRegisterForActivityResult, "registerForActivityResult(...)");
        this.launchForChangePinDeB = aAnYcstRegisterForActivityResult;
        by9d0b1.AAnYcst aAnYcstRegisterForActivityResult2 = registerForActivityResult(new JQAVH(), new by9d0b1.MY3jR() { // from class: co.Gyx10a
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                MY3jR.jMuFaJ(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(aAnYcstRegisterForActivityResult2, "registerForActivityResult(...)");
        this.launchForRefreshAccountDeB = aAnYcstRegisterForActivityResult2;
    }

    private final void aI4k8() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.clearFlags(16);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.getWindow().setBackgroundDrawable(new ColorDrawable(Xn.MY3jR.aXYSYCVY(activity2, net.one97.paytm.upi.W7Cnq5.surface1)));
        }
        net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf = this.binding;
        if (itX6BnZf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itX6BnZf = null;
        }
        SFMiYa.eLbhX59K(itX6BnZf.pz7TsV);
    }

    public static final Unit aIDER(MY3jR mY3jR, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (mY3jR.isAdded() && mY3jR.getContext() != null) {
            AfGFIA afGFIA = AfGFIA.eszJ2B0a;
            Context contextRequireContext = mY3jR.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "will_do_it_later_clicked", n1vNRFSd == null ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : n1vNRFSd.getmErrorCode(), null, "/refresh_account_failed_error_popup", 8, null);
            mY3jR.vpxfL5(0);
        }
        return Unit.INSTANCE;
    }

    public static final Unit bbm3Ae8Q(MY3jR mY3jR, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (mY3jR.isAdded() && mY3jR.getContext() != null) {
            AfGFIA afGFIA = AfGFIA.eszJ2B0a;
            Context contextRequireContext = mY3jR.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "set_pin_via_dc_clicked", n1vNRFSd == null ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : n1vNRFSd.getmErrorCode(), null, "/refresh_account_failed_error_popup", 8, null);
            mY3jR.qi41xwp();
        }
        return Unit.INSTANCE;
    }

    public static final Unit bglEEIR(MY3jR mY3jR, net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.MY3jR mY3jR2) {
        Intrinsics.checkNotNull(mY3jR2);
        mY3jR.fXhhr6w(mY3jR2);
        return Unit.INSTANCE;
    }

    private final void bnJzqfq(AOTPBottomSheetDetails btmDetails) {
        String text;
        String text2;
        dismissBottomSheet();
        VVpVRy vVpVRy = new VVpVRy();
        Bundle bundle = new Bundle();
        bundle.putParcelable(VVpVRy.INSTANCE.eszJ2B0a(), btmDetails);
        vVpVRy.setArguments(bundle);
        if (isAdded() && getContext() != null && U080F.aXYSYCVY(btmDetails)) {
            AfGFIA afGFIA = AfGFIA.eszJ2B0a;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            ButtonDetails primaryButton = btmDetails.getPrimaryButton();
            String str = (primaryButton == null || (text2 = primaryButton.getText()) == null) ? "" : text2;
            ButtonDetails secondaryButton = btmDetails.getSecondaryButton();
            afGFIA.ivfTYNl(contextRequireContext, "error_sheet_two_cta_shown", str, (secondaryButton == null || (text = secondaryButton.getText()) == null) ? "" : text, "/upi_aotp_error_sheet_generic");
        }
        FragmentManager supportFragmentManager = requireActivity().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        vVpVRy.show(supportFragmentManager, VVpVRy.class.getCanonicalName());
    }

    private final void dismissBottomSheet() {
        if (isAdded()) {
            Fragment fragmentIQPti = requireActivity().getSupportFragmentManager().iQPti(VVpVRy.class.getCanonicalName());
            if (fragmentIQPti != null) {
                requireActivity().getSupportFragmentManager().rtsRj().rtsRj(fragmentIQPti).zPJpxWz();
            }
        }
    }

    private final String egPsQi() {
        return UpiUtilsKT.eszJ2B0a.oqgjooY(getArguments(), "extra_screenName", "set_mpin_screen");
    }

    public static final Unit gPR8wSDL(MY3jR mY3jR, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (mY3jR.isAdded() && mY3jR.getContext() != null) {
            AfGFIA afGFIA = AfGFIA.eszJ2B0a;
            Context contextRequireContext = mY3jR.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", n1vNRFSd == null ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : n1vNRFSd.getmErrorCode(), "via_device_back", "/refresh_account_failed_error_popup");
        }
        return Unit.INSTANCE;
    }

    public static final Unit gqSXcI(MY3jR mY3jR) {
        if (mY3jR.isAdded() && mY3jR.getContext() != null) {
            mY3jR.vpxfL5(0);
            AfGFIA afGFIA = AfGFIA.eszJ2B0a;
            Context contextRequireContext = mY3jR.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "will_do_it_later_clicked", null, null, "/aadhaar_not_linked_error_popup", 12, null);
        }
        return Unit.INSTANCE;
    }

    public static final void hKDYFgjB(MY3jR mY3jR, View view) {
        if (!mY3jR.isAdded() || mY3jR.getContext() == null) {
            return;
        }
        AfGFIA afGFIA = AfGFIA.eszJ2B0a;
        Context contextRequireContext = mY3jR.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, mY3jR.isConsentChecked ? "aadhaar_consent_checked" : "aadhaar_consent_unchecked", null, null, "/aadhaar_dc_selection_screen", 12, null);
    }

    public static final void hTBFqFPh(MY3jR mY3jR, View view) {
        if (!mY3jR.isAdded() || mY3jR.getContext() == null) {
            return;
        }
        AfGFIA afGFIA = AfGFIA.eszJ2B0a;
        Context contextRequireContext = mY3jR.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "screen_closed", "via_back_arrow", null, "/aadhaar_dc_selection_screen", 8, null);
        FragmentActivity activity = mY3jR.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final Unit hYBrF(MY3jR mY3jR, Context checkIfFragmentAttached) {
        Intrinsics.checkNotNullParameter(checkIfFragmentAttached, "$this$checkIfFragmentAttached");
        mY3jR.dismissBottomSheet();
        FragmentActivity fragmentActivityRequireActivity = mY3jR.requireActivity();
        Intent intent = new Intent(mY3jR.requireContext(), (Class<?>) UpiPluginSetMPINDebitCardActivity.class);
        Bundle arguments = mY3jR.getArguments();
        if (arguments != null) {
            intent.putExtras(arguments);
        }
        fragmentActivityRequireActivity.startActivityForResult(intent, 101);
        return Unit.INSTANCE;
    }

    public static final Unit hmKWj3(MY3jR mY3jR, Context checkIfFragmentAttached) {
        Intrinsics.checkNotNullParameter(checkIfFragmentAttached, "$this$checkIfFragmentAttached");
        mY3jR.b2Rm3GCi(null);
        return Unit.INSTANCE;
    }

    private final void iQdQxA(by9d0b1.AAnYcst activityResultLauncher, String flowName) {
        String pspName;
        UpiSinglePspBankAccount selectedBankAccount;
        UpiBankPspDetail pspLinkedAccount;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            PaytmActivity paytmActivity = (PaytmActivity) activity;
            LNd998w lNd998w = new LNd998w();
            String strEgPsQi = egPsQi();
            ItX6BnZf itX6BnZf = this.upiDetails;
            if (itX6BnZf == null || (selectedBankAccount = itX6BnZf.getSelectedBankAccount()) == null || (pspLinkedAccount = selectedBankAccount.getPspLinkedAccount()) == null || (pspName = pspLinkedAccount.getPspName()) == null) {
                pspName = "";
            }
            Zj.LNd998w.zDWsfFRp(paytmActivity, lNd998w, false, true, flowName, strEgPsQi, "", "", pspName, null, null, 1536, null);
        }
    }

    private final void ii763sXT(Function1 operation) {
        if (!isAdded() || getContext() == null) {
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        operation.invoke(contextRequireContext);
    }

    private final void initView() {
        if (this.binding != null) {
            yx4qN1St();
            net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf = this.binding;
            net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf2 = null;
            if (itX6BnZf == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                itX6BnZf = null;
            }
            itX6BnZf.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: co.AXWzg4r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MY3jR.hKDYFgjB(this.njNibPNp, view);
                }
            });
            net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf3 = this.binding;
            if (itX6BnZf3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                itX6BnZf3 = null;
            }
            itX6BnZf3.vo5p9AUA.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: co.JmXmcSi
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    MY3jR.o5jRF(this.njNibPNp, compoundButton, z10);
                }
            });
            net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf4 = this.binding;
            if (itX6BnZf4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                itX6BnZf4 = null;
            }
            itX6BnZf4.dNE3s.setOnClickListener(new View.OnClickListener() { // from class: co.Jg4Z0Io9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MY3jR.l9JoL(this.njNibPNp, view);
                }
            });
            net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf5 = this.binding;
            if (itX6BnZf5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                itX6BnZf2 = itX6BnZf5;
            }
            itX6BnZf2.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: co.XR9Xco
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MY3jR.hTBFqFPh(this.njNibPNp, view);
                }
            });
            r3XKhbvb();
        }
    }

    public static final void jMuFaJ(MY3jR mY3jR, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        if (activityResult.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() == -1) {
            mY3jR.eeNMl();
        } else {
            mY3jR.requireActivity().setResult(0);
            mY3jR.requireActivity().finish();
        }
    }

    public static final Unit k3ZBqHt3(MY3jR mY3jR) {
        if (mY3jR.isAdded() && mY3jR.getContext() != null) {
            AfGFIA afGFIA = AfGFIA.eszJ2B0a;
            Context contextRequireContext = mY3jR.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "error_popup_closed", null, "via_cross_cta", "/aadhaar_not_linked_error_popup", 4, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit kNsovV(MY3jR mY3jR, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (mY3jR.isAdded() && mY3jR.getContext() != null) {
            AfGFIA afGFIA = AfGFIA.eszJ2B0a;
            Context contextRequireContext = mY3jR.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", n1vNRFSd == null ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : n1vNRFSd.getmErrorCode(), "via_tapping_on_grey_area", "/refresh_account_failed_error_popup");
        }
        return Unit.INSTANCE;
    }

    public static final void l9JoL(MY3jR mY3jR, View view) {
        mY3jR.eeNMl();
    }

    public static final Unit nXpFZpm(MY3jR mY3jR, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, Context checkIfFragmentAttached) {
        Intrinsics.checkNotNullParameter(checkIfFragmentAttached, "$this$checkIfFragmentAttached");
        mY3jR.b2Rm3GCi(n1vNRFSd);
        return Unit.INSTANCE;
    }

    public static final Unit nixfT0(MY3jR mY3jR, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        ItX6BnZf itX6BnZf;
        if (mY3jR.isAdded() && mY3jR.getContext() != null) {
            AfGFIA afGFIA = AfGFIA.eszJ2B0a;
            Context contextRequireContext = mY3jR.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "retry_clicked", n1vNRFSd == null ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : n1vNRFSd.getmErrorCode(), null, "/refresh_account_failed_error_popup", 8, null);
            mY3jR.dismissBottomSheet();
            if (mY3jR.setMPinOptionViewModel != null && mY3jR.gVPJ4() && (itX6BnZf = mY3jR.upiDetails) != null) {
                UpiSetMPinOptionViewModel upiSetMPinOptionViewModel = mY3jR.setMPinOptionViewModel;
                if (upiSetMPinOptionViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("setMPinOptionViewModel");
                    upiSetMPinOptionViewModel = null;
                }
                upiSetMPinOptionViewModel.wsnPLH(itX6BnZf, "SYNC_AADHAAR_DETAILS");
            }
        }
        return Unit.INSTANCE;
    }

    public static final void o5jRF(MY3jR mY3jR, CompoundButton compoundButton, boolean z10) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        mY3jR.isConsentChecked = z10;
        net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf = mY3jR.binding;
        if (itX6BnZf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itX6BnZf = null;
        }
        itX6BnZf.xINpNt2d.getRoot().setVisibility(8);
    }

    public static final Unit oUtADv(MY3jR mY3jR) {
        if (mY3jR.isAdded() && mY3jR.getContext() != null) {
            AfGFIA afGFIA = AfGFIA.eszJ2B0a;
            Context contextRequireContext = mY3jR.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "error_popup_closed", null, "via_tapping_on_grey_area", "/aadhaar_not_linked_error_popup", 4, null);
        }
        return Unit.INSTANCE;
    }

    private final void ot8ywK() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setFlags(16, 16);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.getWindow().setBackgroundDrawable(new ColorDrawable(Xn.MY3jR.aXYSYCVY(activity2, net.one97.paytm.upi.W7Cnq5.surface1)));
        }
        net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf = this.binding;
        if (itX6BnZf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itX6BnZf = null;
        }
        SFMiYa.aXYSYCVY(itX6BnZf.pz7TsV);
    }

    public static final Unit pI1P8L2(MY3jR mY3jR) {
        if (mY3jR.isAdded() && mY3jR.getContext() != null) {
            AfGFIA afGFIA = AfGFIA.eszJ2B0a;
            Context contextRequireContext = mY3jR.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "error_popup_closed", null, "via_device_back", "/aadhaar_not_linked_error_popup", 4, null);
        }
        return Unit.INSTANCE;
    }

    public static final void qCGxj(MY3jR mY3jR, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        if (activityResult.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() != -1) {
            mY3jR.requireActivity().setResult(0);
            mY3jR.requireActivity().finish();
            return;
        }
        UpiSetMPinOptionViewModel upiSetMPinOptionViewModel = mY3jR.setMPinOptionViewModel;
        if (upiSetMPinOptionViewModel != null) {
            if (upiSetMPinOptionViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("setMPinOptionViewModel");
                upiSetMPinOptionViewModel = null;
            }
            Context contextRequireContext = mY3jR.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            UpiSetMPinOptionViewModel.n40GqHTQ(upiSetMPinOptionViewModel, contextRequireContext, mY3jR.upiDetails, "", false, 8, null);
        }
    }

    public static final Unit qxaeMne0(MY3jR mY3jR) {
        if (mY3jR.isAdded() && mY3jR.getContext() != null) {
            AfGFIA afGFIA = AfGFIA.eszJ2B0a;
            Context contextRequireContext = mY3jR.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "will_do_it_later_clicked", null, null, "/aadhaar_not_linked_error_popup", 12, null);
            mY3jR.vpxfL5(0);
        }
        return Unit.INSTANCE;
    }

    public static final Unit s6YWl(MY3jR mY3jR) {
        if (mY3jR.isAdded() && mY3jR.getContext() != null) {
            AfGFIA afGFIA = AfGFIA.eszJ2B0a;
            Context contextRequireContext = mY3jR.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "set_pin_via_dc_clicked", null, null, "/aadhaar_not_linked_error_popup", 12, null);
            mY3jR.qi41xwp();
        }
        return Unit.INSTANCE;
    }

    private final String ujRx4Hw0() {
        return UpiUtilsKT.eszJ2B0a.oqgjooY(getArguments(), SDKConstants.UPI_SCREEN_NAME_PG_KEY, "reset_pin");
    }

    public static final Unit yCg4C59z(MY3jR mY3jR, Context checkIfFragmentAttached) {
        Intrinsics.checkNotNullParameter(checkIfFragmentAttached, "$this$checkIfFragmentAttached");
        mY3jR.ag50RLn1();
        return Unit.INSTANCE;
    }

    public static final Unit yhHcx(MY3jR mY3jR, net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.MY3jR mY3jR2, Context checkIfFragmentAttached) {
        Intrinsics.checkNotNullParameter(checkIfFragmentAttached, "$this$checkIfFragmentAttached");
        mY3jR.b2Rm3GCi(((net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.MY3jR.XbU7b) mY3jR2).eszJ2B0a());
        return Unit.INSTANCE;
    }

    private final void yx4qN1St() {
        UpiPluginLogoDisplayInfo upiPluginLogoDisplayInfo;
        Object objSupclA;
        try {
            List listMHsPVeZ1 = UpiGTMLoader.pv6OM().mHsPVeZ1();
            String displayName = Rj.RFQ3AA8.AOTP_DEBIT_CARD_SELECTION.getDisplayName();
            if (listMHsPVeZ1 == null) {
                upiPluginLogoDisplayInfo = null;
                break;
            }
            Iterator it2 = listMHsPVeZ1.iterator();
            do {
                if (!it2.hasNext()) {
                    upiPluginLogoDisplayInfo = null;
                    break;
                }
                upiPluginLogoDisplayInfo = (UpiPluginLogoDisplayInfo) it2.next();
            } while (!Intrinsics.areEqual(upiPluginLogoDisplayInfo.getScreen(), displayName));
            net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf = this.binding;
            if (itX6BnZf == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                itX6BnZf = null;
            }
            if (upiPluginLogoDisplayInfo != null) {
                if (upiPluginLogoDisplayInfo.getEnabled()) {
                    ConstraintLayout root = itX6BnZf.fdmP9GD.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                    ZKBAd.osx7Pl0E(root);
                    com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                    Context context = itX6BnZf.fdmP9GD.vo5p9AUA.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.oZuW0(mY3jR.eszJ2B0a(context), "TPAP_UPI", null, 2, null), upiPluginLogoDisplayInfo.getImageLogoUrl(), null, 2, null);
                    int i10 = Lx1jI.plugin_logo_powered_by_upi;
                    objSupclA = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), itX6BnZf.fdmP9GD.vo5p9AUA, null, 2, null);
                } else {
                    ConstraintLayout root2 = itX6BnZf.fdmP9GD.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                    ZKBAd.eszJ2B0a(root2);
                    objSupclA = Unit.INSTANCE;
                }
                if (objSupclA != null) {
                    return;
                }
            }
            Context context2 = getContext();
            if (context2 != null) {
                ConstraintLayout root3 = itX6BnZf.fdmP9GD.getRoot();
                Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
                ZKBAd.osx7Pl0E(root3);
                itX6BnZf.fdmP9GD.vo5p9AUA.setImageDrawable(context2.getDrawable(Lx1jI.plugin_logo_powered_by_upi));
                Unit unit = Unit.INSTANCE;
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static final Unit zqnm7T(MY3jR mY3jR, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (mY3jR.isAdded() && mY3jR.getContext() != null) {
            AfGFIA afGFIA = AfGFIA.eszJ2B0a;
            Context contextRequireContext = mY3jR.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", n1vNRFSd == null ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : n1vNRFSd.getmErrorCode(), "via_cross_cta", "/refresh_account_failed_error_popup");
        }
        return Unit.INSTANCE;
    }

    public final void ag50RLn1() {
        UpiSinglePspBankAccount selectedBankAccount;
        UpiSinglePspBankAccount selectedBankAccount2;
        Boolean setMpinViaDebit;
        if (!isAdded() || getContext() == null) {
            return;
        }
        ItX6BnZf itX6BnZf = this.upiDetails;
        boolean zBooleanValue = (itX6BnZf == null || (selectedBankAccount2 = itX6BnZf.getSelectedBankAccount()) == null || (setMpinViaDebit = selectedBankAccount2.getSetMpinViaDebit()) == null) ? true : setMpinViaDebit.booleanValue();
        AfGFIA afGFIA = AfGFIA.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        AfGFIA.zDWsfFRp(afGFIA, contextRequireContext, "aadhaar_not_linked_error_popup_opened", null, null, "/aadhaar_not_linked_error_popup", 12, null);
        Yn.SFMiYa sFMiYa = Yn.SFMiYa.eszJ2B0a;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        String strIvfTYNl = ((p057bo.MY3jR) this.options.get(this.selected)).ivfTYNl();
        Function0 function0 = new Function0() { // from class: co.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MY3jR.s6YWl(this.njNibPNp);
            }
        };
        Function0 function1 = new Function0() { // from class: co.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MY3jR.gqSXcI(this.njNibPNp);
            }
        };
        Function0 function2 = new Function0() { // from class: co.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MY3jR.pI1P8L2(this.njNibPNp);
            }
        };
        Function0 function3 = new Function0() { // from class: co.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MY3jR.k3ZBqHt3(this.njNibPNp);
            }
        };
        Function0 function4 = new Function0() { // from class: co.U080F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MY3jR.oUtADv(this.njNibPNp);
            }
        };
        ItX6BnZf itX6BnZf2 = this.upiDetails;
        bnJzqfq(sFMiYa.eszJ2B0a(contextRequireContext2, "", strIvfTYNl, function0, function1, function2, function3, function4, (itX6BnZf2 == null || (selectedBankAccount = itX6BnZf2.getSelectedBankAccount()) == null) ? null : selectedBankAccount.getAccountType(), zBooleanValue, new Function0() { // from class: co.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MY3jR.qxaeMne0(this.njNibPNp);
            }
        }));
    }

    public final void bPMWP() {
        String string = getString(Gyx10a.aotp_option_consent);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, SDKConstants.GA_KEY_T_N_C, 0, false, 6, (Object) null);
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new AAnYcst(), iIndexOf$default, iIndexOf$default + 3, 18);
        spannableString.setSpan(new RFQ3AA8(), 0, iIndexOf$default - 1, 18);
        net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf = this.binding;
        net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf2 = null;
        if (itX6BnZf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itX6BnZf = null;
        }
        itX6BnZf.gmzPK.setHighlightColor(0);
        net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf3 = this.binding;
        if (itX6BnZf3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itX6BnZf3 = null;
        }
        itX6BnZf3.gmzPK.setMovementMethod(LinkMovementMethod.getInstance());
        net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf4 = this.binding;
        if (itX6BnZf4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itX6BnZf4 = null;
        }
        itX6BnZf4.gmzPK.setText(spannableString, TextView.BufferType.SPANNABLE);
        net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf5 = this.binding;
        if (itX6BnZf5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            itX6BnZf2 = itX6BnZf5;
        }
        itX6BnZf2.vo5p9AUA.setChecked(this.isConsentChecked);
    }

    public final void eLTtT(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
        String str = error.getmErrorCode();
        if (str == null || str.length() <= 0) {
            if (isAdded() && getContext() != null) {
                AfGFIA afGFIA = AfGFIA.eszJ2B0a;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "mpin_reset_via_old_pin_status", "mpin_reset_failed", null, "/aadhaar_dc_selection_screen", 8, null);
            }
            Toast.makeText(requireContext(), Gyx10a.upi_some_went_wrong, 1).show();
            return;
        }
        if (isAdded() && getContext() != null) {
            AfGFIA afGFIA2 = AfGFIA.eszJ2B0a;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            afGFIA2.ivfTYNl(contextRequireContext2, "mpin_reset_via_old_pin_status", "mpin_reset_failed", str, "/aadhaar_dc_selection_screen");
        }
        if (StringsKt.equals(str, "ZM", true) || StringsKt.equals(str, "RM", true)) {
            Toast.makeText(requireContext(), Gyx10a.upi_incorrect_mpin, 1).show();
            return;
        }
        if (StringsKt.equals(str, "1006", true)) {
            ZTkvew3.rrOpSI();
            String strUjRx4Hw0 = ujRx4Hw0();
            if (strUjRx4Hw0.length() == 0) {
                strUjRx4Hw0 = "reset_pin";
            }
            iQdQxA(this.launchForChangePinDeB, strUjRx4Hw0);
            return;
        }
        if (net.one97.paytm.pluginupi.common.utils.Gyx10a.ydGaB1bU(str)) {
            QChIE25g.zDWsfFRp().eszJ2B0a().mK94T(requireActivity(), new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), "", null, "");
        } else if (StringsKt.equals(p497q7.SFMiYa.NETWORK_ERROR_CODE, str, true)) {
            IMpOqqn.rjljd6i(requireContext(), getString(Gyx10a.no_connection), getString(Gyx10a.no_internet));
        } else {
            Toast.makeText(requireContext(), Gyx10a.upi_reset_mpin_error, 1).show();
        }
    }

    public final void eeNMl() {
        String str;
        String str2;
        if (this.setMPinOptionViewModel != null) {
            if (isAdded() && getContext() != null) {
                AfGFIA afGFIA = AfGFIA.eszJ2B0a;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                p057bo.AAnYcst aAnYcstOsx7Pl0E = ((p057bo.MY3jR) this.options.get(this.selected)).osx7Pl0E();
                p057bo.AAnYcst aAnYcst = p057bo.AAnYcst.DEBIT_CARD;
                if (aAnYcstOsx7Pl0E == aAnYcst) {
                    str = Ac.RFQ3AA8.GTM_EVENT_LABEL_PAYMENT_OPTION_DEBIT_CARD;
                } else {
                    str = ((p057bo.MY3jR) this.options.get(this.selected)).osx7Pl0E() == p057bo.AAnYcst.CREDIT_CARD ? "credit_card" : "aadhaar";
                }
                String str3 = str;
                if (((p057bo.MY3jR) this.options.get(this.selected)).osx7Pl0E() == aAnYcst || ((p057bo.MY3jR) this.options.get(this.selected)).osx7Pl0E() == p057bo.AAnYcst.CREDIT_CARD) {
                    str2 = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
                } else {
                    str2 = gVPJ4() ? "consent_checked_yes" : "consent_checked_no";
                }
                afGFIA.ivfTYNl(contextRequireContext, "proceed_clicked", str3, str2, "/aadhaar_dc_selection_screen");
            }
            if (((p057bo.MY3jR) this.options.get(this.selected)).osx7Pl0E() == p057bo.AAnYcst.DEBIT_CARD || ((p057bo.MY3jR) this.options.get(this.selected)).osx7Pl0E() == p057bo.AAnYcst.CREDIT_CARD) {
                qi41xwp();
                return;
            }
            if (!gVPJ4()) {
                ydWkWRd();
                return;
            }
            ItX6BnZf itX6BnZf = this.upiDetails;
            if (itX6BnZf != null) {
                UpiSetMPinOptionViewModel upiSetMPinOptionViewModel = this.setMPinOptionViewModel;
                if (upiSetMPinOptionViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("setMPinOptionViewModel");
                    upiSetMPinOptionViewModel = null;
                }
                upiSetMPinOptionViewModel.wsnPLH(itX6BnZf, "SYNC_AADHAAR_DETAILS");
            }
        }
    }

    public final void fXhhr6w(final net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.MY3jR event) {
        if (event instanceof net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.MY3jR.N1vNRFSd) {
            net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.MY3jR.N1vNRFSd n1vNRFSd = (net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.MY3jR.N1vNRFSd) event;
            yuVF0a(n1vNRFSd.eszJ2B0a(), n1vNRFSd.eLbhX59K(), n1vNRFSd.zDWsfFRp(), n1vNRFSd.aXYSYCVY(), n1vNRFSd.ivfTYNl());
            return;
        }
        if (event instanceof net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.MY3jR.LNd998w) {
            if (((net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.MY3jR.LNd998w) event).eszJ2B0a()) {
                ot8ywK();
                return;
            } else {
                aI4k8();
                return;
            }
        }
        if (event instanceof net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.MY3jR.XbU7b) {
            ii763sXT(new Function1() { // from class: co.O5Z56VT6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MY3jR.yhHcx(this.njNibPNp, event, (Context) obj);
                }
            });
            return;
        }
        if (event instanceof net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.MY3jR.RFQ3AA8) {
            lJbmTkk(((net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.MY3jR.RFQ3AA8) event).eszJ2B0a());
        } else if (event instanceof net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.MY3jR.AAnYcst) {
            xUx1Ru();
        } else {
            if (!(event instanceof net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.MY3jR.C2055MY3jR)) {
                throw new NoWhenBranchMatchedException();
            }
            eLTtT(((net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.MY3jR.C2055MY3jR) event).eszJ2B0a());
        }
    }

    public final boolean gVPJ4() {
        return ((p057bo.MY3jR) this.options.get(this.selected)).osx7Pl0E() != p057bo.AAnYcst.AADHAAR || this.isConsentChecked;
    }

    public final void hjl7J(p057bo.MY3jR option) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getString(Gyx10a.rem_old_upi_pin));
        spannableStringBuilder.setSpan(new W7Cnq5(), 0, spannableStringBuilder.length(), 34);
        net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf = this.binding;
        net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf2 = null;
        if (itX6BnZf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itX6BnZf = null;
        }
        itX6BnZf.ca3iT.setHighlightColor(0);
        net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf3 = this.binding;
        if (itX6BnZf3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itX6BnZf3 = null;
        }
        itX6BnZf3.ca3iT.setMovementMethod(LinkMovementMethod.getInstance());
        net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf4 = this.binding;
        if (itX6BnZf4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            itX6BnZf2 = itX6BnZf4;
        }
        itX6BnZf2.ca3iT.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
    }

    public final void lJbmTkk(UpiRefreshAccountResponse successModel) {
        UpiBankAccount upiBankAccount;
        O0DWnU.eszJ2B0a("AOTP:PinResetOptionFragment", "Refresh-Account API: " + successModel);
        if (successModel.getRespDetails() != null) {
            UpiRefreshAccountRespDetails respDetails = successModel.getRespDetails();
            if ((respDetails != null ? respDetails.getUpiBankAccount() : null) != null) {
                UpiRefreshAccountRespDetails respDetails2 = successModel.getRespDetails();
                if ((respDetails2 == null || (upiBankAccount = respDetails2.getUpiBankAccount()) == null) ? false : Intrinsics.areEqual(upiBankAccount.isAOTPSupportedOnBank(), Boolean.TRUE)) {
                    UpiRefreshAccountRespDetails respDetails3 = successModel.getRespDetails();
                    if (StringsKt.equals(respDetails3 != null ? respDetails3.getAeba() : null, "Y", true)) {
                        UpiRefreshAccountRespDetails respDetails4 = successModel.getRespDetails();
                        ArrayList<String> supportedRegMobFormats = respDetails4 != null ? respDetails4.getSupportedRegMobFormats() : null;
                        if (!(supportedRegMobFormats == null || supportedRegMobFormats.isEmpty())) {
                            zLvhw(successModel);
                            return;
                        }
                        final net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                        n1vNRFSd.setmErrorCode("missing_format_details");
                        ii763sXT(new Function1() { // from class: co.W7Cnq5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MY3jR.nXpFZpm(this.njNibPNp, n1vNRFSd, (Context) obj);
                            }
                        });
                        return;
                    }
                }
                ii763sXT(new Function1() { // from class: co.GU39Hcg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MY3jR.yCg4C59z(this.njNibPNp, (Context) obj);
                    }
                });
                return;
            }
        }
        ii763sXT(new Function1() { // from class: co.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MY3jR.hmKWj3(this.njNibPNp, (Context) obj);
            }
        });
    }

    public final void m4NIP(p057bo.MY3jR option, boolean isChangePin) {
        p057bo.AAnYcst aAnYcstOsx7Pl0E = option.osx7Pl0E();
        p057bo.AAnYcst aAnYcst = p057bo.AAnYcst.AADHAAR;
        if (aAnYcstOsx7Pl0E == aAnYcst) {
            bPMWP();
        }
        net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf = null;
        if (isChangePin) {
            hjl7J(option);
        } else {
            net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf2 = this.binding;
            if (itX6BnZf2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                itX6BnZf2 = null;
            }
            itX6BnZf2.ca3iT.setVisibility(8);
        }
        net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf3 = this.binding;
        if (itX6BnZf3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itX6BnZf3 = null;
        }
        itX6BnZf3.gmzPK.setVisibility(option.osx7Pl0E() == aAnYcst ? 0 : 8);
        net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf4 = this.binding;
        if (itX6BnZf4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itX6BnZf4 = null;
        }
        itX6BnZf4.vo5p9AUA.setVisibility(option.osx7Pl0E() != aAnYcst ? 8 : 0);
        net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf5 = this.binding;
        if (itX6BnZf5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            itX6BnZf = itX6BnZf5;
        }
        itX6BnZf.xINpNt2d.getRoot().setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity);
        net.one97.paytm.pluginupi.common.repository.HicDZW hicDZWOZ7qYn = Vj.MY3jR.oZ7qYn(requireContext());
        Intrinsics.checkNotNullExpressionValue(hicDZWOZ7qYn, "provideUpiProfileRepository(...)");
        this.setMPinOptionViewModel = (UpiSetMPinOptionViewModel) new KpPYc30(fragmentActivityRequireActivity, new net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.RFQ3AA8(new net.one97.paytm.upi.onboarding.profile.setpin.model.usecase.MY3jR(hicDZWOZ7qYn))).eszJ2B0a(UpiSetMPinOptionViewModel.class);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(SDKConstants.NATIVESDK_USER_UPI_DETAILS) : null;
        this.upiDetails = serializable instanceof ItX6BnZf ? (ItX6BnZf) serializable : null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(net.one97.paytm.upi.SFMiYa.fragment_pin_reset_option, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.binding = net.one97.paytm.upi.databinding.ItX6BnZf.eszJ2B0a(view);
        initView();
        UpiSetMPinOptionViewModel upiSetMPinOptionViewModel = this.setMPinOptionViewModel;
        if (upiSetMPinOptionViewModel != null) {
            ItX6BnZf itX6BnZf = this.upiDetails;
            UpiSetMPinOptionViewModel upiSetMPinOptionViewModel2 = null;
            if (itX6BnZf != null) {
                if (upiSetMPinOptionViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("setMPinOptionViewModel");
                    upiSetMPinOptionViewModel = null;
                }
                upiSetMPinOptionViewModel.pYrsb(itX6BnZf);
            }
            UpiSetMPinOptionViewModel upiSetMPinOptionViewModel3 = this.setMPinOptionViewModel;
            if (upiSetMPinOptionViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("setMPinOptionViewModel");
            } else {
                upiSetMPinOptionViewModel2 = upiSetMPinOptionViewModel3;
            }
            upiSetMPinOptionViewModel2.getOptionScreenEvent().observe(getViewLifecycleOwner(), new XbU7b(new Function1() { // from class: co.MY3jR
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return net.one97.paytm.upi.onboarding.profile.setpin.view.MY3jR.bglEEIR(this.njNibPNp, (net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.MY3jR) obj);
                }
            }));
        }
        AfGFIA afGFIA = AfGFIA.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        AfGFIA.zDWsfFRp(afGFIA, contextRequireContext, "aadhaar_dc_selection_screen_opened", null, null, "/aadhaar_dc_selection_screen", 12, null);
    }

    public final void qi41xwp() {
        ii763sXT(new Function1() { // from class: co.NUIvmoc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MY3jR.hYBrF(this.njNibPNp, (Context) obj);
            }
        });
    }

    public final void r3XKhbvb() {
        if (this.binding != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            this.setMPinOptionAdapter = new GMtmhHQ(contextRequireContext, new N1vNRFSd(), this.options);
            net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf = this.binding;
            if (itX6BnZf == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                itX6BnZf = null;
            }
            RecyclerView recyclerView = itX6BnZf.vskcqLTQ;
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
            GMtmhHQ gMtmhHQ = this.setMPinOptionAdapter;
            if (gMtmhHQ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("setMPinOptionAdapter");
                gMtmhHQ = null;
            }
            recyclerView.setAdapter(gMtmhHQ);
            RecyclerView.VVpVRy itemAnimator = recyclerView.getItemAnimator();
            LksRT6 lksRT6 = itemAnimator instanceof LksRT6 ? (LksRT6) itemAnimator : null;
            if (lksRT6 != null) {
                lksRT6.yiLiUsMh(false);
            }
        }
    }

    public final void vpxfL5(int resultCode) {
        if (isAdded()) {
            dismissBottomSheet();
            Intent intent = new Intent();
            if (requireActivity().getIntent().getIntExtra("source", -1) != AXWzg4r.RFQ3AA8.AUTH_UPI_ONBOARDING.getVal()) {
                intent.putExtra("REDIRECT", CJRQRScanResultModel.KEY_ORIGIN);
                requireActivity().setResult(resultCode, intent);
                requireActivity().finish();
            } else {
                intent.setClass(requireContext(), UpiPluginMblCongratsActivity.class);
                intent.setFlags(603979776);
                intent.putExtra("REDIRECT", CJRQRScanResultModel.KEY_ORIGIN);
                startActivity(intent);
            }
        }
    }

    public final void xUx1Ru() {
        UpiSinglePspBankAccount selectedBankAccount;
        if (!isAdded() || getContext() == null) {
            return;
        }
        AfGFIA afGFIA = AfGFIA.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "mpin_reset_via_old_pin_status", "mpin_reset_success", null, "/aadhaar_dc_selection_screen", 8, null);
        Toast.makeText(requireContext(), Gyx10a.upi_reset_mpin_success, 1).show();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intent intent = new Intent();
        ItX6BnZf itX6BnZf = this.upiDetails;
        intent.putExtra("selected_bank", (itX6BnZf == null || (selectedBankAccount = itX6BnZf.getSelectedBankAccount()) == null) ? null : selectedBankAccount.getBank());
        ItX6BnZf itX6BnZf2 = this.upiDetails;
        intent.putExtra("selected_bank_object", itX6BnZf2 != null ? itX6BnZf2.getSelectedBankAccount() : null);
        Unit unit = Unit.INSTANCE;
        fragmentActivityRequireActivity.setResult(-1, intent);
        requireActivity().finish();
    }

    public final void xpUQKT(String selectedBank) {
        String string;
        if (selectedBank.length() > 0) {
            string = getString(Gyx10a.set_pin_option_note_details, selectedBank, selectedBank);
        } else {
            int i10 = Gyx10a.set_pin_option_note_details;
            int i11 = Gyx10a.set_pin_option_note_no_bank;
            string = getString(i10, getString(i11), getString(i11));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ExtensionsKt.ivfTYNl(this, net.one97.paytm.upi.HicDZW.orange_color_warning)), 0, 5, 18);
        net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf = this.binding;
        if (itX6BnZf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            itX6BnZf = null;
        }
        itX6BnZf.zigsCJW.setText(spannableStringBuilder);
    }

    public final void ydWkWRd() {
        if (this.binding != null) {
            if (getContext() != null) {
                AfGFIA afGFIA = AfGFIA.eszJ2B0a;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "consent_uncheck_nudge_loaded", null, null, "/aadhaar_dc_selection_screen", 12, null);
            }
            net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf = this.binding;
            if (itX6BnZf == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                itX6BnZf = null;
            }
            itX6BnZf.xINpNt2d.getRoot().setVisibility(0);
        }
    }

    public final void yuVF0a(String selectedBank, String last4Digit, List options, p057bo.MY3jR mY3jR, boolean isChangePin) {
        O0DWnU.eszJ2B0a("AOTP:PinResetOptionFragment", "selectedBank: " + selectedBank + " \n last4Digit: " + last4Digit + " \n options: " + options + " \n isChangePin: " + isChangePin);
        this.options = options;
        GMtmhHQ gMtmhHQ = null;
        if (!TextUtils.isEmpty(selectedBank) && !TextUtils.isEmpty(last4Digit)) {
            net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf = this.binding;
            if (itX6BnZf == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                itX6BnZf = null;
            }
            itX6BnZf.i2VlO.setText(getString(isChangePin ? Gyx10a.change_pin_title : Gyx10a.create_pin_title, selectedBank, last4Digit));
        } else if (TextUtils.isEmpty(selectedBank)) {
            net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf2 = this.binding;
            if (itX6BnZf2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                itX6BnZf2 = null;
            }
            itX6BnZf2.i2VlO.setText(getString(isChangePin ? Gyx10a.change_pin_title_no_bank : Gyx10a.create_pin_title_no_bank));
        } else {
            net.one97.paytm.upi.databinding.ItX6BnZf itX6BnZf3 = this.binding;
            if (itX6BnZf3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                itX6BnZf3 = null;
            }
            itX6BnZf3.i2VlO.setText(getString(isChangePin ? Gyx10a.change_pin_title_without_acc_num : Gyx10a.create_pin_title_without_acc_num, selectedBank));
        }
        GMtmhHQ gMtmhHQ2 = this.setMPinOptionAdapter;
        if (gMtmhHQ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("setMPinOptionAdapter");
        } else {
            gMtmhHQ = gMtmhHQ2;
        }
        gMtmhHQ.qLLw0g(this.options);
        if (mY3jR.osx7Pl0E() == p057bo.AAnYcst.AADHAAR && UpiGTMLoader.pv6OM().o8XBpFs().booleanValue()) {
            this.isConsentChecked = true;
        }
        this.isChangePin = isChangePin;
        Unit unit = Unit.INSTANCE;
        m4NIP(mY3jR, isChangePin);
        xpUQKT(selectedBank);
    }

    public final void zLvhw(UpiRefreshAccountResponse successModel) {
        ItX6BnZf itX6BnZf = this.upiDetails;
        List listListOf = CollectionsKt.listOf(UpiUtilsKT.cNOKsX(itX6BnZf != null ? itX6BnZf.getSelectedBankAccount() : null, successModel));
        ItX6BnZf itX6BnZf2 = this.upiDetails;
        this.upiDetails = itX6BnZf2 != null ? new ItX6BnZf.MY3jR(itX6BnZf2).dUI84(listListOf).eszJ2B0a() : null;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intent intent = new Intent(requireActivity(), (Class<?>) SetPinAadhaarCardActivity.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            intent.putExtras(arguments);
        }
        UpiRefreshAccountRespDetails respDetails = successModel.getRespDetails();
        intent.putStringArrayListExtra("key_supported_bank_format", respDetails != null ? respDetails.getSupportedRegMobFormats() : null);
        ItX6BnZf itX6BnZf3 = this.upiDetails;
        if (itX6BnZf3 != null) {
            intent.putExtra(SDKConstants.NATIVESDK_USER_UPI_DETAILS, itX6BnZf3);
        }
        fragmentActivityRequireActivity.startActivityForResult(intent, 102);
    }

    public final void b2Rm3GCi(final net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
        UpiSinglePspBankAccount selectedBankAccount;
        UpiSinglePspBankAccount selectedBankAccount2;
        Boolean setMpinViaDebit;
        if (!isAdded() || getContext() == null) {
            return;
        }
        AfGFIA afGFIA = AfGFIA.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        AfGFIA.zDWsfFRp(afGFIA, contextRequireContext, pdEt.OaLiWJ, error == null ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : error.getmErrorCode(), null, "/refresh_account_failed_error_popup", 8, null);
        String accountType = null;
        boolean zBooleanValue = true;
        if (StringsKt.equals(error != null ? error.getmErrorCode() : null, "1006", true)) {
            ZTkvew3.rrOpSI();
            String strUjRx4Hw0 = ujRx4Hw0();
            if (strUjRx4Hw0.length() == 0) {
                strUjRx4Hw0 = "reset_pin";
            }
            iQdQxA(this.launchForRefreshAccountDeB, strUjRx4Hw0);
            return;
        }
        ItX6BnZf itX6BnZf = this.upiDetails;
        if (itX6BnZf != null && (selectedBankAccount2 = itX6BnZf.getSelectedBankAccount()) != null && (setMpinViaDebit = selectedBankAccount2.getSetMpinViaDebit()) != null) {
            zBooleanValue = setMpinViaDebit.booleanValue();
        }
        boolean z10 = zBooleanValue;
        Yn.SFMiYa sFMiYa = Yn.SFMiYa.eszJ2B0a;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        String strIvfTYNl = ((p057bo.MY3jR) this.options.get(this.selected)).ivfTYNl();
        ItX6BnZf itX6BnZf2 = this.upiDetails;
        if (itX6BnZf2 != null && (selectedBankAccount = itX6BnZf2.getSelectedBankAccount()) != null) {
            accountType = selectedBankAccount.getAccountType();
        }
        bnJzqfq(sFMiYa.eLbhX59K(contextRequireContext2, "", new Function0() { // from class: co.H8UuVVi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MY3jR.bbm3Ae8Q(this.njNibPNp, error);
            }
        }, new Function0() { // from class: co.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MY3jR.nixfT0(this.njNibPNp, error);
            }
        }, new Function0() { // from class: co.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MY3jR.zqnm7T(this.njNibPNp, error);
            }
        }, new Function0() { // from class: co.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MY3jR.gPR8wSDL(this.njNibPNp, error);
            }
        }, new Function0() { // from class: co.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MY3jR.kNsovV(this.njNibPNp, error);
            }
        }, strIvfTYNl, accountType, z10, new Function0() { // from class: co.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MY3jR.aIDER(this.njNibPNp, error);
            }
        }));
    }
}
