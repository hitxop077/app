package K9;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.webkit.URLUtil;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.travel.train.databinding.PreTConfirmIrctcDetailsBottomsheetLayoutBinding;
import com.travel.train.databinding.PreTRecentlyUsedIrctcIdItemBinding;
import com.travel.train.model.CJRExistingIrctcId;
import com.travel.train.model.CJRIRCTCUserStatus;
import com.travel.train.model.CJRIRCTCuserId;
import com.travel.train.model.CJRNewErrorFormat;
import com.travel.train.model.CJRTrainRecentBooking;
import com.travel.train.utils.CJRTrainUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u0086\u00012\u00020\u0001:\u0002\u0087\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010!\u001a\u00020\u0004*\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\u0003J!\u0010*\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\fH\u0002¢\u0006\u0004\b-\u0010\u000fJ\u0017\u0010.\u001a\u00020\f2\u0006\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0004H\u0002¢\u0006\u0004\b0\u0010\u0003J\u000f\u00101\u001a\u00020\u0004H\u0002¢\u0006\u0004\b1\u0010\u0003J)\u00104\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00042\u0006\u00106\u001a\u00020\fH\u0002¢\u0006\u0004\b7\u0010\u000fJ!\u0010;\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u001d2\b\u0010:\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u00020\u00042\b\u0010,\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b=\u0010\u000fJ\u0017\u0010@\u001a\u00020\u00042\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0004H\u0002¢\u0006\u0004\bB\u0010\u0003J\u000f\u0010C\u001a\u00020\u0004H\u0002¢\u0006\u0004\bC\u0010\u0003J\u0017\u0010F\u001a\u00020\u00042\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bF\u0010GJ\u0019\u0010J\u001a\u00020\u00042\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bJ\u0010KJ-\u0010Q\u001a\u0004\u0018\u00010P2\u0006\u0010M\u001a\u00020L2\b\u0010O\u001a\u0004\u0018\u00010N2\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bQ\u0010RJ!\u0010T\u001a\u00020\u00042\u0006\u0010S\u001a\u00020P2\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bT\u0010UJ!\u0010Y\u001a\u00020\u00042\u0006\u0010W\u001a\u00020V2\b\u0010X\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\u0004H\u0016¢\u0006\u0004\b[\u0010\u0003J\u000f\u0010\\\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\\\u0010\u0003J\u0017\u0010_\u001a\u00020\u00042\u0006\u0010^\u001a\u00020]H\u0016¢\u0006\u0004\b_\u0010`R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010l\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010p\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR!\u0010v\u001a\b\u0012\u0004\u0012\u00020'0q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR!\u0010y\u001a\b\u0012\u0004\u0012\u00020'0q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bw\u0010s\u001a\u0004\bx\u0010uR\u0018\u0010}\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0017\u0010\u0080\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0018\u0010\u0082\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u007fR\u0019\u0010\u0085\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0088\u0001"}, d2 = {"LK9/BgOcqi;", "Lsd/W7Cnq5;", "<init>", "()V", "", "initValues", "k5jtefQd", "l67YuttP", "bglEEIR", "initView", "initAdapter", "ii763sXT", "", "errorMessage", "nXpFZpm", "(Ljava/lang/String;)V", "action", "label", "lJbmTkk", "(Ljava/lang/String;Ljava/lang/String;)V", "", "isEnable", "verQq", "(Z)V", "hKDYFgjB", "xUx1Ru", "b2Rm3GCi", "bnJzqfq", "ydWkWRd", "", "dtqdTx", "()I", "Landroid/widget/EditText;", "jMuFaJ", "(Landroid/widget/EditText;)V", "userId", "o5jRF", "(Ljava/lang/String;)Z", "yx4qN1St", "Lcom/travel/train/model/CJRIRCTCuserId;", "selectedRecentlyUsedIrctcId", "irctcUserId", "oTNo2", "(Lcom/travel/train/model/CJRIRCTCuserId;Ljava/lang/String;)V", "message", "vpxfL5", "aDAs2Wj", "(Ljava/lang/String;)Ljava/lang/String;", "ujRx4Hw0", "qCGxj", "Lcom/travel/train/model/CJRIRCTCUserStatus;", "ijrPaytmDataModel", "rVUZ0kT", "(Lcom/travel/train/model/CJRIRCTCUserStatus;Lcom/travel/train/model/CJRIRCTCuserId;Ljava/lang/String;)V", "newUserId", "y2LsG", "statusCode", "Lcom/paytm/network/model/NetworkCustomError;", "networkError", "iQdQxA", "(ILcom/paytm/network/model/NetworkCustomError;)V", "hmKWj3", "Lcom/paytm/network/CJRCommonNetworkCall;", "networking", "qi41xwp", "(Lcom/paytm/network/CJRCommonNetworkCall;)V", "bPMWP", "yCg4C59z", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", Item.KEY_TAG, "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "onResume", "onDestroyView", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lcom/travel/train/databinding/PreTConfirmIrctcDetailsBottomsheetLayoutBinding;", "njNibPNp", "Lcom/travel/train/databinding/PreTConfirmIrctcDetailsBottomsheetLayoutBinding;", "mBinding", "LG9/RFQ3AA8;", "vo5p9AUA", "LG9/RFQ3AA8;", "mCJRRecentlyUsedIrctcIdsAdapter", "LL9/RFQ3AA8;", "gmzPK", "LL9/RFQ3AA8;", "mIrctcUserIdListener", "Lcom/travel/train/model/CJRTrainRecentBooking$RecentBookingBody;", "zYD7SXW6", "Lcom/travel/train/model/CJRTrainRecentBooking$RecentBookingBody;", "mCJRTrainRecentBookingDetails", "", "xINpNt2d", "Lkotlin/Lazy;", "zHXKq7", "()Ljava/util/List;", "mRecentlyUsedIrctcIdsDetailsCollapsedList", "fdmP9GD", "wfoNLtWI", "mRecentlyUsedIrctcIdsDetailsExpandedList", "Landroid/app/ProgressDialog;", "vskcqLTQ", "Landroid/app/ProgressDialog;", "mProgressDialog", "pz7TsV", "Z", "isShowMoreClicked", "dNE3s", "isExistingIrctcIdRadioButtonChecked", "i2VlO", "Ljava/lang/String;", "mIrctcId", "zigsCJW", "MY3jR", "train_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BgOcqi extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean isExistingIrctcIdRadioButtonChecked;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public L9.RFQ3AA8 mIrctcUserIdListener;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public PreTConfirmIrctcDetailsBottomsheetLayoutBinding mBinding;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean isShowMoreClicked;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public G9.RFQ3AA8 mCJRRecentlyUsedIrctcIdsAdapter;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ProgressDialog mProgressDialog;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public CJRTrainRecentBooking.RecentBookingBody mCJRTrainRecentBookingDetails;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy mRecentlyUsedIrctcIdsDetailsCollapsedList = LazyKt.lazy(new Function0() { // from class: K9.GMtmhHQ
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BgOcqi.l9JoL();
        }
    });

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy mRecentlyUsedIrctcIdsDetailsExpandedList = LazyKt.lazy(new Function0() { // from class: K9.RNKsLmd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BgOcqi.hTBFqFPh();
        }
    });

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String mIrctcId = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ CJRIRCTCuserId vo5p9AUA;

        public AAnYcst(CJRIRCTCuserId cJRIRCTCuserId, String str) {
            this.vo5p9AUA = cJRIRCTCuserId;
            this.gmzPK = str;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            BgOcqi.this.iQdQxA(i10, networkCustomError);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (BgOcqi.this.getActivity() != null) {
                FragmentActivity activity = BgOcqi.this.getActivity();
                if (activity == null || !activity.isFinishing()) {
                    BgOcqi.this.ujRx4Hw0();
                    if (iJRPaytmDataModel == null || !(iJRPaytmDataModel instanceof CJRIRCTCUserStatus)) {
                        return;
                    }
                    BgOcqi.this.qCGxj();
                    BgOcqi.this.rVUZ0kT((CJRIRCTCUserStatus) iJRPaytmDataModel, this.vo5p9AUA, this.gmzPK);
                }
            }
        }
    }

    /* JADX INFO: renamed from: K9.BgOcqi$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BgOcqi eszJ2B0a(Bundle args) {
            Intrinsics.checkNotNullParameter(args, "args");
            BgOcqi bgOcqi = new BgOcqi();
            bgOcqi.setArguments(args);
            return bgOcqi;
        }

        public Companion() {
        }
    }

    public static final Unit aIDER(BgOcqi bgOcqi, PreTRecentlyUsedIrctcIdItemBinding preTRecentlyUsedIrctcIdItemBinding, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (bgOcqi.o5jRF(userId)) {
            bgOcqi.mIrctcId = userId;
            bgOcqi.nXpFZpm(null);
            bgOcqi.verQq(true);
        } else {
            bgOcqi.nXpFZpm(bgOcqi.getString(F9.W7Cnq5.username_validation_condition_text));
            bgOcqi.verQq(false);
        }
        if (TextUtils.isEmpty(userId)) {
            com.travel.train.utils.NUIvmoc.eszJ2B0a.eLbhX59K(preTRecentlyUsedIrctcIdItemBinding.ivClearEditText);
        } else {
            ImageView ivClearEditText = preTRecentlyUsedIrctcIdItemBinding.ivClearEditText;
            Intrinsics.checkNotNullExpressionValue(ivClearEditText, "ivClearEditText");
            if (ivClearEditText.getVisibility() != 0) {
                com.travel.train.utils.NUIvmoc.eszJ2B0a.uYRSwDm(preTRecentlyUsedIrctcIdItemBinding.ivClearEditText);
            }
        }
        return Unit.INSTANCE;
    }

    private final void b2Rm3GCi() {
        PreTConfirmIrctcDetailsBottomsheetLayoutBinding preTConfirmIrctcDetailsBottomsheetLayoutBinding = this.mBinding;
        if (preTConfirmIrctcDetailsBottomsheetLayoutBinding != null) {
            preTConfirmIrctcDetailsBottomsheetLayoutBinding.ivClose.setOnClickListener(new View.OnClickListener() { // from class: K9.QChIE25g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BgOcqi.bbm3Ae8Q(this.njNibPNp, view);
                }
            });
            preTConfirmIrctcDetailsBottomsheetLayoutBinding.tvForgotIrctcUserId.setOnClickListener(new View.OnClickListener() { // from class: K9.UvR31Td
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BgOcqi.nixfT0(this.njNibPNp, view);
                }
            });
            preTConfirmIrctcDetailsBottomsheetLayoutBinding.vwViewMoreOrLess.setOnClickListener(new View.OnClickListener() { // from class: K9.O0DWnU
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BgOcqi.zqnm7T(this.njNibPNp, view);
                }
            });
            final PreTRecentlyUsedIrctcIdItemBinding preTRecentlyUsedIrctcIdItemBinding = preTConfirmIrctcDetailsBottomsheetLayoutBinding.clEnterExistingIrctcId;
            preTRecentlyUsedIrctcIdItemBinding.rbIrctcId.setOnClickListener(new View.OnClickListener() { // from class: K9.QLaNltKD
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BgOcqi.gPR8wSDL(this.njNibPNp, preTRecentlyUsedIrctcIdItemBinding, view);
                }
            });
            preTRecentlyUsedIrctcIdItemBinding.etEnterExistingIrctcId.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: K9.YcaGN
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z10) {
                    BgOcqi.kNsovV(preTRecentlyUsedIrctcIdItemBinding, view, z10);
                }
            });
            com.travel.train.utils.NUIvmoc.mTWLV(com.travel.train.utils.NUIvmoc.eszJ2B0a, preTRecentlyUsedIrctcIdItemBinding.etEnterExistingIrctcId, null, new Function1() { // from class: K9.CWlPQz9u
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BgOcqi.aIDER(this.njNibPNp, preTRecentlyUsedIrctcIdItemBinding, (String) obj);
                }
            }, null, 5, null);
            preTRecentlyUsedIrctcIdItemBinding.ivClearEditText.setOnClickListener(new View.OnClickListener() { // from class: K9.ZKBAd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BgOcqi.yuVF0a(preTRecentlyUsedIrctcIdItemBinding, view);
                }
            });
            preTConfirmIrctcDetailsBottomsheetLayoutBinding.vwCreateNewIrctcAccount.setOnClickListener(new View.OnClickListener() { // from class: K9.EY5bX
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BgOcqi.eeNMl(this.njNibPNp, view);
                }
            });
            CJRTrainUtils.eTQUrp(preTConfirmIrctcDetailsBottomsheetLayoutBinding.btnProceed, new Function0() { // from class: K9.Qq2TyU2J
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BgOcqi.r3XKhbvb(this.njNibPNp);
                }
            });
        }
    }

    public static final void bbm3Ae8Q(BgOcqi bgOcqi, View view) {
        bgOcqi.lJbmTkk("irctc_user_list_closed", String.valueOf(bgOcqi.wfoNLtWI().size()));
        bgOcqi.ii763sXT();
        bgOcqi.dismiss();
    }

    public static final Unit eLTtT(BgOcqi bgOcqi, CJRIRCTCuserId it2) {
        PreTRecentlyUsedIrctcIdItemBinding preTRecentlyUsedIrctcIdItemBinding;
        Intrinsics.checkNotNullParameter(it2, "it");
        String str = it2.getmUserId();
        if (str == null) {
            str = "";
        }
        bgOcqi.mIrctcId = str;
        bgOcqi.isExistingIrctcIdRadioButtonChecked = false;
        PreTConfirmIrctcDetailsBottomsheetLayoutBinding preTConfirmIrctcDetailsBottomsheetLayoutBinding = bgOcqi.mBinding;
        if (preTConfirmIrctcDetailsBottomsheetLayoutBinding != null && (preTRecentlyUsedIrctcIdItemBinding = preTConfirmIrctcDetailsBottomsheetLayoutBinding.clEnterExistingIrctcId) != null) {
            preTRecentlyUsedIrctcIdItemBinding.rbIrctcId.setChecked(false);
            bgOcqi.ii763sXT();
            preTRecentlyUsedIrctcIdItemBinding.etEnterExistingIrctcId.clearFocus();
            bgOcqi.nXpFZpm(null);
        }
        bgOcqi.lJbmTkk("irctc_user_list_account_clicked", String.valueOf(bgOcqi.wfoNLtWI().size()));
        bgOcqi.verQq(com.travel.train.utils.NUIvmoc.eszJ2B0a.zPJpxWz(Boolean.valueOf(it2.getCanProceed())));
        return Unit.INSTANCE;
    }

    public static final void eeNMl(BgOcqi bgOcqi, View view) {
        bgOcqi.lJbmTkk("irctc_create_account", null);
        bgOcqi.ii763sXT();
        L9.RFQ3AA8 rfq3aa8 = bgOcqi.mIrctcUserIdListener;
        if (rfq3aa8 != null) {
            rfq3aa8.aJzbOa5L();
        }
    }

    public static final Unit egPsQi(BgOcqi bgOcqi, String irctcUserId) {
        Intrinsics.checkNotNullParameter(irctcUserId, "irctcUserId");
        bgOcqi.lJbmTkk("confirm_irctc_details_forgot_password", null);
        bgOcqi.ii763sXT();
        L9.RFQ3AA8 rfq3aa8 = bgOcqi.mIrctcUserIdListener;
        if (rfq3aa8 != null) {
            rfq3aa8.oqgjooY(irctcUserId);
        }
        return Unit.INSTANCE;
    }

    public static final void gPR8wSDL(BgOcqi bgOcqi, PreTRecentlyUsedIrctcIdItemBinding preTRecentlyUsedIrctcIdItemBinding, View view) {
        PreTRecentlyUsedIrctcIdItemBinding preTRecentlyUsedIrctcIdItemBinding2;
        EditText editText;
        Editable text;
        bgOcqi.isExistingIrctcIdRadioButtonChecked = true;
        bgOcqi.ydWkWRd();
        EditText etEnterExistingIrctcId = preTRecentlyUsedIrctcIdItemBinding.etEnterExistingIrctcId;
        Intrinsics.checkNotNullExpressionValue(etEnterExistingIrctcId, "etEnterExistingIrctcId");
        bgOcqi.jMuFaJ(etEnterExistingIrctcId);
        PreTConfirmIrctcDetailsBottomsheetLayoutBinding preTConfirmIrctcDetailsBottomsheetLayoutBinding = bgOcqi.mBinding;
        String string = (preTConfirmIrctcDetailsBottomsheetLayoutBinding == null || (preTRecentlyUsedIrctcIdItemBinding2 = preTConfirmIrctcDetailsBottomsheetLayoutBinding.clEnterExistingIrctcId) == null || (editText = preTRecentlyUsedIrctcIdItemBinding2.etEnterExistingIrctcId) == null || (text = editText.getText()) == null) ? null : text.toString();
        if (string == null) {
            string = "";
        }
        bgOcqi.verQq(bgOcqi.o5jRF(string));
    }

    public static final List hTBFqFPh() {
        return new ArrayList();
    }

    public static final void hYBrF(p497q7.JmXmcSi jmXmcSi, CJRCommonNetworkCall cJRCommonNetworkCall, BgOcqi bgOcqi, View view) {
        jmXmcSi.cancel();
        if (p497q7.Lx1jI.eGN7m5(jmXmcSi.getContext())) {
            cJRCommonNetworkCall.performNetworkRequest();
        } else {
            bgOcqi.qi41xwp(cJRCommonNetworkCall);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void iQdQxA(int statusCode, NetworkCustomError networkError) {
        byte[] bArr;
        ujRx4Hw0();
        lJbmTkk("confirm_irctc_details_proceed_error", this.mIrctcId);
        try {
            Object cJRNewErrorFormat = new CJRNewErrorFormat();
            if (networkError != null) {
                NetworkResponse networkResponse = networkError.networkResponse;
                if (networkResponse != null && (bArr = networkResponse.data) != null) {
                    try {
                        cJRNewErrorFormat = new Gson().fromJson(new String(bArr, Charsets.UTF_8), (Class<Object>) CJRNewErrorFormat.class);
                    } catch (Exception e10) {
                        e10.getMessage();
                    }
                }
                if (statusCode != 401 && statusCode != 410) {
                    if (!TextUtils.isEmpty(networkError.getMessage()) && (statusCode == 449 || statusCode == 499 || statusCode == 502 || statusCode == 503 || statusCode == 504)) {
                        CJRTrainUtils.ydGaB1bU(getContext(), networkError.getMessage(), networkError.getMessage());
                        return;
                    }
                    if (((CJRNewErrorFormat) cJRNewErrorFormat).getStatus() != null && ((CJRNewErrorFormat) cJRNewErrorFormat).getStatus().getMessage() != null && !TextUtils.isEmpty(((CJRNewErrorFormat) cJRNewErrorFormat).getStatus().getMessage().getTitle()) && !TextUtils.isEmpty(((CJRNewErrorFormat) cJRNewErrorFormat).getStatus().getMessage().getMessage())) {
                        if (!TextUtils.isEmpty(networkError.getFullUrl())) {
                            String fullUrl = networkError.getFullUrl();
                            Intrinsics.checkNotNullExpressionValue(fullUrl, "getFullUrl(...)");
                            String appManagerStringValue = com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerStringValue("IRCTCuserStatus", "");
                            Intrinsics.checkNotNullExpressionValue(appManagerStringValue, "getAppManagerStringValue(...)");
                            if (StringsKt.contains$default((CharSequence) fullUrl, (CharSequence) appManagerStringValue, false, 2, (Object) null)) {
                                if (this.isExistingIrctcIdRadioButtonChecked) {
                                    nXpFZpm(((CJRNewErrorFormat) cJRNewErrorFormat).getStatus().getMessage().getMessage());
                                    return;
                                } else {
                                    hmKWj3(((CJRNewErrorFormat) cJRNewErrorFormat).getStatus().getMessage().getMessage());
                                    return;
                                }
                            }
                        }
                        CJRTrainUtils.ydGaB1bU(getContext(), ((CJRNewErrorFormat) cJRNewErrorFormat).getStatus().getMessage().getTitle(), ((CJRNewErrorFormat) cJRNewErrorFormat).getStatus().getMessage().getMessage());
                        return;
                    }
                    if (networkError.getAlertTitle() != null && networkError.getAlertMessage() != null) {
                        if (!TextUtils.isEmpty(networkError.getFullUrl())) {
                            String fullUrl2 = networkError.getFullUrl();
                            Intrinsics.checkNotNullExpressionValue(fullUrl2, "getFullUrl(...)");
                            String appManagerStringValue2 = com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerStringValue("IRCTCuserStatus", "");
                            Intrinsics.checkNotNullExpressionValue(appManagerStringValue2, "getAppManagerStringValue(...)");
                            if (StringsKt.contains$default((CharSequence) fullUrl2, (CharSequence) appManagerStringValue2, false, 2, (Object) null)) {
                                if (this.isExistingIrctcIdRadioButtonChecked) {
                                    nXpFZpm(networkError.getAlertMessage());
                                    return;
                                } else {
                                    hmKWj3(networkError.getAlertMessage());
                                    return;
                                }
                            }
                        }
                        CJRTrainUtils.ydGaB1bU(getContext(), networkError.getAlertTitle(), networkError.getAlertMessage());
                        return;
                    }
                    if (TextUtils.isEmpty(networkError.getMessage()) || com.travel.train.utils.SFMiYa.eszJ2B0a().reportError(getContext(), networkError, p497q7.SFMiYa.TRAIN_ERROR_MAIL)) {
                        CJRTrainUtils.ydGaB1bU(getContext(), getString(F9.W7Cnq5.network_error_heading), getString(F9.W7Cnq5.network_error_message_train));
                        return;
                    }
                    if (StringsKt.equals(networkError.getMessage(), "parsing_error", true)) {
                        CJRTrainUtils.ydGaB1bU(getContext(), getString(F9.W7Cnq5.error_data_display), getString(F9.W7Cnq5.trains_message_error_data_display));
                        return;
                    }
                    CJRTrainUtils.ydGaB1bU(getContext(), getString(F9.W7Cnq5.network_error_heading), getString(F9.W7Cnq5.network_error_message_train) + " " + networkError.getUrl());
                    return;
                }
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("url", networkError.getUrl());
                    com.travel.train.utils.SFMiYa.eszJ2B0a().showSessionTimeoutAlert(activity, null, bundle, networkError, false, true);
                }
            }
        } catch (Exception e11) {
            e11.getMessage();
        }
    }

    private final void initAdapter() {
        RecyclerView recyclerView;
        PreTConfirmIrctcDetailsBottomsheetLayoutBinding preTConfirmIrctcDetailsBottomsheetLayoutBinding = this.mBinding;
        if (preTConfirmIrctcDetailsBottomsheetLayoutBinding == null || (recyclerView = preTConfirmIrctcDetailsBottomsheetLayoutBinding.rvRecentlyUsedIrctcIds) == null) {
            return;
        }
        Context context = recyclerView.getContext();
        recyclerView.setLayoutManager(context != null ? new LinearLayoutManager(context, 1, false) : null);
        int size = wfoNLtWI().size();
        com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
        CJRTrainRecentBooking.RecentBookingBody recentBookingBody = this.mCJRTrainRecentBookingDetails;
        G9.RFQ3AA8 rfq3aa8 = new G9.RFQ3AA8(size > com.travel.train.utils.NUIvmoc.rjljd6i(nUIvmoc, recentBookingBody != null ? recentBookingBody.getExpandThreshold() : null, 0, 1, null) ? zHXKq7() : wfoNLtWI(), new Function1() { // from class: K9.I1KGSb0S
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BgOcqi.egPsQi(this.njNibPNp, (String) obj);
            }
        }, new Function1() { // from class: K9.UjGBKKw
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BgOcqi.eLTtT(this.njNibPNp, (CJRIRCTCuserId) obj);
            }
        });
        this.mCJRRecentlyUsedIrctcIdsAdapter = rfq3aa8;
        recyclerView.setAdapter(rfq3aa8);
    }

    private final void initValues() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("train_recent_bookings") : null;
        this.mCJRTrainRecentBookingDetails = serializable instanceof CJRTrainRecentBooking.RecentBookingBody ? (CJRTrainRecentBooking.RecentBookingBody) serializable : null;
        List listWfoNLtWI = wfoNLtWI();
        CJRTrainRecentBooking.RecentBookingBody recentBookingBody = this.mCJRTrainRecentBookingDetails;
        List listEmptyList = recentBookingBody != null ? recentBookingBody.getmUserIdList() : null;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        listWfoNLtWI.addAll(listEmptyList);
        k5jtefQd();
        l67YuttP();
        bglEEIR();
    }

    private final void initView() {
        PreTConfirmIrctcDetailsBottomsheetLayoutBinding preTConfirmIrctcDetailsBottomsheetLayoutBinding;
        CJRTrainRecentBooking.RecentBookingBody recentBookingBody = this.mCJRTrainRecentBookingDetails;
        if (recentBookingBody == null || (preTConfirmIrctcDetailsBottomsheetLayoutBinding = this.mBinding) == null) {
            return;
        }
        TextView textView = preTConfirmIrctcDetailsBottomsheetLayoutBinding.tvTitle;
        String title = recentBookingBody.getTitle();
        if (title == null) {
            title = "";
        }
        textView.setText(title);
        TextView textView2 = preTConfirmIrctcDetailsBottomsheetLayoutBinding.tvBody;
        String description = recentBookingBody.getDescription();
        if (description == null) {
            description = "";
        }
        textView2.setText(description);
        TextView textView3 = preTConfirmIrctcDetailsBottomsheetLayoutBinding.tvForgotIrctcUserId;
        String forgotIrctcUserId = recentBookingBody.getForgotIrctcUserId();
        if (forgotIrctcUserId == null) {
            forgotIrctcUserId = "";
        }
        textView3.setText(forgotIrctcUserId);
        if (wfoNLtWI().isEmpty()) {
            com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
            nUIvmoc.eLbhX59K(preTConfirmIrctcDetailsBottomsheetLayoutBinding.tvSelectFromRecentlyUsedIrctcIds);
            nUIvmoc.eLbhX59K(preTConfirmIrctcDetailsBottomsheetLayoutBinding.rvRecentlyUsedIrctcIds);
            nUIvmoc.eLbhX59K(preTConfirmIrctcDetailsBottomsheetLayoutBinding.groupViewMoreOrLess);
        } else {
            TextView textView4 = preTConfirmIrctcDetailsBottomsheetLayoutBinding.tvSelectFromRecentlyUsedIrctcIds;
            String useridSelectText = recentBookingBody.getUseridSelectText();
            if (useridSelectText == null) {
                useridSelectText = "";
            }
            textView4.setText(useridSelectText);
            initAdapter();
            hKDYFgjB();
        }
        xUx1Ru();
        TextView textView5 = preTConfirmIrctcDetailsBottomsheetLayoutBinding.tvCreateNewIrctcAccount;
        String createNewAccountText = recentBookingBody.getCreateNewAccountText();
        textView5.setText(createNewAccountText != null ? createNewAccountText : "");
    }

    private final void k5jtefQd() {
        Context context = getContext();
        if (context != null) {
            CJRTrainRecentBooking.RecentBookingBody recentBookingBody = this.mCJRTrainRecentBookingDetails;
            if (recentBookingBody == null) {
                this.mCJRTrainRecentBookingDetails = CJRTrainUtils.sgXstV(context, false);
                return;
            }
            if (TextUtils.isEmpty(recentBookingBody.getTitle())) {
                recentBookingBody.setTitle(getString(F9.W7Cnq5.confirm_irctc_details));
            }
            if (TextUtils.isEmpty(recentBookingBody.getForgotIrctcUserId())) {
                recentBookingBody.setForgotIrctcUserId(getString(F9.W7Cnq5.forgot_user_id));
            }
            if (TextUtils.isEmpty(recentBookingBody.getProceedText())) {
                recentBookingBody.setProceedText(getString(F9.W7Cnq5.proceed));
            }
            if (TextUtils.isEmpty(recentBookingBody.getCreateNewAccountText())) {
                recentBookingBody.setCreateNewAccountText(getString(F9.W7Cnq5.create_a_new_irctc_account));
            }
            if (recentBookingBody.getExistingIrctcId() == null || TextUtils.isEmpty(recentBookingBody.getExistingIrctcId().getTitle()) || TextUtils.isEmpty(recentBookingBody.getExistingIrctcId().getDescription())) {
                CJRExistingIrctcId cJRExistingIrctcId = new CJRExistingIrctcId();
                cJRExistingIrctcId.setTitle(getString(F9.W7Cnq5.enter_another_irctc_id));
                cJRExistingIrctcId.setDescription(getString(F9.W7Cnq5.enter_another_irctc_id_hint));
                recentBookingBody.setExistingIrctcId(cJRExistingIrctcId);
            }
            if (recentBookingBody.getExpandThreshold() == null) {
                recentBookingBody.setExpandThreshold(Integer.valueOf(wfoNLtWI().size()));
            }
        }
    }

    public static final void kNsovV(PreTRecentlyUsedIrctcIdItemBinding preTRecentlyUsedIrctcIdItemBinding, View view, boolean z10) {
        if (z10) {
            preTRecentlyUsedIrctcIdItemBinding.rbIrctcId.setChecked(true);
            preTRecentlyUsedIrctcIdItemBinding.rbIrctcId.callOnClick();
        }
    }

    public static final List l9JoL() {
        return new ArrayList();
    }

    private final void lJbmTkk(String action, String label) {
        Context context = getContext();
        if (context != null) {
            if (label != null) {
                CJRTrainUtils.ceTXybVl("train_traveller_details_and_irctc_page", com.travel.train.utils.W7Cnq5.ivfTYNl(), label, com.travel.train.utils.W7Cnq5.eLbhX59K(), com.travel.train.utils.W7Cnq5.osx7Pl0E(), CJRTrainUtils.sMxPLer(), null, action, "/trains/traveller-details", context, CJRTrainUtils.oyaOvpOs(context));
            } else {
                CJRTrainUtils.ceTXybVl("train_traveller_details_and_irctc_page", com.travel.train.utils.W7Cnq5.ivfTYNl(), com.travel.train.utils.W7Cnq5.eLbhX59K(), com.travel.train.utils.W7Cnq5.osx7Pl0E(), CJRTrainUtils.sMxPLer(), null, null, action, "/trains/traveller-details", context, CJRTrainUtils.oyaOvpOs(context));
            }
        }
    }

    public static final void nixfT0(BgOcqi bgOcqi, View view) {
        bgOcqi.lJbmTkk("confirm_irctc_details_forgot_userid", null);
        bgOcqi.ii763sXT();
        L9.RFQ3AA8 rfq3aa8 = bgOcqi.mIrctcUserIdListener;
        if (rfq3aa8 != null) {
            rfq3aa8.o8XBpFs();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qCGxj() {
        CJRTrainRecentBooking.RecentBookingBody recentBookingBody = this.mCJRTrainRecentBookingDetails;
        if (recentBookingBody != null) {
            recentBookingBody.setNewExistingUserId("");
            recentBookingBody.setNewExistingUserIdErrorMessage("");
        }
    }

    private final void qi41xwp(final CJRCommonNetworkCall networking) {
        final p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(getContext());
        jmXmcSi.setTitle(getString(F9.W7Cnq5.no_connection));
        jmXmcSi.zDWsfFRp(getString(F9.W7Cnq5.no_internet_train));
        jmXmcSi.eLbhX59K(-3, getString(F9.W7Cnq5.network_retry_yes), new View.OnClickListener() { // from class: K9.AfGFIA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BgOcqi.hYBrF(jmXmcSi, networking, this, view);
            }
        });
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing() || !isAdded()) {
                return;
            }
            jmXmcSi.show();
        }
    }

    public static final Unit r3XKhbvb(BgOcqi bgOcqi) {
        bgOcqi.ii763sXT();
        Context context = bgOcqi.getContext();
        if (context != null) {
            CJRTrainUtils.ceTXybVl("train_traveller_details_and_irctc_page", com.travel.train.utils.W7Cnq5.ivfTYNl(), String.valueOf(bgOcqi.wfoNLtWI().size()), bgOcqi.mIrctcId, com.travel.train.utils.W7Cnq5.eLbhX59K(), com.travel.train.utils.W7Cnq5.osx7Pl0E(), CJRTrainUtils.sMxPLer(), "irctc_user_list_proceed_clicked", "/trains/traveller-details", context, CJRTrainUtils.oyaOvpOs(context));
        }
        bgOcqi.yx4qN1St();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ujRx4Hw0() {
        ProgressDialog progressDialog = this.mProgressDialog;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        progressDialog.cancel();
    }

    private final void y2LsG(String newUserId) {
        Context applicationContext;
        Context context = getContext();
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        C6.AAnYcst aAnYcstELbhX59K = com.travel.train.utils.VI3TfJlk.eszJ2B0a.eLbhX59K(applicationContext);
        if (TextUtils.isEmpty(newUserId)) {
            aAnYcstELbhX59K.wtGiK9b(p497q7.SFMiYa.NEW_USER_FLAG, null, false);
        } else {
            aAnYcstELbhX59K.wtGiK9b(p497q7.SFMiYa.NEW_USER_FLAG, newUserId, false);
        }
    }

    public static final void yuVF0a(PreTRecentlyUsedIrctcIdItemBinding preTRecentlyUsedIrctcIdItemBinding, View view) {
        preTRecentlyUsedIrctcIdItemBinding.etEnterExistingIrctcId.setText("");
    }

    public static final BgOcqi zLvhw(Bundle bundle) {
        return INSTANCE.eszJ2B0a(bundle);
    }

    public static final void zqnm7T(BgOcqi bgOcqi, View view) {
        bgOcqi.ii763sXT();
        bgOcqi.bnJzqfq();
    }

    public final String aDAs2Wj(String irctcUserId) {
        return CJRTrainUtils.osx7Pl0E(getContext(), p497q7.Lx1jI.eLbhX59K(getContext(), CJRTrainUtils.ivfTYNl(getContext(), com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerStringValue("IRCTCuserStatus", "") + irctcUserId)));
    }

    public final void bPMWP() {
        PreTRecentlyUsedIrctcIdItemBinding preTRecentlyUsedIrctcIdItemBinding;
        PreTConfirmIrctcDetailsBottomsheetLayoutBinding preTConfirmIrctcDetailsBottomsheetLayoutBinding = this.mBinding;
        if (preTConfirmIrctcDetailsBottomsheetLayoutBinding == null || (preTRecentlyUsedIrctcIdItemBinding = preTConfirmIrctcDetailsBottomsheetLayoutBinding.clEnterExistingIrctcId) == null) {
            return;
        }
        CJRTrainRecentBooking.RecentBookingBody recentBookingBody = this.mCJRTrainRecentBookingDetails;
        if (TextUtils.isEmpty(recentBookingBody != null ? recentBookingBody.getNewExistingUserId() : null)) {
            int iDtqdTx = dtqdTx();
            if (wfoNLtWI().isEmpty() || iDtqdTx == -1) {
                EditText etEnterExistingIrctcId = preTRecentlyUsedIrctcIdItemBinding.etEnterExistingIrctcId;
                Intrinsics.checkNotNullExpressionValue(etEnterExistingIrctcId, "etEnterExistingIrctcId");
                jMuFaJ(etEnterExistingIrctcId);
                preTRecentlyUsedIrctcIdItemBinding.rbIrctcId.setChecked(true);
                preTRecentlyUsedIrctcIdItemBinding.rbIrctcId.callOnClick();
            }
        } else {
            EditText editText = preTRecentlyUsedIrctcIdItemBinding.etEnterExistingIrctcId;
            CJRTrainRecentBooking.RecentBookingBody recentBookingBody2 = this.mCJRTrainRecentBookingDetails;
            String newExistingUserId = recentBookingBody2 != null ? recentBookingBody2.getNewExistingUserId() : null;
            if (newExistingUserId == null) {
                newExistingUserId = "";
            }
            editText.setText(newExistingUserId);
            EditText etEnterExistingIrctcId2 = preTRecentlyUsedIrctcIdItemBinding.etEnterExistingIrctcId;
            Intrinsics.checkNotNullExpressionValue(etEnterExistingIrctcId2, "etEnterExistingIrctcId");
            jMuFaJ(etEnterExistingIrctcId2);
            preTRecentlyUsedIrctcIdItemBinding.rbIrctcId.setChecked(true);
            preTRecentlyUsedIrctcIdItemBinding.rbIrctcId.callOnClick();
        }
        TextView textView = preTRecentlyUsedIrctcIdItemBinding.tvErrorMessage;
        CJRTrainRecentBooking.RecentBookingBody recentBookingBody3 = this.mCJRTrainRecentBookingDetails;
        if (TextUtils.isEmpty(recentBookingBody3 != null ? recentBookingBody3.getNewExistingUserIdErrorMessage() : null)) {
            return;
        }
        CJRTrainRecentBooking.RecentBookingBody recentBookingBody4 = this.mCJRTrainRecentBookingDetails;
        String newExistingUserIdErrorMessage = recentBookingBody4 != null ? recentBookingBody4.getNewExistingUserIdErrorMessage() : null;
        textView.setText(newExistingUserIdErrorMessage != null ? newExistingUserIdErrorMessage : "");
        com.travel.train.utils.NUIvmoc.eszJ2B0a.uYRSwDm(textView);
    }

    public final void bglEEIR() {
        int size = wfoNLtWI().size();
        com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
        CJRTrainRecentBooking.RecentBookingBody recentBookingBody = this.mCJRTrainRecentBookingDetails;
        if (size > com.travel.train.utils.NUIvmoc.rjljd6i(nUIvmoc, recentBookingBody != null ? recentBookingBody.getExpandThreshold() : null, 0, 1, null)) {
            List listZHXKq7 = zHXKq7();
            List listWfoNLtWI = wfoNLtWI();
            CJRTrainRecentBooking.RecentBookingBody recentBookingBody2 = this.mCJRTrainRecentBookingDetails;
            listZHXKq7.addAll(listWfoNLtWI.subList(0, com.travel.train.utils.NUIvmoc.rjljd6i(nUIvmoc, recentBookingBody2 != null ? recentBookingBody2.getExpandThreshold() : null, 0, 1, null)));
        }
    }

    public final void bnJzqfq() {
        String expandText;
        boolean z10 = this.isShowMoreClicked;
        this.isShowMoreClicked = !z10;
        PreTConfirmIrctcDetailsBottomsheetLayoutBinding preTConfirmIrctcDetailsBottomsheetLayoutBinding = this.mBinding;
        if (preTConfirmIrctcDetailsBottomsheetLayoutBinding != null) {
            if (z10) {
                TextView textView = preTConfirmIrctcDetailsBottomsheetLayoutBinding.tvViewMoreOrLess;
                CJRTrainRecentBooking.RecentBookingBody recentBookingBody = this.mCJRTrainRecentBookingDetails;
                expandText = recentBookingBody != null ? recentBookingBody.getExpandText() : null;
                textView.setText(expandText != null ? expandText : "");
                preTConfirmIrctcDetailsBottomsheetLayoutBinding.ivViewMoreOrLess.setRotation(0.0f);
                G9.RFQ3AA8 rfq3aa8 = this.mCJRRecentlyUsedIrctcIdsAdapter;
                if (rfq3aa8 != null) {
                    rfq3aa8.mTWLV(zHXKq7());
                    return;
                }
                return;
            }
            TextView textView2 = preTConfirmIrctcDetailsBottomsheetLayoutBinding.tvViewMoreOrLess;
            CJRTrainRecentBooking.RecentBookingBody recentBookingBody2 = this.mCJRTrainRecentBookingDetails;
            expandText = recentBookingBody2 != null ? recentBookingBody2.getCollapseText() : null;
            textView2.setText(expandText != null ? expandText : "");
            preTConfirmIrctcDetailsBottomsheetLayoutBinding.ivViewMoreOrLess.setRotation(180.0f);
            G9.RFQ3AA8 rfq3aa9 = this.mCJRRecentlyUsedIrctcIdsAdapter;
            if (rfq3aa9 != null) {
                rfq3aa9.mTWLV(wfoNLtWI());
            }
        }
    }

    public final int dtqdTx() {
        Integer numValueOf;
        List listQLLw0g;
        com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
        G9.RFQ3AA8 rfq3aa8 = this.mCJRRecentlyUsedIrctcIdsAdapter;
        if (rfq3aa8 == null || (listQLLw0g = rfq3aa8.qLLw0g()) == null) {
            numValueOf = null;
        } else {
            Iterator it2 = listQLLw0g.iterator();
            int i10 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i10 = -1;
                    break;
                }
                if (((CJRIRCTCuserId) it2.next()).isChecked()) {
                    break;
                }
                i10++;
            }
            numValueOf = Integer.valueOf(i10);
        }
        return com.travel.train.utils.NUIvmoc.rjljd6i(nUIvmoc, numValueOf, 0, 1, null);
    }

    public final void hKDYFgjB() {
        PreTConfirmIrctcDetailsBottomsheetLayoutBinding preTConfirmIrctcDetailsBottomsheetLayoutBinding = this.mBinding;
        if (preTConfirmIrctcDetailsBottomsheetLayoutBinding != null) {
            TextView textView = preTConfirmIrctcDetailsBottomsheetLayoutBinding.tvViewMoreOrLess;
            CJRTrainRecentBooking.RecentBookingBody recentBookingBody = this.mCJRTrainRecentBookingDetails;
            String expandText = recentBookingBody != null ? recentBookingBody.getExpandText() : null;
            if (expandText == null) {
                expandText = "";
            }
            textView.setText(expandText);
            int size = wfoNLtWI().size();
            com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
            CJRTrainRecentBooking.RecentBookingBody recentBookingBody2 = this.mCJRTrainRecentBookingDetails;
            if (size > com.travel.train.utils.NUIvmoc.rjljd6i(nUIvmoc, recentBookingBody2 != null ? recentBookingBody2.getExpandThreshold() : null, 0, 1, null)) {
                nUIvmoc.uYRSwDm(preTConfirmIrctcDetailsBottomsheetLayoutBinding.groupViewMoreOrLess);
            } else {
                nUIvmoc.eLbhX59K(preTConfirmIrctcDetailsBottomsheetLayoutBinding.groupViewMoreOrLess);
            }
        }
    }

    public final void hmKWj3(String message) {
        List listQLLw0g;
        CJRIRCTCuserId cJRIRCTCuserId;
        int iDtqdTx = dtqdTx();
        if (iDtqdTx != -1) {
            G9.RFQ3AA8 rfq3aa8 = this.mCJRRecentlyUsedIrctcIdsAdapter;
            if (rfq3aa8 != null && (listQLLw0g = rfq3aa8.qLLw0g()) != null && (cJRIRCTCuserId = (CJRIRCTCuserId) CollectionsKt.getOrNull(listQLLw0g, iDtqdTx)) != null) {
                if (message != null) {
                    cJRIRCTCuserId.setErrorMessage(message);
                } else {
                    cJRIRCTCuserId.setErrorMessage("");
                }
            }
            G9.RFQ3AA8 rfq3aa9 = this.mCJRRecentlyUsedIrctcIdsAdapter;
            if (rfq3aa9 != null) {
                rfq3aa9.notifyItemChanged(iDtqdTx);
            }
        }
    }

    public final void ii763sXT() {
        PreTRecentlyUsedIrctcIdItemBinding preTRecentlyUsedIrctcIdItemBinding;
        EditText editText;
        PreTConfirmIrctcDetailsBottomsheetLayoutBinding preTConfirmIrctcDetailsBottomsheetLayoutBinding = this.mBinding;
        if (preTConfirmIrctcDetailsBottomsheetLayoutBinding == null || (preTRecentlyUsedIrctcIdItemBinding = preTConfirmIrctcDetailsBottomsheetLayoutBinding.clEnterExistingIrctcId) == null || (editText = preTRecentlyUsedIrctcIdItemBinding.etEnterExistingIrctcId) == null) {
            return;
        }
        editText.clearFocus();
        CJRTrainUtils.bsO5Vo(editText.getContext(), editText);
    }

    public final void jMuFaJ(EditText editText) {
        editText.requestFocus();
        Context context = editText.getContext();
        Object systemService = context != null ? context.getSystemService("input_method") : null;
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(editText, 1);
        }
    }

    public final void l67YuttP() {
        if (wfoNLtWI().isEmpty()) {
            return;
        }
        Iterator it2 = wfoNLtWI().iterator();
        int i10 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i10 = -1;
                break;
            } else if (((CJRIRCTCuserId) it2.next()).isChecked()) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 != -1) {
            if (i10 != 0) {
                CJRIRCTCuserId cJRIRCTCuserId = (CJRIRCTCuserId) wfoNLtWI().get(0);
                wfoNLtWI().set(0, wfoNLtWI().get(i10));
                wfoNLtWI().set(i10, cJRIRCTCuserId);
                return;
            }
            return;
        }
        CJRTrainRecentBooking.RecentBookingBody recentBookingBody = this.mCJRTrainRecentBookingDetails;
        if (TextUtils.isEmpty(recentBookingBody != null ? recentBookingBody.getNewExistingUserId() : null)) {
            Iterator it3 = wfoNLtWI().iterator();
            int i11 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    i11 = -1;
                    break;
                } else if (((CJRIRCTCuserId) it3.next()).isDefault()) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 != -1) {
                if (i11 != 0) {
                    CJRIRCTCuserId cJRIRCTCuserId2 = (CJRIRCTCuserId) wfoNLtWI().get(0);
                    wfoNLtWI().set(0, wfoNLtWI().get(i11));
                    wfoNLtWI().set(i11, cJRIRCTCuserId2);
                }
                ((CJRIRCTCuserId) wfoNLtWI().get(0)).setChecked(true);
            }
        }
    }

    public final void nXpFZpm(String errorMessage) {
        PreTRecentlyUsedIrctcIdItemBinding preTRecentlyUsedIrctcIdItemBinding;
        TextView textView;
        PreTConfirmIrctcDetailsBottomsheetLayoutBinding preTConfirmIrctcDetailsBottomsheetLayoutBinding = this.mBinding;
        if (preTConfirmIrctcDetailsBottomsheetLayoutBinding == null || (preTRecentlyUsedIrctcIdItemBinding = preTConfirmIrctcDetailsBottomsheetLayoutBinding.clEnterExistingIrctcId) == null || (textView = preTRecentlyUsedIrctcIdItemBinding.tvErrorMessage) == null) {
            return;
        }
        if (errorMessage != null) {
            textView.setText(errorMessage);
            com.travel.train.utils.NUIvmoc.eszJ2B0a.uYRSwDm(textView);
        } else {
            textView.setText("");
            com.travel.train.utils.NUIvmoc.eszJ2B0a.eLbhX59K(textView);
        }
    }

    public final boolean o5jRF(String userId) {
        return userId.length() >= 3 && userId.length() <= 35 && new Regex("[a-zA-Z0-9_]*").matches(userId);
    }

    public final void oTNo2(CJRIRCTCuserId selectedRecentlyUsedIrctcId, String irctcUserId) {
        Context context = getContext();
        if (context != null) {
            String string = getString(F9.W7Cnq5.irctc_userid_verifing);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            vpxfL5(string);
            String strADAs2Wj = aDAs2Wj(irctcUserId);
            if (!URLUtil.isValidUrl(strADAs2Wj)) {
                CJRTrainUtils.ydGaB1bU(context, getString(F9.W7Cnq5.error), getString(F9.W7Cnq5.msg_invalid_url_train));
                return;
            }
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(context).setVerticalId(CJRCommonNetworkCall.VerticalId.TRAIN).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName(com.travel.train.utils.W7Cnq5.eszJ2B0a.oZ7qYn()).setType(CJRCommonNetworkCall.MethodType.GET).setUrl(strADAs2Wj).setRequestHeaders(CJRTrainUtils.zPJpxWz(context)).setModel(new CJRIRCTCUserStatus()).setPaytmCommonApiListener(new AAnYcst(selectedRecentlyUsedIrctcId, irctcUserId)).setDefaultParamsNeeded(false).build();
            if (p497q7.Lx1jI.eGN7m5(context)) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
            } else {
                Intrinsics.checkNotNull(cJRCommonNetworkCallBuild);
                qi41xwp(cJRCommonNetworkCallBuild);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ssvz6b3.MY3jR.aXYSYCVY(context);
        if (context instanceof L9.RFQ3AA8) {
            this.mIrctcUserIdListener = (L9.RFQ3AA8) context;
        }
        if (getParentFragment() instanceof L9.RFQ3AA8) {
            androidx.lifecycle.RkdvoZ parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.travel.train.trainlistener.IJRUserIdListener");
            this.mIrctcUserIdListener = (L9.RFQ3AA8) parentFragment;
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, F9.GU39Hcg.TrainBottomSheetStyle);
        initValues();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        PreTConfirmIrctcDetailsBottomsheetLayoutBinding preTConfirmIrctcDetailsBottomsheetLayoutBindingInflate = PreTConfirmIrctcDetailsBottomsheetLayoutBinding.inflate(inflater, container, false);
        this.mBinding = preTConfirmIrctcDetailsBottomsheetLayoutBindingInflate;
        if (preTConfirmIrctcDetailsBottomsheetLayoutBindingInflate != null) {
            return preTConfirmIrctcDetailsBottomsheetLayoutBindingInflate.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.mBinding = null;
        this.mCJRRecentlyUsedIrctcIdsAdapter = null;
        this.mIrctcUserIdListener = null;
        ProgressDialog progressDialog = this.mProgressDialog;
        if (progressDialog != null) {
            Intrinsics.checkNotNull(progressDialog);
            if (progressDialog.isShowing()) {
                ProgressDialog progressDialog2 = this.mProgressDialog;
                if (progressDialog2 != null) {
                    progressDialog2.cancel();
                }
                this.mProgressDialog = null;
            }
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        G9.RFQ3AA8 rfq3aa8;
        List listQLLw0g;
        CJRIRCTCuserId cJRIRCTCuserId;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        int iDtqdTx = dtqdTx();
        if (iDtqdTx != -1 && (rfq3aa8 = this.mCJRRecentlyUsedIrctcIdsAdapter) != null && (listQLLw0g = rfq3aa8.qLLw0g()) != null && (cJRIRCTCuserId = (CJRIRCTCuserId) CollectionsKt.getOrNull(listQLLw0g, iDtqdTx)) != null) {
            cJRIRCTCuserId.setChecked(false);
        }
        L9.RFQ3AA8 rfq3aa9 = this.mIrctcUserIdListener;
        if (rfq3aa9 != null) {
            rfq3aa9.i8UtiT();
        }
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
        b2Rm3GCi();
        bPMWP();
        yCg4C59z();
    }

    public final void rVUZ0kT(CJRIRCTCUserStatus ijrPaytmDataModel, CJRIRCTCuserId selectedRecentlyUsedIrctcId, String irctcUserId) {
        CJRIRCTCUserStatus.IRCTCUserMessage userMessage;
        String result;
        L9.RFQ3AA8 rfq3aa8;
        String varified;
        String str;
        String mobile;
        String varified2;
        String result2;
        com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
        CJRIRCTCUserStatus.IRCTCUserStaus status = ijrPaytmDataModel.getStatus();
        Boolean boolValueOf = null;
        if (!nUIvmoc.zPJpxWz((status == null || (result2 = status.getResult()) == null) ? null : Boolean.valueOf(StringsKt.equals(result2, "success", true)))) {
            CJRIRCTCUserStatus.IRCTCUserStaus status2 = ijrPaytmDataModel.getStatus();
            if (status2 != null && (result = status2.getResult()) != null) {
                boolValueOf = Boolean.valueOf(StringsKt.equals(result, "failure", true));
            }
            if (nUIvmoc.zPJpxWz(boolValueOf)) {
                lJbmTkk("confirm_irctc_details_proceed_error", this.mIrctcId);
                CJRIRCTCUserStatus.IRCTCUserStaus status3 = ijrPaytmDataModel.getStatus();
                if (status3 == null || (userMessage = status3.getUserMessage()) == null) {
                    return;
                }
                CJRTrainUtils.ydGaB1bU(getContext(), userMessage.getTittle(), userMessage.getMessage());
                return;
            }
            return;
        }
        lJbmTkk("confirm_irctc_details_proceed_success", this.mIrctcId);
        CJRIRCTCUserStatus.IRCTCUserBody userBody = ijrPaytmDataModel.getUserBody();
        if (nUIvmoc.zPJpxWz((userBody == null || (varified2 = userBody.getVarified()) == null) ? null : Boolean.valueOf(StringsKt.equals(varified2, "true", true)))) {
            CJRIRCTCUserStatus.IRCTCUserBody userBody2 = ijrPaytmDataModel.getUserBody();
            if (nUIvmoc.zPJpxWz((userBody2 == null || (mobile = userBody2.getMobile()) == null) ? null : Boolean.valueOf(StringsKt.equals(mobile, "true", true)))) {
                CJRIRCTCUserStatus.IRCTCUserBody userBody3 = ijrPaytmDataModel.getUserBody();
                if (nUIvmoc.zPJpxWz((userBody3 == null || (str = userBody3.getmEmail()) == null) ? null : Boolean.valueOf(StringsKt.equals(str, "true", true)))) {
                    CJRTrainUtils.eLbhX59K(getContext(), irctcUserId);
                    String str2 = ijrPaytmDataModel.getUserBody().getmNewUser();
                    if (str2 == null) {
                        str2 = "";
                    }
                    y2LsG(str2);
                    L9.RFQ3AA8 rfq3aa9 = this.mIrctcUserIdListener;
                    if (rfq3aa9 != null) {
                        rfq3aa9.iqeJCB(selectedRecentlyUsedIrctcId, irctcUserId);
                    }
                    dismissAllowingStateLoss();
                    return;
                }
            }
        }
        CJRIRCTCUserStatus.IRCTCUserBody userBody4 = ijrPaytmDataModel.getUserBody();
        if (userBody4 != null && (varified = userBody4.getVarified()) != null) {
            boolValueOf = Boolean.valueOf(StringsKt.equals(varified, SDKConstants.FALSE, true));
        }
        if (!nUIvmoc.zPJpxWz(boolValueOf) || (rfq3aa8 = this.mIrctcUserIdListener) == null) {
            return;
        }
        rfq3aa8.gbFHS2(ijrPaytmDataModel);
    }

    @Override // androidx.fragment.app.VVpVRy
    public void show(FragmentManager fragmentManager, String tag) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        uvR31TdRtsRj.ivfTYNl(this, tag);
        uvR31TdRtsRj.uTIfLNK0();
    }

    public final void verQq(boolean isEnable) {
        Button button;
        Context context;
        PreTConfirmIrctcDetailsBottomsheetLayoutBinding preTConfirmIrctcDetailsBottomsheetLayoutBinding = this.mBinding;
        if (preTConfirmIrctcDetailsBottomsheetLayoutBinding == null || (button = preTConfirmIrctcDetailsBottomsheetLayoutBinding.btnProceed) == null || (context = button.getContext()) == null) {
            return;
        }
        if (isEnable) {
            button.setClickable(true);
            button.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, F9.AAnYcst.color_ffffff));
            button.setBackgroundResource(F9.LNd998w.pre_t_train_button_background_1145e2_border_4271ff_rounded_70dp);
        } else {
            button.setClickable(false);
            button.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, F9.AAnYcst.color_38101010));
            button.setBackgroundResource(F9.LNd998w.pre_t_train_button_background_grey_12101010_rounded_70dp);
        }
    }

    public final void vpxfL5(String message) {
        ProgressDialog progressDialog;
        com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
        ProgressDialog progressDialog2 = this.mProgressDialog;
        if (nUIvmoc.zPJpxWz(progressDialog2 != null ? Boolean.valueOf(progressDialog2.isShowing()) : null)) {
            return;
        }
        ProgressDialog progressDialog3 = new ProgressDialog(getContext());
        progressDialog3.setProgressStyle(0);
        progressDialog3.setMessage(message);
        progressDialog3.setCancelable(false);
        progressDialog3.setCanceledOnTouchOutside(false);
        this.mProgressDialog = progressDialog3;
        FragmentActivity activity = getActivity();
        if (activity == null || !activity.isFinishing() || !isAdded() || (progressDialog = this.mProgressDialog) == null) {
            return;
        }
        progressDialog.show();
    }

    public final List wfoNLtWI() {
        return (List) this.mRecentlyUsedIrctcIdsDetailsExpandedList.getValue();
    }

    public final void xUx1Ru() {
        CJRExistingIrctcId existingIrctcId;
        PreTConfirmIrctcDetailsBottomsheetLayoutBinding preTConfirmIrctcDetailsBottomsheetLayoutBinding;
        PreTRecentlyUsedIrctcIdItemBinding preTRecentlyUsedIrctcIdItemBinding;
        CJRTrainRecentBooking.RecentBookingBody recentBookingBody = this.mCJRTrainRecentBookingDetails;
        if (recentBookingBody == null || (existingIrctcId = recentBookingBody.getExistingIrctcId()) == null || (preTConfirmIrctcDetailsBottomsheetLayoutBinding = this.mBinding) == null || (preTRecentlyUsedIrctcIdItemBinding = preTConfirmIrctcDetailsBottomsheetLayoutBinding.clEnterExistingIrctcId) == null) {
            return;
        }
        TextView textView = preTRecentlyUsedIrctcIdItemBinding.tvIrctcId;
        String title = existingIrctcId.getTitle();
        if (title == null) {
            title = "";
        }
        textView.setText(title);
        com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
        nUIvmoc.eLbhX59K(preTRecentlyUsedIrctcIdItemBinding.tvIrctcIdMonthlyCount);
        EditText editText = preTRecentlyUsedIrctcIdItemBinding.etEnterExistingIrctcId;
        String description = existingIrctcId.getDescription();
        editText.setHint(description != null ? description : "");
        nUIvmoc.uYRSwDm(editText);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void yCg4C59z() {
        PreTRecentlyUsedIrctcIdItemBinding preTRecentlyUsedIrctcIdItemBinding;
        EditText editText;
        Editable text;
        List listQLLw0g;
        CJRIRCTCuserId cJRIRCTCuserId;
        Button button;
        PreTConfirmIrctcDetailsBottomsheetLayoutBinding preTConfirmIrctcDetailsBottomsheetLayoutBinding = this.mBinding;
        String string = null;
        boolValueOf = null;
        boolValueOf = null;
        Boolean boolValueOf = null;
        string = null;
        string = null;
        string = null;
        if (preTConfirmIrctcDetailsBottomsheetLayoutBinding != null && (button = preTConfirmIrctcDetailsBottomsheetLayoutBinding.btnProceed) != null) {
            CJRTrainRecentBooking.RecentBookingBody recentBookingBody = this.mCJRTrainRecentBookingDetails;
            String proceedText = recentBookingBody != null ? recentBookingBody.getProceedText() : null;
            if (proceedText == null) {
                proceedText = "";
            }
            button.setText(proceedText);
        }
        if (this.isExistingIrctcIdRadioButtonChecked) {
            PreTConfirmIrctcDetailsBottomsheetLayoutBinding preTConfirmIrctcDetailsBottomsheetLayoutBinding2 = this.mBinding;
            if (preTConfirmIrctcDetailsBottomsheetLayoutBinding2 != null && (preTRecentlyUsedIrctcIdItemBinding = preTConfirmIrctcDetailsBottomsheetLayoutBinding2.clEnterExistingIrctcId) != null && (editText = preTRecentlyUsedIrctcIdItemBinding.etEnterExistingIrctcId) != null && (text = editText.getText()) != null) {
                string = text.toString();
            }
            verQq(o5jRF(string != null ? string : ""));
            return;
        }
        com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
        G9.RFQ3AA8 rfq3aa8 = this.mCJRRecentlyUsedIrctcIdsAdapter;
        if (rfq3aa8 != null && (listQLLw0g = rfq3aa8.qLLw0g()) != null && (cJRIRCTCuserId = (CJRIRCTCuserId) CollectionsKt.getOrNull(listQLLw0g, 0)) != null) {
            boolValueOf = Boolean.valueOf(cJRIRCTCuserId.getCanProceed());
        }
        verQq(nUIvmoc.zPJpxWz(boolValueOf));
    }

    public final void ydWkWRd() {
        RecyclerView recyclerView;
        RecyclerView.GU39Hcg adapter;
        List listQLLw0g;
        CJRIRCTCuserId cJRIRCTCuserId;
        int iDtqdTx = dtqdTx();
        if (iDtqdTx != -1) {
            G9.RFQ3AA8 rfq3aa8 = this.mCJRRecentlyUsedIrctcIdsAdapter;
            if (rfq3aa8 != null && (listQLLw0g = rfq3aa8.qLLw0g()) != null && (cJRIRCTCuserId = (CJRIRCTCuserId) CollectionsKt.getOrNull(listQLLw0g, iDtqdTx)) != null) {
                cJRIRCTCuserId.setChecked(false);
                cJRIRCTCuserId.setErrorMessage("");
            }
            PreTConfirmIrctcDetailsBottomsheetLayoutBinding preTConfirmIrctcDetailsBottomsheetLayoutBinding = this.mBinding;
            if (preTConfirmIrctcDetailsBottomsheetLayoutBinding == null || (recyclerView = preTConfirmIrctcDetailsBottomsheetLayoutBinding.rvRecentlyUsedIrctcIds) == null || (adapter = recyclerView.getAdapter()) == null) {
                return;
            }
            adapter.notifyItemChanged(iDtqdTx);
        }
    }

    public final void yx4qN1St() {
        PreTRecentlyUsedIrctcIdItemBinding preTRecentlyUsedIrctcIdItemBinding;
        EditText editText;
        Editable text;
        List listQLLw0g;
        if (this.isExistingIrctcIdRadioButtonChecked) {
            lJbmTkk("irctc_user_list_account_added", String.valueOf(wfoNLtWI().size()));
            PreTConfirmIrctcDetailsBottomsheetLayoutBinding preTConfirmIrctcDetailsBottomsheetLayoutBinding = this.mBinding;
            String string = (preTConfirmIrctcDetailsBottomsheetLayoutBinding == null || (preTRecentlyUsedIrctcIdItemBinding = preTConfirmIrctcDetailsBottomsheetLayoutBinding.clEnterExistingIrctcId) == null || (editText = preTRecentlyUsedIrctcIdItemBinding.etEnterExistingIrctcId) == null || (text = editText.getText()) == null) ? null : text.toString();
            oTNo2(null, string != null ? string : "");
            return;
        }
        int iDtqdTx = dtqdTx();
        if (iDtqdTx != -1) {
            G9.RFQ3AA8 rfq3aa8 = this.mCJRRecentlyUsedIrctcIdsAdapter;
            CJRIRCTCuserId cJRIRCTCuserId = (rfq3aa8 == null || (listQLLw0g = rfq3aa8.qLLw0g()) == null) ? null : (CJRIRCTCuserId) CollectionsKt.getOrNull(listQLLw0g, iDtqdTx);
            String str = cJRIRCTCuserId != null ? cJRIRCTCuserId.getmUserId() : null;
            oTNo2(cJRIRCTCuserId, str != null ? str : "");
        }
    }

    public final List zHXKq7() {
        return (List) this.mRecentlyUsedIrctcIdsDetailsCollapsedList.getValue();
    }
}
