package net.one97.paytm.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.YcaGN;
import com.airbnb.lottie.ZTkvew3;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001:\u0002*+B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\n*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\fJ\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0018\u0010%\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001eR\u0018\u0010'\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001eR\u0018\u0010)\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u001e¨\u0006,"}, d2 = {"Lnet/one97/paytm/widget/PBPullToRefreshAnimationView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onFinishInflate", "()V", "Lcom/airbnb/lottie/LottieAnimationView;", "", "url", "yxejkub", "(Lcom/airbnb/lottie/LottieAnimationView;Ljava/lang/String;)V", "configJson", "Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$AAnYcst;", "q1ORKN", "(Ljava/lang/String;)Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$AAnYcst;", "jAM6dcNA", "uYRSwDm", "()Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$AAnYcst;", "uTIfLNK0", "njNibPNp", "Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$AAnYcst;", "pbPullToRefreshConfiguration", "vo5p9AUA", "Lcom/airbnb/lottie/LottieAnimationView;", "dragDownStaticLottieAnimation", "gmzPK", "dragDownDynamicLottieAnimationOne", "zYD7SXW6", "dragDownDynamicAnimationTwo", "xINpNt2d", "refreshingStaticLottieAnimation", "fdmP9GD", "refreshingDynamicLottieAnimation", "vskcqLTQ", "finishAnimation", "AAnYcst", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PBPullToRefreshAnimationView extends ConstraintLayout {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public LottieAnimationView refreshingDynamicLottieAnimation;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public LottieAnimationView dragDownDynamicLottieAnimationOne;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AAnYcst pbPullToRefreshConfiguration;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public LottieAnimationView dragDownStaticLottieAnimation;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public LottieAnimationView finishAnimation;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public LottieAnimationView refreshingStaticLottieAnimation;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public LottieAnimationView dragDownDynamicAnimationTwo;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0016Jt\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u0011J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010*R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010'\u001a\u0004\b+\u0010\u0011\"\u0004\b,\u0010*R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010'\u001a\u0004\b-\u0010\u0011\"\u0004\b.\u0010*R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010'\u001a\u0004\b/\u0010\u0011\"\u0004\b0\u0010*R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u00101\u001a\u0004\b2\u0010\u0016\"\u0004\b3\u00104R\"\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u00101\u001a\u0004\b5\u0010\u0016\"\u0004\b6\u00104R\"\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u00101\u001a\u0004\b7\u0010\u0016\"\u0004\b8\u00104R\"\u0010\u000b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00101\u001a\u0004\b9\u0010\u0016\"\u0004\b:\u00104R\"\u0010\f\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u00101\u001a\u0004\b;\u0010\u0016\"\u0004\b<\u00104R\"\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u00101\u001a\u0004\b=\u0010\u0016\"\u0004\b>\u00104¨\u0006?"}, d2 = {"Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$AAnYcst;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", p497q7.SFMiYa.WIDTH, "height", "dragFactor", "refreshingViewHeight", "Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$MY3jR;", "dragDownStaticAnimation", "dragDownDynamicAnimation1", "dragDownDynamicAnimation2", "refreshingStaticAnimation", "refreshingDynamicAnimation", "doneAnimation", "<init>", "(IIIILnet/one97/paytm/widget/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$MY3jR;)V", "component1", "()I", "component2", "component3", "component4", "component5", "()Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$MY3jR;", "component6", "component7", "component8", "component9", "component10", "copy", "(IIIILnet/one97/paytm/widget/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$MY3jR;)Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$AAnYcst;", "", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "I", "getWidth", "setWidth", "(I)V", "getHeight", "setHeight", "getDragFactor", "setDragFactor", "getRefreshingViewHeight", "setRefreshingViewHeight", "Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$MY3jR;", "getDragDownStaticAnimation", "setDragDownStaticAnimation", "(Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$MY3jR;)V", "getDragDownDynamicAnimation1", "setDragDownDynamicAnimation1", "getDragDownDynamicAnimation2", "setDragDownDynamicAnimation2", "getRefreshingStaticAnimation", "setRefreshingStaticAnimation", "getRefreshingDynamicAnimation", "setRefreshingDynamicAnimation", "getDoneAnimation", "setDoneAnimation", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AAnYcst extends IJRPaytmDataModel {
        public static final int $stable = 8;

        @SerializedName("doneAnimation")
        private Configuration doneAnimation;

        @SerializedName("dragDownDynamicAnimation1")
        private Configuration dragDownDynamicAnimation1;

        @SerializedName("dragDownDynamicAnimation2")
        private Configuration dragDownDynamicAnimation2;

        @SerializedName("dragDownStaticAnimation")
        private Configuration dragDownStaticAnimation;

        @SerializedName("dragFactor")
        private int dragFactor;

        @SerializedName("height")
        private int height;

        @SerializedName("refreshingDynamicAnimation")
        private Configuration refreshingDynamicAnimation;

        @SerializedName("refreshingStaticAnimation")
        private Configuration refreshingStaticAnimation;

        @SerializedName("refreshingViewHeight")
        private int refreshingViewHeight;

        @SerializedName(p497q7.SFMiYa.WIDTH)
        private int width;

        public AAnYcst(int i10, int i11, int i12, int i13, Configuration dragDownStaticAnimation, Configuration dragDownDynamicAnimation1, Configuration dragDownDynamicAnimation2, Configuration refreshingStaticAnimation, Configuration refreshingDynamicAnimation, Configuration doneAnimation) {
            Intrinsics.checkNotNullParameter(dragDownStaticAnimation, "dragDownStaticAnimation");
            Intrinsics.checkNotNullParameter(dragDownDynamicAnimation1, "dragDownDynamicAnimation1");
            Intrinsics.checkNotNullParameter(dragDownDynamicAnimation2, "dragDownDynamicAnimation2");
            Intrinsics.checkNotNullParameter(refreshingStaticAnimation, "refreshingStaticAnimation");
            Intrinsics.checkNotNullParameter(refreshingDynamicAnimation, "refreshingDynamicAnimation");
            Intrinsics.checkNotNullParameter(doneAnimation, "doneAnimation");
            this.width = i10;
            this.height = i11;
            this.dragFactor = i12;
            this.refreshingViewHeight = i13;
            this.dragDownStaticAnimation = dragDownStaticAnimation;
            this.dragDownDynamicAnimation1 = dragDownDynamicAnimation1;
            this.dragDownDynamicAnimation2 = dragDownDynamicAnimation2;
            this.refreshingStaticAnimation = refreshingStaticAnimation;
            this.refreshingDynamicAnimation = refreshingDynamicAnimation;
            this.doneAnimation = doneAnimation;
        }

        public static /* synthetic */ AAnYcst copy$default(AAnYcst aAnYcst, int i10, int i11, int i12, int i13, Configuration configuration, Configuration configuration2, Configuration configuration3, Configuration configuration4, Configuration configuration5, Configuration configuration6, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                i10 = aAnYcst.width;
            }
            if ((i14 & 2) != 0) {
                i11 = aAnYcst.height;
            }
            if ((i14 & 4) != 0) {
                i12 = aAnYcst.dragFactor;
            }
            if ((i14 & 8) != 0) {
                i13 = aAnYcst.refreshingViewHeight;
            }
            if ((i14 & 16) != 0) {
                configuration = aAnYcst.dragDownStaticAnimation;
            }
            if ((i14 & 32) != 0) {
                configuration2 = aAnYcst.dragDownDynamicAnimation1;
            }
            if ((i14 & 64) != 0) {
                configuration3 = aAnYcst.dragDownDynamicAnimation2;
            }
            if ((i14 & 128) != 0) {
                configuration4 = aAnYcst.refreshingStaticAnimation;
            }
            if ((i14 & 256) != 0) {
                configuration5 = aAnYcst.refreshingDynamicAnimation;
            }
            if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                configuration6 = aAnYcst.doneAnimation;
            }
            Configuration configuration7 = configuration5;
            Configuration configuration8 = configuration6;
            Configuration configuration9 = configuration3;
            Configuration configuration10 = configuration4;
            Configuration configuration11 = configuration;
            Configuration configuration12 = configuration2;
            return aAnYcst.copy(i10, i11, i12, i13, configuration11, configuration12, configuration9, configuration10, configuration7, configuration8);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final Configuration getDoneAnimation() {
            return this.doneAnimation;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getDragFactor() {
            return this.dragFactor;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getRefreshingViewHeight() {
            return this.refreshingViewHeight;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Configuration getDragDownStaticAnimation() {
            return this.dragDownStaticAnimation;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Configuration getDragDownDynamicAnimation1() {
            return this.dragDownDynamicAnimation1;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Configuration getDragDownDynamicAnimation2() {
            return this.dragDownDynamicAnimation2;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Configuration getRefreshingStaticAnimation() {
            return this.refreshingStaticAnimation;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Configuration getRefreshingDynamicAnimation() {
            return this.refreshingDynamicAnimation;
        }

        public final AAnYcst copy(int width, int height, int dragFactor, int refreshingViewHeight, Configuration dragDownStaticAnimation, Configuration dragDownDynamicAnimation1, Configuration dragDownDynamicAnimation2, Configuration refreshingStaticAnimation, Configuration refreshingDynamicAnimation, Configuration doneAnimation) {
            Intrinsics.checkNotNullParameter(dragDownStaticAnimation, "dragDownStaticAnimation");
            Intrinsics.checkNotNullParameter(dragDownDynamicAnimation1, "dragDownDynamicAnimation1");
            Intrinsics.checkNotNullParameter(dragDownDynamicAnimation2, "dragDownDynamicAnimation2");
            Intrinsics.checkNotNullParameter(refreshingStaticAnimation, "refreshingStaticAnimation");
            Intrinsics.checkNotNullParameter(refreshingDynamicAnimation, "refreshingDynamicAnimation");
            Intrinsics.checkNotNullParameter(doneAnimation, "doneAnimation");
            return new AAnYcst(width, height, dragFactor, refreshingViewHeight, dragDownStaticAnimation, dragDownDynamicAnimation1, dragDownDynamicAnimation2, refreshingStaticAnimation, refreshingDynamicAnimation, doneAnimation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) other;
            return this.width == aAnYcst.width && this.height == aAnYcst.height && this.dragFactor == aAnYcst.dragFactor && this.refreshingViewHeight == aAnYcst.refreshingViewHeight && Intrinsics.areEqual(this.dragDownStaticAnimation, aAnYcst.dragDownStaticAnimation) && Intrinsics.areEqual(this.dragDownDynamicAnimation1, aAnYcst.dragDownDynamicAnimation1) && Intrinsics.areEqual(this.dragDownDynamicAnimation2, aAnYcst.dragDownDynamicAnimation2) && Intrinsics.areEqual(this.refreshingStaticAnimation, aAnYcst.refreshingStaticAnimation) && Intrinsics.areEqual(this.refreshingDynamicAnimation, aAnYcst.refreshingDynamicAnimation) && Intrinsics.areEqual(this.doneAnimation, aAnYcst.doneAnimation);
        }

        public final Configuration getDoneAnimation() {
            return this.doneAnimation;
        }

        public final Configuration getDragDownDynamicAnimation1() {
            return this.dragDownDynamicAnimation1;
        }

        public final Configuration getDragDownDynamicAnimation2() {
            return this.dragDownDynamicAnimation2;
        }

        public final Configuration getDragDownStaticAnimation() {
            return this.dragDownStaticAnimation;
        }

        public final int getDragFactor() {
            return this.dragFactor;
        }

        public final int getHeight() {
            return this.height;
        }

        public final Configuration getRefreshingDynamicAnimation() {
            return this.refreshingDynamicAnimation;
        }

        public final Configuration getRefreshingStaticAnimation() {
            return this.refreshingStaticAnimation;
        }

        public final int getRefreshingViewHeight() {
            return this.refreshingViewHeight;
        }

        public final int getWidth() {
            return this.width;
        }

        public int hashCode() {
            return (((((((((((((((((Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.dragFactor)) * 31) + Integer.hashCode(this.refreshingViewHeight)) * 31) + this.dragDownStaticAnimation.hashCode()) * 31) + this.dragDownDynamicAnimation1.hashCode()) * 31) + this.dragDownDynamicAnimation2.hashCode()) * 31) + this.refreshingStaticAnimation.hashCode()) * 31) + this.refreshingDynamicAnimation.hashCode()) * 31) + this.doneAnimation.hashCode();
        }

        public final void setDoneAnimation(Configuration configuration) {
            Intrinsics.checkNotNullParameter(configuration, "<set-?>");
            this.doneAnimation = configuration;
        }

        public final void setDragDownDynamicAnimation1(Configuration configuration) {
            Intrinsics.checkNotNullParameter(configuration, "<set-?>");
            this.dragDownDynamicAnimation1 = configuration;
        }

        public final void setDragDownDynamicAnimation2(Configuration configuration) {
            Intrinsics.checkNotNullParameter(configuration, "<set-?>");
            this.dragDownDynamicAnimation2 = configuration;
        }

        public final void setDragDownStaticAnimation(Configuration configuration) {
            Intrinsics.checkNotNullParameter(configuration, "<set-?>");
            this.dragDownStaticAnimation = configuration;
        }

        public final void setDragFactor(int i10) {
            this.dragFactor = i10;
        }

        public final void setHeight(int i10) {
            this.height = i10;
        }

        public final void setRefreshingDynamicAnimation(Configuration configuration) {
            Intrinsics.checkNotNullParameter(configuration, "<set-?>");
            this.refreshingDynamicAnimation = configuration;
        }

        public final void setRefreshingStaticAnimation(Configuration configuration) {
            Intrinsics.checkNotNullParameter(configuration, "<set-?>");
            this.refreshingStaticAnimation = configuration;
        }

        public final void setRefreshingViewHeight(int i10) {
            this.refreshingViewHeight = i10;
        }

        public final void setWidth(int i10) {
            this.width = i10;
        }

        public String toString() {
            return "PBPullToRefreshConfiguration(width=" + this.width + ", height=" + this.height + ", dragFactor=" + this.dragFactor + ", refreshingViewHeight=" + this.refreshingViewHeight + unxpZGuGQEiNMG.qDTtQdlIgQM + this.dragDownStaticAnimation + ", dragDownDynamicAnimation1=" + this.dragDownDynamicAnimation1 + ", dragDownDynamicAnimation2=" + this.dragDownDynamicAnimation2 + ", refreshingStaticAnimation=" + this.refreshingStaticAnimation + ", refreshingDynamicAnimation=" + this.refreshingDynamicAnimation + ", doneAnimation=" + this.doneAnimation + ")";
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.widget.PBPullToRefreshAnimationView$MY3jR, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJL\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000fJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010 R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010$R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010$R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010!\u001a\u0004\b'\u0010\u000f\"\u0004\b(\u0010$R\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010!\u001a\u0004\b)\u0010\u000f\"\u0004\b*\u0010$R\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010$¨\u0006-"}, d2 = {"Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "url", "", "initialAlpha", "fullVisibilityDragOffset", "progressFactorBelowOffset", "startDelay", "endDelay", "<init>", "(Ljava/lang/String;IIIII)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;IIIII)Lnet/one97/paytm/widget/PBPullToRefreshAnimationView$MY3jR;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUrl", "setUrl", "(Ljava/lang/String;)V", "I", "getInitialAlpha", "setInitialAlpha", "(I)V", "getFullVisibilityDragOffset", "setFullVisibilityDragOffset", "getProgressFactorBelowOffset", "setProgressFactorBelowOffset", "getStartDelay", "setStartDelay", "getEndDelay", "setEndDelay", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Configuration extends IJRPaytmDataModel {
        public static final int $stable = 8;

        @SerializedName("endDelay")
        private int endDelay;

        @SerializedName("fullVisibilityDragOffset")
        private int fullVisibilityDragOffset;

        @SerializedName("initialAlpha")
        private int initialAlpha;

        @SerializedName("progressFactorBelowOffset")
        private int progressFactorBelowOffset;

        @SerializedName("startDelay")
        private int startDelay;

        @SerializedName("url")
        private String url;

        public Configuration(String url, int i10, int i11, int i12, int i13, int i14) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.initialAlpha = i10;
            this.fullVisibilityDragOffset = i11;
            this.progressFactorBelowOffset = i12;
            this.startDelay = i13;
            this.endDelay = i14;
        }

        public static /* synthetic */ Configuration copy$default(Configuration configuration, String str, int i10, int i11, int i12, int i13, int i14, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                str = configuration.url;
            }
            if ((i15 & 2) != 0) {
                i10 = configuration.initialAlpha;
            }
            if ((i15 & 4) != 0) {
                i11 = configuration.fullVisibilityDragOffset;
            }
            if ((i15 & 8) != 0) {
                i12 = configuration.progressFactorBelowOffset;
            }
            if ((i15 & 16) != 0) {
                i13 = configuration.startDelay;
            }
            if ((i15 & 32) != 0) {
                i14 = configuration.endDelay;
            }
            int i16 = i13;
            int i17 = i14;
            return configuration.copy(str, i10, i11, i12, i16, i17);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getInitialAlpha() {
            return this.initialAlpha;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getFullVisibilityDragOffset() {
            return this.fullVisibilityDragOffset;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getProgressFactorBelowOffset() {
            return this.progressFactorBelowOffset;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getStartDelay() {
            return this.startDelay;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getEndDelay() {
            return this.endDelay;
        }

        public final Configuration copy(String url, int initialAlpha, int fullVisibilityDragOffset, int progressFactorBelowOffset, int startDelay, int endDelay) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new Configuration(url, initialAlpha, fullVisibilityDragOffset, progressFactorBelowOffset, startDelay, endDelay);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics.areEqual(this.url, configuration.url) && this.initialAlpha == configuration.initialAlpha && this.fullVisibilityDragOffset == configuration.fullVisibilityDragOffset && this.progressFactorBelowOffset == configuration.progressFactorBelowOffset && this.startDelay == configuration.startDelay && this.endDelay == configuration.endDelay;
        }

        public final int getEndDelay() {
            return this.endDelay;
        }

        public final int getFullVisibilityDragOffset() {
            return this.fullVisibilityDragOffset;
        }

        public final int getInitialAlpha() {
            return this.initialAlpha;
        }

        public final int getProgressFactorBelowOffset() {
            return this.progressFactorBelowOffset;
        }

        public final int getStartDelay() {
            return this.startDelay;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return (((((((((this.url.hashCode() * 31) + Integer.hashCode(this.initialAlpha)) * 31) + Integer.hashCode(this.fullVisibilityDragOffset)) * 31) + Integer.hashCode(this.progressFactorBelowOffset)) * 31) + Integer.hashCode(this.startDelay)) * 31) + Integer.hashCode(this.endDelay);
        }

        public final void setEndDelay(int i10) {
            this.endDelay = i10;
        }

        public final void setFullVisibilityDragOffset(int i10) {
            this.fullVisibilityDragOffset = i10;
        }

        public final void setInitialAlpha(int i10) {
            this.initialAlpha = i10;
        }

        public final void setProgressFactorBelowOffset(int i10) {
            this.progressFactorBelowOffset = i10;
        }

        public final void setStartDelay(int i10) {
            this.startDelay = i10;
        }

        public final void setUrl(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.url = str;
        }

        public String toString() {
            return "Configuration(url=" + this.url + ", initialAlpha=" + this.initialAlpha + ", fullVisibilityDragOffset=" + this.fullVisibilityDragOffset + ", progressFactorBelowOffset=" + this.progressFactorBelowOffset + ", startDelay=" + this.startDelay + ", endDelay=" + this.endDelay + ")";
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PBPullToRefreshAnimationView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void mTWLV(ZTkvew3 zTkvew3, LottieAnimationView lottieAnimationView, com.airbnb.lottie.HicDZW hicDZW) {
        if (hicDZW != null) {
            try {
                lottieAnimationView.setComposition(hicDZW);
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
        }
        zTkvew3.eLbhX59K(new YcaGN() { // from class: net.one97.paytm.widget.H8UuVVi
            @Override // com.airbnb.lottie.YcaGN
            public final void onResult(Object obj) {
                PBPullToRefreshAnimationView.rJCQt16((Throwable) obj);
            }
        });
    }

    public static final void rJCQt16(Throwable th2) {
        Ac.HicDZW.zDWsfFRp(th2);
    }

    public final void jAM6dcNA() {
        this.dragDownStaticLottieAnimation = (LottieAnimationView) findViewById(p229he.W7Cnq5.drag_static_animation);
        this.dragDownDynamicLottieAnimationOne = (LottieAnimationView) findViewById(p229he.W7Cnq5.drag_dynamic_animation_1);
        this.dragDownDynamicAnimationTwo = (LottieAnimationView) findViewById(p229he.W7Cnq5.drag_dynamic_animation_2);
        this.refreshingStaticLottieAnimation = (LottieAnimationView) findViewById(p229he.W7Cnq5.refreshing_static_animation);
        this.refreshingDynamicLottieAnimation = (LottieAnimationView) findViewById(p229he.W7Cnq5.refreshing_dynamic_animation);
        this.finishAnimation = (LottieAnimationView) findViewById(p229he.W7Cnq5.done_animation);
        AAnYcst aAnYcstUYRSwDm = uYRSwDm();
        if (aAnYcstUYRSwDm != null) {
            if (aAnYcstUYRSwDm.getWidth() == 0) {
                aAnYcstUYRSwDm.setWidth(750);
            }
            if (aAnYcstUYRSwDm.getHeight() == 0) {
                aAnYcstUYRSwDm.setHeight(252);
            }
            if (aAnYcstUYRSwDm.getDragFactor() == 0) {
                aAnYcstUYRSwDm.setDragFactor(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN);
            }
            if (aAnYcstUYRSwDm.getRefreshingViewHeight() == 0) {
                aAnYcstUYRSwDm.setRefreshingViewHeight(40);
            }
        } else {
            aAnYcstUYRSwDm = null;
        }
        this.pbPullToRefreshConfiguration = aAnYcstUYRSwDm;
        if (aAnYcstUYRSwDm != null) {
            LottieAnimationView lottieAnimationView = this.dragDownStaticLottieAnimation;
            if (lottieAnimationView != null) {
                yxejkub(lottieAnimationView, aAnYcstUYRSwDm.getDragDownStaticAnimation().getUrl());
                lottieAnimationView.loop(false);
            }
            LottieAnimationView lottieAnimationView2 = this.dragDownDynamicLottieAnimationOne;
            if (lottieAnimationView2 != null) {
                yxejkub(lottieAnimationView2, aAnYcstUYRSwDm.getDragDownDynamicAnimation1().getUrl());
                lottieAnimationView2.loop(true);
            }
            LottieAnimationView lottieAnimationView3 = this.dragDownDynamicAnimationTwo;
            if (lottieAnimationView3 != null) {
                yxejkub(lottieAnimationView3, aAnYcstUYRSwDm.getDragDownDynamicAnimation2().getUrl());
                lottieAnimationView3.loop(true);
            }
            LottieAnimationView lottieAnimationView4 = this.refreshingStaticLottieAnimation;
            if (lottieAnimationView4 != null) {
                yxejkub(lottieAnimationView4, aAnYcstUYRSwDm.getRefreshingStaticAnimation().getUrl());
                lottieAnimationView4.loop(false);
            }
            LottieAnimationView lottieAnimationView5 = this.refreshingDynamicLottieAnimation;
            if (lottieAnimationView5 != null) {
                yxejkub(lottieAnimationView5, aAnYcstUYRSwDm.getRefreshingDynamicAnimation().getUrl());
                lottieAnimationView5.loop(true);
            }
            LottieAnimationView lottieAnimationView6 = this.finishAnimation;
            if (lottieAnimationView6 != null) {
                yxejkub(lottieAnimationView6, aAnYcstUYRSwDm.getDoneAnimation().getUrl());
                lottieAnimationView6.loop(false);
            }
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        jAM6dcNA();
    }

    public final AAnYcst q1ORKN(String configJson) {
        try {
            return (AAnYcst) new Gson().fromJson(configJson, AAnYcst.class);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return uTIfLNK0();
        }
    }

    public final AAnYcst uTIfLNK0() {
        return q1ORKN("{\n  \"width\": 750,\n  \"height\": 252,\n  \"dragFactor\": 150,\n  \"refreshingViewHeight\": 40,\n  \"dragDownStaticAnimation\": {\n    \"url\": \"https://staticgw.paytm.in/1.4/p4b/1_Bg.json\"\n  },\n  \"dragDownDynamicAnimation1\": {\n    \"url\": \"https://staticgw.paytm.in/1.4/p4b/2_Bg_Book.json\",\n    \"initialAlpha\": 50,\n    \"fullVisibilityDragOffset\": 60,\n    \"progressFactorBelowOffset\": 16\n  },\n  \"dragDownDynamicAnimation2\": {\n    \"url\": \"https://staticgw.paytm.in/1.4/p4b/3_Inside_elements.json\",\n    \"fullVisibilityDragOffset\": 60\n  },\n  \"refreshingStaticAnimation\": {\n    \"url\": \"https://staticgw.paytm.in/1.4/p4b/4_Stripe.json\"\n  },\n  \"refreshingDynamicAnimation\": {\n    \"startDelay\": 500,\n    \"url\": \"https://staticgw.paytm.in/1.4/p4b/5_Small_book.json\"\n  },\n  \"doneAnimation\": {\n    \"startDelay\": 1000,\n    \"endDelay\": 1000,\n    \"url\": \"https://staticgw.paytm.in/1.4/p4b/6_Done.json\"\n  }\n}");
    }

    public final AAnYcst uYRSwDm() {
        String strOZ7qYn = p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(getContext(), "pbPtrConfigurationAtP4B");
        return (strOZ7qYn == null || strOZ7qYn.length() == 0) ? uTIfLNK0() : q1ORKN(strOZ7qYn);
    }

    public final void yxejkub(final LottieAnimationView lottieAnimationView, String url) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        final ZTkvew3 zTkvew3Fk0tr = com.airbnb.lottie.AXWzg4r.fk0tr(lottieAnimationView.getContext(), url);
        zTkvew3Fk0tr.zDWsfFRp(new YcaGN() { // from class: net.one97.paytm.widget.XR9Xco
            @Override // com.airbnb.lottie.YcaGN
            public final void onResult(Object obj) {
                PBPullToRefreshAnimationView.mTWLV(zTkvew3Fk0tr, lottieAnimationView, (com.airbnb.lottie.HicDZW) obj);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PBPullToRefreshAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PBPullToRefreshAnimationView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PBPullToRefreshAnimationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(p229he.GU39Hcg.home_pull_to_refresh_view, this);
    }
}
