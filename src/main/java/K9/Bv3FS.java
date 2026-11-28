package K9;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import com.airbnb.lottie.LottieAnimationView;
import com.travel.train.databinding.PreTIrctcGeneratePasswordBottomSheetBinding;
import com.travel.train.databinding.PreTIrctcUserIdEditTextLayoutBinding;
import com.travel.train.model.CJRTrainForgotPassword;
import com.travel.train.model.CJRTrainNetworkErrorModel;
import com.travel.train.utils.CJRTrainUtils;
import com.travel.train.viewmodel.CJRTrainIrctcPageViewModel;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 S2\u00020\u0001:\u0001TB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u001d\u0010\u0011\u001a\u00020\u0004*\u00020\u000e2\b\b\u0001\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u001b\u0010\fJ!\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u00020)2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b*\u0010+J-\u00101\u001a\u0004\u0018\u0001002\u0006\u0010-\u001a\u00020,2\b\u0010/\u001a\u0004\u0018\u00010.2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b1\u00102J!\u00104\u001a\u00020\u00042\u0006\u00103\u001a\u0002002\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0004\u0018\u00010\t2\u0006\u00106\u001a\u00020\t¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0004\b9\u0010\u0003J\u000f\u0010:\u001a\u00020\u0004H\u0016¢\u0006\u0004\b:\u0010\u0003R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010HR\u0016\u0010M\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010ER$\u0010R\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020O\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006U"}, d2 = {"LK9/Bv3FS;", "Lsd/W7Cnq5;", "<init>", "()V", "", "xdu68", "initViewModel", "initView", "egPsQi", "", "errorMessage", "ii763sXT", "(Ljava/lang/String;)V", "cHqesYC", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "colorResId", "kizXFy", "(Landroidx/constraintlayout/widget/ConstraintLayout;I)V", "sxFvHXY", "verQq", "ujRx4Hw0", "eYV4OT", "Lcom/travel/train/model/CJRTrainForgotPassword;", "forgotPassword", "awwDYus", "(Lcom/travel/train/model/CJRTrainForgotPassword;)V", "nZA6mbkU", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", Item.KEY_TAG, "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "key", "eKMa02P", "(Ljava/lang/String;)Ljava/lang/String;", "onResume", "onDestroyView", "Lcom/travel/train/databinding/PreTIrctcGeneratePasswordBottomSheetBinding;", "njNibPNp", "Lcom/travel/train/databinding/PreTIrctcGeneratePasswordBottomSheetBinding;", "mBinding", "Lcom/travel/train/viewmodel/CJRTrainIrctcPageViewModel;", "vo5p9AUA", "Lcom/travel/train/viewmodel/CJRTrainIrctcPageViewModel;", "mViewModel", "", "gmzPK", "Z", "mIsEmailMode", "zYD7SXW6", "Ljava/lang/String;", "mIRCTCUserId", "xINpNt2d", "mInput", "fdmP9GD", "mIsMobileEmailError", "", "", "vskcqLTQ", "Ljava/util/Map;", "mEventData", "pz7TsV", "MY3jR", "train_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Bv3FS extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean mIsMobileEmailError;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean mIsEmailMode;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public PreTIrctcGeneratePasswordBottomSheetBinding mBinding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public CJRTrainIrctcPageViewModel mViewModel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public Map mEventData;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String mInput;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String mIRCTCUserId;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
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

    /* JADX INFO: renamed from: K9.Bv3FS$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Bv3FS eszJ2B0a(String irctcUserId, Map map) {
            Intrinsics.checkNotNullParameter(irctcUserId, "irctcUserId");
            Bv3FS bv3FS = new Bv3FS();
            Bundle bundle = new Bundle();
            bundle.putString(p497q7.SFMiYa.IRCTC_USER_ID, irctcUserId);
            if (map != null) {
                bundle.putSerializable("event_data", new HashMap(map));
            }
            bv3FS.setArguments(bundle);
            return bv3FS;
        }

        public Companion() {
        }
    }

    public static final Unit aDAs2Wj(Bv3FS bv3FS, CJRTrainNetworkErrorModel cJRTrainNetworkErrorModel) {
        if (cJRTrainNetworkErrorModel != null) {
            bv3FS.nZA6mbkU(cJRTrainNetworkErrorModel.getmErrorMessage());
        }
        return Unit.INSTANCE;
    }

    public static final void bPMWP(Bv3FS bv3FS, View view) {
        bv3FS.mIsEmailMode = !bv3FS.mIsEmailMode;
        CJRTrainUtils.d3penA("train_irctc_page", bv3FS.eKMa02P("sourceStationCode"), bv3FS.eKMa02P("destinationStationCode"), bv3FS.eKMa02P("departureDate"), bv3FS.eKMa02P(Item.KEY_CLASS), bv3FS.eKMa02P("booking_status"), null, bv3FS.eKMa02P(p497q7.SFMiYa.EXTRA_TRAIN_QUOTA), null, null, bv3FS.mIsEmailMode ? "irctc_forgot_password_try_with_email_clicked" : "irctc_forgot_password_try_with_number_clicked", "/trains/irctc", bv3FS.requireContext(), null);
        bv3FS.egPsQi();
    }

    private final void cHqesYC() {
        final PreTIrctcGeneratePasswordBottomSheetBinding preTIrctcGeneratePasswordBottomSheetBinding = this.mBinding;
        if (preTIrctcGeneratePasswordBottomSheetBinding != null) {
            preTIrctcGeneratePasswordBottomSheetBinding.ivClose.setOnClickListener(new View.OnClickListener() { // from class: K9.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Bv3FS.y2LsG(this.njNibPNp, preTIrctcGeneratePasswordBottomSheetBinding, view);
                }
            });
            preTIrctcGeneratePasswordBottomSheetBinding.tvTryWithEmailMobile.setOnClickListener(new View.OnClickListener() { // from class: K9.N1vNRFSd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Bv3FS.bPMWP(this.njNibPNp, view);
                }
            });
            final PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding = preTIrctcGeneratePasswordBottomSheetBinding.includeMobileEmailEditTextLayout;
            preTIrctcUserIdEditTextLayoutBinding.etIrctcUserId.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: K9.XbU7b
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z10) {
                    Bv3FS.rVUZ0kT(this.njNibPNp, preTIrctcUserIdEditTextLayoutBinding, view, z10);
                }
            });
            com.travel.train.utils.NUIvmoc.mTWLV(com.travel.train.utils.NUIvmoc.eszJ2B0a, preTIrctcUserIdEditTextLayoutBinding.etIrctcUserId, null, new Function1() { // from class: K9.W7Cnq5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Bv3FS.k5jtefQd(this.njNibPNp, (String) obj);
                }
            }, null, 5, null);
            preTIrctcGeneratePasswordBottomSheetBinding.btnGetPassword.setOnClickListener(new View.OnClickListener() { // from class: K9.GU39Hcg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Bv3FS.oTNo2(this.njNibPNp, view);
                }
            });
        }
    }

    public static final Unit dtqdTx(Bv3FS bv3FS, CJRTrainForgotPassword cJRTrainForgotPassword) {
        if (cJRTrainForgotPassword != null) {
            bv3FS.awwDYus(cJRTrainForgotPassword);
        }
        return Unit.INSTANCE;
    }

    public static final boolean iQdQxA(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        return i10 == 4;
    }

    private final void initView() {
        PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding;
        EditText editText;
        egPsQi();
        PreTIrctcGeneratePasswordBottomSheetBinding preTIrctcGeneratePasswordBottomSheetBinding = this.mBinding;
        if (preTIrctcGeneratePasswordBottomSheetBinding == null || (preTIrctcUserIdEditTextLayoutBinding = preTIrctcGeneratePasswordBottomSheetBinding.includeMobileEmailEditTextLayout) == null || (editText = preTIrctcUserIdEditTextLayoutBinding.etIrctcUserId) == null) {
            return;
        }
        editText.post(new Runnable() { // from class: K9.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                Bv3FS.zHXKq7(this.njNibPNp);
            }
        });
    }

    private final void initViewModel() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.mViewModel = (CJRTrainIrctcPageViewModel) new KpPYc30(this, new N9.JQAVH(new N9.JQAVH.MY3jR(N9.JQAVH.AAnYcst.IRCTC_PAGE).eLbhX59K(H9.MY3jR.aXYSYCVY.eszJ2B0a(new I9.MY3jR(activity))))).eszJ2B0a(CJRTrainIrctcPageViewModel.class);
        }
    }

    public static final Unit k5jtefQd(Bv3FS bv3FS, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (bv3FS.mIsMobileEmailError) {
            bv3FS.ii763sXT(null);
            bv3FS.mIsMobileEmailError = false;
        }
        return Unit.INSTANCE;
    }

    public static final Unit l67YuttP(Bv3FS bv3FS, Boolean bool) {
        if (bool.booleanValue()) {
            bv3FS.ujRx4Hw0();
        } else {
            bv3FS.eYV4OT();
        }
        return Unit.INSTANCE;
    }

    public static final void oTNo2(Bv3FS bv3FS, View view) {
        CJRTrainUtils.d3penA("train_irctc_page", bv3FS.eKMa02P("sourceStationCode"), bv3FS.eKMa02P("destinationStationCode"), bv3FS.eKMa02P("departureDate"), bv3FS.eKMa02P(Item.KEY_CLASS), bv3FS.eKMa02P("booking_status"), bv3FS.mIsEmailMode ? "Email" : "number", bv3FS.eKMa02P(p497q7.SFMiYa.EXTRA_TRAIN_QUOTA), null, null, "irctc_forgot_password_get_password_clicked", "/trains/irctc", bv3FS.requireContext(), null);
        bv3FS.sxFvHXY();
    }

    public static final void rVUZ0kT(Bv3FS bv3FS, PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding, View view, boolean z10) {
        if (z10) {
            if (bv3FS.mIsMobileEmailError) {
                ConstraintLayout clIrctcUserIdEditText = preTIrctcUserIdEditTextLayoutBinding.clIrctcUserIdEditText;
                Intrinsics.checkNotNullExpressionValue(clIrctcUserIdEditText, "clIrctcUserIdEditText");
                bv3FS.kizXFy(clIrctcUserIdEditText, F9.AAnYcst.color_fd5154);
            } else {
                ConstraintLayout clIrctcUserIdEditText2 = preTIrctcUserIdEditTextLayoutBinding.clIrctcUserIdEditText;
                Intrinsics.checkNotNullExpressionValue(clIrctcUserIdEditText2, "clIrctcUserIdEditText");
                bv3FS.kizXFy(clIrctcUserIdEditText2, F9.AAnYcst.color_1145e2);
            }
            com.travel.train.utils.NUIvmoc.eszJ2B0a.uYRSwDm(preTIrctcUserIdEditTextLayoutBinding.tvHint);
            return;
        }
        if (bv3FS.mIsMobileEmailError) {
            ConstraintLayout clIrctcUserIdEditText3 = preTIrctcUserIdEditTextLayoutBinding.clIrctcUserIdEditText;
            Intrinsics.checkNotNullExpressionValue(clIrctcUserIdEditText3, "clIrctcUserIdEditText");
            bv3FS.kizXFy(clIrctcUserIdEditText3, F9.AAnYcst.color_fd5154);
        } else {
            ConstraintLayout clIrctcUserIdEditText4 = preTIrctcUserIdEditTextLayoutBinding.clIrctcUserIdEditText;
            Intrinsics.checkNotNullExpressionValue(clIrctcUserIdEditText4, "clIrctcUserIdEditText");
            bv3FS.kizXFy(clIrctcUserIdEditText4, F9.AAnYcst.color_21101010);
        }
        com.travel.train.utils.NUIvmoc.eszJ2B0a.eLbhX59K(preTIrctcUserIdEditTextLayoutBinding.tvHint);
    }

    private final void verQq() {
        CJRTrainIrctcPageViewModel cJRTrainIrctcPageViewModel = this.mViewModel;
        if (cJRTrainIrctcPageViewModel != null) {
            cJRTrainIrctcPageViewModel.hOufK().observe(getViewLifecycleOwner(), new AAnYcst(new Function1() { // from class: K9.HicDZW
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Bv3FS.l67YuttP(this.njNibPNp, (Boolean) obj);
                }
            }));
            cJRTrainIrctcPageViewModel.znIff().observe(getViewLifecycleOwner(), new AAnYcst(new Function1() { // from class: K9.JQAVH
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Bv3FS.dtqdTx(this.njNibPNp, (CJRTrainForgotPassword) obj);
                }
            }));
            cJRTrainIrctcPageViewModel.mO2eijT().observe(getViewLifecycleOwner(), new AAnYcst(new Function1() { // from class: K9.Lx1jI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Bv3FS.aDAs2Wj(this.njNibPNp, (CJRTrainNetworkErrorModel) obj);
                }
            }));
        }
    }

    public static final Bv3FS wfoNLtWI(String str, Map map) {
        return INSTANCE.eszJ2B0a(str, map);
    }

    private final void xdu68() {
        Bundle arguments = getArguments();
        Map map = null;
        String string = arguments != null ? arguments.getString(p497q7.SFMiYa.IRCTC_USER_ID) : null;
        if (string == null) {
            string = "";
        }
        this.mIRCTCUserId = string;
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle arguments2 = getArguments();
            HashMap map2 = arguments2 != null ? (HashMap) arguments2.getSerializable("event_data", HashMap.class) : null;
            if (map2 != null) {
                map = map2;
            }
        } else {
            Bundle arguments3 = getArguments();
            Serializable serializable = arguments3 != null ? arguments3.getSerializable("event_data") : null;
            if (serializable instanceof Map) {
                map = (Map) serializable;
            }
        }
        this.mEventData = map;
    }

    public static final void y2LsG(Bv3FS bv3FS, PreTIrctcGeneratePasswordBottomSheetBinding preTIrctcGeneratePasswordBottomSheetBinding, View view) {
        CJRTrainUtils.d3penA("train_irctc_page", bv3FS.eKMa02P("sourceStationCode"), bv3FS.eKMa02P("destinationStationCode"), bv3FS.eKMa02P("departureDate"), bv3FS.eKMa02P(Item.KEY_CLASS), bv3FS.eKMa02P("booking_status"), null, bv3FS.eKMa02P(p497q7.SFMiYa.EXTRA_TRAIN_QUOTA), null, null, "irctc_forgot_password_cross_clicked", "/trains/irctc", bv3FS.requireContext(), null);
        com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
        EditText etIrctcUserId = preTIrctcGeneratePasswordBottomSheetBinding.includeMobileEmailEditTextLayout.etIrctcUserId;
        Intrinsics.checkNotNullExpressionValue(etIrctcUserId, "etIrctcUserId");
        nUIvmoc.aXYSYCVY(etIrctcUserId);
        bv3FS.dismissAllowingStateLoss();
    }

    public static final void zHXKq7(Bv3FS bv3FS) {
        PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding;
        EditText editText;
        PreTIrctcGeneratePasswordBottomSheetBinding preTIrctcGeneratePasswordBottomSheetBinding = bv3FS.mBinding;
        if (preTIrctcGeneratePasswordBottomSheetBinding == null || (preTIrctcUserIdEditTextLayoutBinding = preTIrctcGeneratePasswordBottomSheetBinding.includeMobileEmailEditTextLayout) == null || (editText = preTIrctcUserIdEditTextLayoutBinding.etIrctcUserId) == null) {
            return;
        }
        com.travel.train.utils.NUIvmoc.eszJ2B0a.qLLw0g(editText);
    }

    public final void awwDYus(CJRTrainForgotPassword forgotPassword) {
        String string;
        CJRTrainForgotPassword.CJRForgotPasswordMessage resendOTPMessage;
        String result;
        Context applicationContext;
        CJRTrainForgotPassword.CJRForgotPasswordStatus forgotPasswordStatus = forgotPassword.getForgotPasswordStatus();
        if (forgotPasswordStatus == null || (result = forgotPasswordStatus.getResult()) == null || !StringsKt.equals(result, "success", true)) {
            CJRTrainForgotPassword.CJRForgotPasswordStatus forgotPasswordStatus2 = forgotPassword.getForgotPasswordStatus();
            if (forgotPasswordStatus2 == null || (resendOTPMessage = forgotPasswordStatus2.getResendOTPMessage()) == null || (string = resendOTPMessage.getMessage()) == null) {
                string = getString(F9.W7Cnq5.some_went_wrong);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            String str = string;
            CJRTrainUtils.d3penA("train_irctc_page", eKMa02P("sourceStationCode"), eKMa02P("destinationStationCode"), eKMa02P("departureDate"), eKMa02P(Item.KEY_CLASS), eKMa02P("booking_status"), null, eKMa02P(p497q7.SFMiYa.EXTRA_TRAIN_QUOTA), str, null, "irctc_forgot_password_get_password_error", "/trains/irctc", requireContext(), null);
            ii763sXT(str);
            return;
        }
        Context context = getContext();
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            com.travel.train.utils.VI3TfJlk.eszJ2B0a.eLbhX59K(applicationContext).wtGiK9b("forgot_password_irctc_user_id", this.mIRCTCUserId, false);
        }
        AXWzg4r.Companion companion = AXWzg4r.INSTANCE;
        AXWzg4r.LNd998w lNd998w = AXWzg4r.LNd998w.SENDING_PASSWORD;
        String str2 = this.mInput;
        Intrinsics.checkNotNull(str2);
        AXWzg4r aXWzg4rEszJ2B0a = companion.eszJ2B0a(lNd998w, str2, this.mIsEmailMode ? AXWzg4r.AAnYcst.EMAIL : AXWzg4r.AAnYcst.PHONE, this.mEventData);
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        aXWzg4rEszJ2B0a.show(parentFragmentManager, "FJRIrctcPasswordBottomSheetFragment");
        dismissAllowingStateLoss();
    }

    public final String eKMa02P(String key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Map map = this.mEventData;
        if (map == null || (obj = map.get(key)) == null) {
            return null;
        }
        return obj.toString();
    }

    public final void eYV4OT() {
        PreTIrctcGeneratePasswordBottomSheetBinding preTIrctcGeneratePasswordBottomSheetBinding = this.mBinding;
        if (preTIrctcGeneratePasswordBottomSheetBinding != null) {
            LottieAnimationView lottieAnimationView = preTIrctcGeneratePasswordBottomSheetBinding.lottieLoader;
            lottieAnimationView.setVisibility(8);
            lottieAnimationView.cancelAnimation();
            Button button = preTIrctcGeneratePasswordBottomSheetBinding.btnGetPassword;
            button.setText(getString(F9.W7Cnq5.irctc_get_password));
            button.setEnabled(true);
        }
    }

    public final void egPsQi() {
        PreTIrctcGeneratePasswordBottomSheetBinding preTIrctcGeneratePasswordBottomSheetBinding = this.mBinding;
        if (preTIrctcGeneratePasswordBottomSheetBinding != null) {
            PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding = preTIrctcGeneratePasswordBottomSheetBinding.includeMobileEmailEditTextLayout;
            if (this.mIsEmailMode) {
                preTIrctcUserIdEditTextLayoutBinding.tvHint.setText(getString(F9.W7Cnq5.irctc_registered_email));
                preTIrctcUserIdEditTextLayoutBinding.etIrctcUserId.setInputType(32);
            } else {
                preTIrctcUserIdEditTextLayoutBinding.tvHint.setText(getString(F9.W7Cnq5.irctc_registered_mobile_number));
                preTIrctcUserIdEditTextLayoutBinding.etIrctcUserId.setInputType(3);
            }
            preTIrctcUserIdEditTextLayoutBinding.etIrctcUserId.setText("");
            com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
            nUIvmoc.eLbhX59K(preTIrctcUserIdEditTextLayoutBinding.ivUserIcon);
            nUIvmoc.eLbhX59K(preTIrctcUserIdEditTextLayoutBinding.tvForgotId);
            String string = this.mIsEmailMode ? getString(F9.W7Cnq5.irctc_password_will_be_sent_email, this.mIRCTCUserId) : getString(F9.W7Cnq5.irctc_password_will_be_sent_mobile, this.mIRCTCUserId);
            Intrinsics.checkNotNull(string);
            String str = "(" + this.mIRCTCUserId + ")";
            SpannableString spannableString = new SpannableString(string);
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, str, 0, false, 6, (Object) null);
            if (iIndexOf$default != -1) {
                spannableString.setSpan(new StyleSpan(1), iIndexOf$default, str.length() + iIndexOf$default, 17);
            }
            preTIrctcGeneratePasswordBottomSheetBinding.tvSubTitle.setText(spannableString);
            preTIrctcGeneratePasswordBottomSheetBinding.tvTryWithEmailMobile.setText(this.mIsEmailMode ? getString(F9.W7Cnq5.irctc_try_with_mobile_number) : getString(F9.W7Cnq5.irctc_try_with_email_id));
            ii763sXT(null);
        }
    }

    public final void ii763sXT(String errorMessage) {
        PreTIrctcGeneratePasswordBottomSheetBinding preTIrctcGeneratePasswordBottomSheetBinding = this.mBinding;
        if (preTIrctcGeneratePasswordBottomSheetBinding != null) {
            PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding = preTIrctcGeneratePasswordBottomSheetBinding.includeMobileEmailEditTextLayout;
            if (TextUtils.isEmpty(errorMessage)) {
                TextView textView = preTIrctcUserIdEditTextLayoutBinding.tvErrorMessage;
                textView.setText("");
                com.travel.train.utils.NUIvmoc.eszJ2B0a.eLbhX59K(textView);
                ConstraintLayout clIrctcUserIdEditText = preTIrctcUserIdEditTextLayoutBinding.clIrctcUserIdEditText;
                Intrinsics.checkNotNullExpressionValue(clIrctcUserIdEditText, "clIrctcUserIdEditText");
                kizXFy(clIrctcUserIdEditText, F9.AAnYcst.color_1145e2);
                TextView textView2 = preTIrctcUserIdEditTextLayoutBinding.tvHint;
                textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView2.getContext(), F9.AAnYcst.color_8A101010));
                return;
            }
            this.mIsMobileEmailError = true;
            ConstraintLayout clIrctcUserIdEditText2 = preTIrctcUserIdEditTextLayoutBinding.clIrctcUserIdEditText;
            Intrinsics.checkNotNullExpressionValue(clIrctcUserIdEditText2, "clIrctcUserIdEditText");
            int i10 = F9.AAnYcst.color_fd5154;
            kizXFy(clIrctcUserIdEditText2, i10);
            TextView textView3 = preTIrctcUserIdEditTextLayoutBinding.tvHint;
            textView3.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView3.getContext(), i10));
            TextView textView4 = preTIrctcUserIdEditTextLayoutBinding.tvErrorMessage;
            textView4.setText(errorMessage);
            com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
            nUIvmoc.uYRSwDm(textView4);
            EditText etIrctcUserId = preTIrctcUserIdEditTextLayoutBinding.etIrctcUserId;
            Intrinsics.checkNotNullExpressionValue(etIrctcUserId, "etIrctcUserId");
            nUIvmoc.qLLw0g(etIrctcUserId);
        }
    }

    public final void kizXFy(ConstraintLayout constraintLayout, int i10) {
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(constraintLayout.getContext(), F9.LNd998w.pre_t_background_transaparent_border_4271ff_rounded_8dp);
        if (drawableOsx7Pl0E != null) {
            try {
                Drawable drawableJAM6dcNA = kvnq9ju.MY3jR.jAM6dcNA(drawableOsx7Pl0E);
                Intrinsics.checkNotNullExpressionValue(drawableJAM6dcNA, "wrap(...)");
                kvnq9ju.MY3jR.uYRSwDm(drawableJAM6dcNA, fc6oya3h.RFQ3AA8.eLbhX59K(constraintLayout.getContext(), i10));
                drawableOsx7Pl0E = drawableJAM6dcNA;
            } catch (Exception unused) {
            }
            constraintLayout.setBackground(drawableOsx7Pl0E);
        }
    }

    public final void nZA6mbkU(String errorMessage) {
        String str;
        if (errorMessage == null) {
            String string = getString(F9.W7Cnq5.some_went_wrong);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            str = string;
        } else {
            str = errorMessage;
        }
        CJRTrainUtils.d3penA("train_irctc_page", eKMa02P("sourceStationCode"), eKMa02P("destinationStationCode"), eKMa02P("departureDate"), eKMa02P(Item.KEY_CLASS), eKMa02P("booking_status"), null, eKMa02P(p497q7.SFMiYa.EXTRA_TRAIN_QUOTA), str, null, "irctc_forgot_password_get_password_error", "/trains/irctc", requireContext(), null);
        ii763sXT(str);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ssvz6b3.MY3jR.aXYSYCVY(context);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, F9.GU39Hcg.TrainBottomSheetStyle);
        setCancelable(false);
        xdu68();
        initViewModel();
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: K9.AAnYcst
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                return Bv3FS.iQdQxA(dialogInterface, i10, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        PreTIrctcGeneratePasswordBottomSheetBinding preTIrctcGeneratePasswordBottomSheetBindingInflate = PreTIrctcGeneratePasswordBottomSheetBinding.inflate(inflater, container, false);
        this.mBinding = preTIrctcGeneratePasswordBottomSheetBindingInflate;
        if (preTIrctcGeneratePasswordBottomSheetBindingInflate != null) {
            return preTIrctcGeneratePasswordBottomSheetBindingInflate.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        LottieAnimationView lottieAnimationView;
        PreTIrctcGeneratePasswordBottomSheetBinding preTIrctcGeneratePasswordBottomSheetBinding = this.mBinding;
        if (preTIrctcGeneratePasswordBottomSheetBinding != null && (lottieAnimationView = preTIrctcGeneratePasswordBottomSheetBinding.lottieLoader) != null) {
            lottieAnimationView.cancelAnimation();
        }
        this.mBinding = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ssvz6b3.MY3jR.aXYSYCVY(activity);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        cHqesYC();
        verQq();
        CJRTrainUtils.d3penA("train_irctc_page", eKMa02P("sourceStationCode"), eKMa02P("destinationStationCode"), eKMa02P("departureDate"), eKMa02P(Item.KEY_CLASS), eKMa02P("booking_status"), null, eKMa02P(p497q7.SFMiYa.EXTRA_TRAIN_QUOTA), null, null, "irctc_forgot_password_bottom_sheet_loaded", "/trains/irctc", requireContext(), null);
    }

    @Override // androidx.fragment.app.VVpVRy
    public void show(FragmentManager fragmentManager, String tag) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        uvR31TdRtsRj.ivfTYNl(this, tag);
        uvR31TdRtsRj.uTIfLNK0();
    }

    public final void sxFvHXY() {
        String string;
        PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding;
        EditText editText;
        PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding2;
        EditText editText2;
        PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding3;
        EditText editText3;
        Editable text;
        String string2;
        PreTIrctcGeneratePasswordBottomSheetBinding preTIrctcGeneratePasswordBottomSheetBinding = this.mBinding;
        if (preTIrctcGeneratePasswordBottomSheetBinding == null || (preTIrctcUserIdEditTextLayoutBinding3 = preTIrctcGeneratePasswordBottomSheetBinding.includeMobileEmailEditTextLayout) == null || (editText3 = preTIrctcUserIdEditTextLayoutBinding3.etIrctcUserId) == null || (text = editText3.getText()) == null || (string2 = text.toString()) == null || (string = StringsKt.trim((CharSequence) string2).toString()) == null) {
            string = "";
        }
        this.mInput = string;
        if (TextUtils.isEmpty(string)) {
            if (this.mIsEmailMode) {
                ii763sXT(getString(F9.W7Cnq5.traveller_empty_field_message, getString(F9.W7Cnq5.sign_up_email_id)));
                return;
            } else {
                ii763sXT(getString(F9.W7Cnq5.traveller_empty_field_message, getString(F9.W7Cnq5.mobile_number)));
                return;
            }
        }
        if (this.mIsEmailMode) {
            if (!p497q7.Lx1jI.rFPiQv6(this.mInput, requireContext(), false)) {
                ii763sXT(getString(F9.W7Cnq5.please_enter_valid_input_field, getString(F9.W7Cnq5.sign_up_email_id)));
                return;
            }
            PreTIrctcGeneratePasswordBottomSheetBinding preTIrctcGeneratePasswordBottomSheetBinding2 = this.mBinding;
            if (preTIrctcGeneratePasswordBottomSheetBinding2 != null && (preTIrctcUserIdEditTextLayoutBinding2 = preTIrctcGeneratePasswordBottomSheetBinding2.includeMobileEmailEditTextLayout) != null && (editText2 = preTIrctcUserIdEditTextLayoutBinding2.etIrctcUserId) != null) {
                com.travel.train.utils.NUIvmoc.eszJ2B0a.aXYSYCVY(editText2);
            }
            CJRTrainIrctcPageViewModel cJRTrainIrctcPageViewModel = this.mViewModel;
            if (cJRTrainIrctcPageViewModel != null) {
                String str = this.mIRCTCUserId;
                Intrinsics.checkNotNull(str);
                String str2 = this.mInput;
                Intrinsics.checkNotNull(str2);
                cJRTrainIrctcPageViewModel.hk3cm(str, str2, true);
                return;
            }
            return;
        }
        String str3 = this.mInput;
        Intrinsics.checkNotNull(str3);
        String strFk0tr = CJRTrainUtils.fk0tr(str3);
        if (strFk0tr.length() != 10 || !new Regex("[0-9]+").matches(strFk0tr)) {
            ii763sXT(getString(F9.W7Cnq5.irctc_user_mobile_number_error_1));
            return;
        }
        PreTIrctcGeneratePasswordBottomSheetBinding preTIrctcGeneratePasswordBottomSheetBinding3 = this.mBinding;
        if (preTIrctcGeneratePasswordBottomSheetBinding3 != null && (preTIrctcUserIdEditTextLayoutBinding = preTIrctcGeneratePasswordBottomSheetBinding3.includeMobileEmailEditTextLayout) != null && (editText = preTIrctcUserIdEditTextLayoutBinding.etIrctcUserId) != null) {
            com.travel.train.utils.NUIvmoc.eszJ2B0a.aXYSYCVY(editText);
        }
        CJRTrainIrctcPageViewModel cJRTrainIrctcPageViewModel2 = this.mViewModel;
        if (cJRTrainIrctcPageViewModel2 != null) {
            String str4 = this.mIRCTCUserId;
            Intrinsics.checkNotNull(str4);
            String str5 = this.mInput;
            Intrinsics.checkNotNull(str5);
            cJRTrainIrctcPageViewModel2.hk3cm(str4, str5, false);
        }
    }

    public final void ujRx4Hw0() {
        PreTIrctcGeneratePasswordBottomSheetBinding preTIrctcGeneratePasswordBottomSheetBinding = this.mBinding;
        if (preTIrctcGeneratePasswordBottomSheetBinding != null) {
            LottieAnimationView lottieAnimationView = preTIrctcGeneratePasswordBottomSheetBinding.lottieLoader;
            if (lottieAnimationView.getVisibility() != 0) {
                lottieAnimationView.setAnimationFromUrl("https://paytm-travel-mum-akamai.paytm.com/trains/images/white_dot_loader.json");
                lottieAnimationView.playAnimation();
                lottieAnimationView.setRepeatCount(-1);
                lottieAnimationView.setVisibility(0);
            }
            Button button = preTIrctcGeneratePasswordBottomSheetBinding.btnGetPassword;
            button.setText("");
            button.setEnabled(false);
        }
    }
}
