package net.one97.paytm.passbook.utility;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.refresh.PBSwipeRefreshLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002./B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0018\u0010%\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001eR\u0018\u0010'\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001eR\u0018\u0010)\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u001eR\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u00060"}, d2 = {"Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lnet/one97/paytm/passbook/refresh/PBSwipeRefreshLayout;", "pullToRefreshView", "", "oyaOvpOs", "(Lnet/one97/paytm/passbook/refresh/PBSwipeRefreshLayout;)V", "setPullToRefreshAnimation", "()V", "", "configJson", "Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$AAnYcst;", "rJCQt16", "(Ljava/lang/String;)Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$AAnYcst;", "rtsRj", "()Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$AAnYcst;", "jAM6dcNA", "njNibPNp", "Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$AAnYcst;", "pbPullToRefreshConfiguration", "Lcom/airbnb/lottie/LottieAnimationView;", "vo5p9AUA", "Lcom/airbnb/lottie/LottieAnimationView;", "dragDownStaticLottieAnimation", "gmzPK", "dragDownDynamicLottieAnimationOne", "zYD7SXW6", "dragDownDynamicAnimationTwo", "xINpNt2d", "refreshingStaticLottieAnimation", "fdmP9GD", "refreshingDynamicLottieAnimation", "vskcqLTQ", "finishAnimation", "", "pz7TsV", "Z", "isRefreshingState", "AAnYcst", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PBPullToRefreshAnimationView extends ConstraintLayout {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public LottieAnimationView refreshingDynamicLottieAnimation;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public LottieAnimationView dragDownDynamicLottieAnimationOne;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public PBPullToRefreshConfiguration pbPullToRefreshConfiguration;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean isRefreshingState;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public LottieAnimationView dragDownStaticLottieAnimation;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public LottieAnimationView finishAnimation;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public LottieAnimationView refreshingStaticLottieAnimation;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public LottieAnimationView dragDownDynamicAnimationTwo;

    /* JADX INFO: renamed from: net.one97.paytm.passbook.utility.PBPullToRefreshAnimationView$AAnYcst, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0016Jt\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u0011J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010*R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010'\u001a\u0004\b+\u0010\u0011\"\u0004\b,\u0010*R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010'\u001a\u0004\b-\u0010\u0011\"\u0004\b.\u0010*R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010'\u001a\u0004\b/\u0010\u0011\"\u0004\b0\u0010*R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u00101\u001a\u0004\b2\u0010\u0016\"\u0004\b3\u00104R\"\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u00101\u001a\u0004\b5\u0010\u0016\"\u0004\b6\u00104R\"\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u00101\u001a\u0004\b7\u0010\u0016\"\u0004\b8\u00104R\"\u0010\u000b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00101\u001a\u0004\b9\u0010\u0016\"\u0004\b:\u00104R\"\u0010\f\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u00101\u001a\u0004\b;\u0010\u0016\"\u0004\b<\u00104R\"\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u00101\u001a\u0004\b=\u0010\u0016\"\u0004\b>\u00104¨\u0006?"}, d2 = {"Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$AAnYcst;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", p497q7.SFMiYa.WIDTH, "height", "dragFactor", "refreshingViewHeight", "Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$MY3jR;", "dragDownStaticAnimation", "dragDownDynamicAnimation1", "dragDownDynamicAnimation2", "refreshingStaticAnimation", "refreshingDynamicAnimation", "doneAnimation", "<init>", "(IIIILnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$MY3jR;)V", "component1", "()I", "component2", "component3", "component4", "component5", "()Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$MY3jR;", "component6", "component7", "component8", "component9", "component10", "copy", "(IIIILnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$MY3jR;Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$MY3jR;)Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$AAnYcst;", "", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "I", "getWidth", "setWidth", "(I)V", "getHeight", "setHeight", "getDragFactor", "setDragFactor", "getRefreshingViewHeight", "setRefreshingViewHeight", "Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$MY3jR;", "getDragDownStaticAnimation", "setDragDownStaticAnimation", "(Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$MY3jR;)V", "getDragDownDynamicAnimation1", "setDragDownDynamicAnimation1", "getDragDownDynamicAnimation2", "setDragDownDynamicAnimation2", "getRefreshingStaticAnimation", "setRefreshingStaticAnimation", "getRefreshingDynamicAnimation", "setRefreshingDynamicAnimation", "getDoneAnimation", "setDoneAnimation", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PBPullToRefreshConfiguration extends IJRPaytmDataModel {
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

        public PBPullToRefreshConfiguration(int i10, int i11, int i12, int i13, Configuration dragDownStaticAnimation, Configuration dragDownDynamicAnimation1, Configuration dragDownDynamicAnimation2, Configuration refreshingStaticAnimation, Configuration refreshingDynamicAnimation, Configuration doneAnimation) {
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

        public static /* synthetic */ PBPullToRefreshConfiguration copy$default(PBPullToRefreshConfiguration pBPullToRefreshConfiguration, int i10, int i11, int i12, int i13, Configuration configuration, Configuration configuration2, Configuration configuration3, Configuration configuration4, Configuration configuration5, Configuration configuration6, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                i10 = pBPullToRefreshConfiguration.width;
            }
            if ((i14 & 2) != 0) {
                i11 = pBPullToRefreshConfiguration.height;
            }
            if ((i14 & 4) != 0) {
                i12 = pBPullToRefreshConfiguration.dragFactor;
            }
            if ((i14 & 8) != 0) {
                i13 = pBPullToRefreshConfiguration.refreshingViewHeight;
            }
            if ((i14 & 16) != 0) {
                configuration = pBPullToRefreshConfiguration.dragDownStaticAnimation;
            }
            if ((i14 & 32) != 0) {
                configuration2 = pBPullToRefreshConfiguration.dragDownDynamicAnimation1;
            }
            if ((i14 & 64) != 0) {
                configuration3 = pBPullToRefreshConfiguration.dragDownDynamicAnimation2;
            }
            if ((i14 & 128) != 0) {
                configuration4 = pBPullToRefreshConfiguration.refreshingStaticAnimation;
            }
            if ((i14 & 256) != 0) {
                configuration5 = pBPullToRefreshConfiguration.refreshingDynamicAnimation;
            }
            if ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                configuration6 = pBPullToRefreshConfiguration.doneAnimation;
            }
            Configuration configuration7 = configuration5;
            Configuration configuration8 = configuration6;
            Configuration configuration9 = configuration3;
            Configuration configuration10 = configuration4;
            Configuration configuration11 = configuration;
            Configuration configuration12 = configuration2;
            return pBPullToRefreshConfiguration.copy(i10, i11, i12, i13, configuration11, configuration12, configuration9, configuration10, configuration7, configuration8);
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

        public final PBPullToRefreshConfiguration copy(int width, int height, int dragFactor, int refreshingViewHeight, Configuration dragDownStaticAnimation, Configuration dragDownDynamicAnimation1, Configuration dragDownDynamicAnimation2, Configuration refreshingStaticAnimation, Configuration refreshingDynamicAnimation, Configuration doneAnimation) {
            Intrinsics.checkNotNullParameter(dragDownStaticAnimation, "dragDownStaticAnimation");
            Intrinsics.checkNotNullParameter(dragDownDynamicAnimation1, "dragDownDynamicAnimation1");
            Intrinsics.checkNotNullParameter(dragDownDynamicAnimation2, "dragDownDynamicAnimation2");
            Intrinsics.checkNotNullParameter(refreshingStaticAnimation, "refreshingStaticAnimation");
            Intrinsics.checkNotNullParameter(refreshingDynamicAnimation, "refreshingDynamicAnimation");
            Intrinsics.checkNotNullParameter(doneAnimation, "doneAnimation");
            return new PBPullToRefreshConfiguration(width, height, dragFactor, refreshingViewHeight, dragDownStaticAnimation, dragDownDynamicAnimation1, dragDownDynamicAnimation2, refreshingStaticAnimation, refreshingDynamicAnimation, doneAnimation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PBPullToRefreshConfiguration)) {
                return false;
            }
            PBPullToRefreshConfiguration pBPullToRefreshConfiguration = (PBPullToRefreshConfiguration) other;
            return this.width == pBPullToRefreshConfiguration.width && this.height == pBPullToRefreshConfiguration.height && this.dragFactor == pBPullToRefreshConfiguration.dragFactor && this.refreshingViewHeight == pBPullToRefreshConfiguration.refreshingViewHeight && Intrinsics.areEqual(this.dragDownStaticAnimation, pBPullToRefreshConfiguration.dragDownStaticAnimation) && Intrinsics.areEqual(this.dragDownDynamicAnimation1, pBPullToRefreshConfiguration.dragDownDynamicAnimation1) && Intrinsics.areEqual(this.dragDownDynamicAnimation2, pBPullToRefreshConfiguration.dragDownDynamicAnimation2) && Intrinsics.areEqual(this.refreshingStaticAnimation, pBPullToRefreshConfiguration.refreshingStaticAnimation) && Intrinsics.areEqual(this.refreshingDynamicAnimation, pBPullToRefreshConfiguration.refreshingDynamicAnimation) && Intrinsics.areEqual(this.doneAnimation, pBPullToRefreshConfiguration.doneAnimation);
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
            return "PBPullToRefreshConfiguration(width=" + this.width + ", height=" + this.height + ", dragFactor=" + this.dragFactor + ", refreshingViewHeight=" + this.refreshingViewHeight + ", dragDownStaticAnimation=" + this.dragDownStaticAnimation + ", dragDownDynamicAnimation1=" + this.dragDownDynamicAnimation1 + ", dragDownDynamicAnimation2=" + this.dragDownDynamicAnimation2 + ", refreshingStaticAnimation=" + this.refreshingStaticAnimation + ", refreshingDynamicAnimation=" + this.refreshingDynamicAnimation + ", doneAnimation=" + this.doneAnimation + ")";
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.utility.PBPullToRefreshAnimationView$MY3jR, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJL\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000fJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010 R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010$R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010$R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010!\u001a\u0004\b'\u0010\u000f\"\u0004\b(\u0010$R\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010!\u001a\u0004\b)\u0010\u000f\"\u0004\b*\u0010$R\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010$¨\u0006-"}, d2 = {"Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "url", "", "initialAlpha", "fullVisibilityDragOffset", "progressFactorBelowOffset", "startDelay", "endDelay", "<init>", "(Ljava/lang/String;IIIII)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;IIIII)Lnet/one97/paytm/passbook/utility/PBPullToRefreshAnimationView$MY3jR;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUrl", "setUrl", "(Ljava/lang/String;)V", "I", "getInitialAlpha", "setInitialAlpha", "(I)V", "getFullVisibilityDragOffset", "setFullVisibilityDragOffset", "getProgressFactorBelowOffset", "setProgressFactorBelowOffset", "getStartDelay", "setStartDelay", "getEndDelay", "setEndDelay", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Ah.N1vNRFSd {
        public final /* synthetic */ float aXYSYCVY;
        public final /* synthetic */ float dUI84;
        public final /* synthetic */ long eLbhX59K;
        public final /* synthetic */ long ivfTYNl;
        public final /* synthetic */ float oZ7qYn;
        public final /* synthetic */ PBSwipeRefreshLayout osx7Pl0E;
        public final /* synthetic */ float rjljd6i;
        public final /* synthetic */ long zDWsfFRp;

        public RFQ3AA8(float f10, long j10, long j11, long j12, PBSwipeRefreshLayout pBSwipeRefreshLayout, float f11, float f12, float f13) {
            this.aXYSYCVY = f10;
            this.eLbhX59K = j10;
            this.zDWsfFRp = j11;
            this.ivfTYNl = j12;
            this.osx7Pl0E = pBSwipeRefreshLayout;
            this.dUI84 = f11;
            this.oZ7qYn = f12;
            this.rjljd6i = f13;
        }

        public static final Unit q1ORKN(PBPullToRefreshAnimationView pBPullToRefreshAnimationView, PBSwipeRefreshLayout pBSwipeRefreshLayout) {
            LottieAnimationView lottieAnimationView = pBPullToRefreshAnimationView.finishAnimation;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            pBPullToRefreshAnimationView.setVisibility(8);
            pBPullToRefreshAnimationView.isRefreshingState = false;
            if (pBSwipeRefreshLayout != null) {
                pBSwipeRefreshLayout.osx7Pl0E();
            }
            return Unit.INSTANCE;
        }

        public static final Unit qLLw0g(final PBPullToRefreshAnimationView pBPullToRefreshAnimationView, long j10, final PBSwipeRefreshLayout pBSwipeRefreshLayout) {
            LottieAnimationView lottieAnimationView = pBPullToRefreshAnimationView.finishAnimation;
            if (lottieAnimationView != null) {
                lottieAnimationView.animate().setDuration(300L).alpha(1.0f);
                lottieAnimationView.playAnimation();
            }
            LottieAnimationView lottieAnimationView2 = pBPullToRefreshAnimationView.refreshingStaticLottieAnimation;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setVisibility(8);
            }
            LottieAnimationView lottieAnimationView3 = pBPullToRefreshAnimationView.refreshingDynamicLottieAnimation;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setVisibility(8);
            }
            UvR31Td.aXYSYCVY(pBPullToRefreshAnimationView, j10, null, new Function0() { // from class: net.one97.paytm.passbook.utility.GMtmhHQ
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PBPullToRefreshAnimationView.RFQ3AA8.q1ORKN(pBPullToRefreshAnimationView, pBSwipeRefreshLayout);
                }
            }, 2, null);
            return Unit.INSTANCE;
        }

        public static final Unit zPJpxWz(PBPullToRefreshAnimationView pBPullToRefreshAnimationView) {
            LottieAnimationView lottieAnimationView;
            LottieAnimationView lottieAnimationView2 = pBPullToRefreshAnimationView.refreshingStaticLottieAnimation;
            if (lottieAnimationView2 != null && lottieAnimationView2.getVisibility() == 0 && (lottieAnimationView = pBPullToRefreshAnimationView.refreshingDynamicLottieAnimation) != null) {
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.playAnimation();
            }
            return Unit.INSTANCE;
        }

        @Override // Ah.N1vNRFSd
        public void aXYSYCVY() {
            PBPullToRefreshAnimationView.this.isRefreshingState = false;
        }

        @Override // Ah.N1vNRFSd
        public void eLbhX59K() {
            PBPullToRefreshAnimationView.this.isRefreshingState = false;
            LottieAnimationView lottieAnimationView = PBPullToRefreshAnimationView.this.dragDownStaticLottieAnimation;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            LottieAnimationView lottieAnimationView2 = PBPullToRefreshAnimationView.this.dragDownDynamicLottieAnimationOne;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setVisibility(8);
            }
            LottieAnimationView lottieAnimationView3 = PBPullToRefreshAnimationView.this.dragDownDynamicAnimationTwo;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setVisibility(8);
            }
            LottieAnimationView lottieAnimationView4 = PBPullToRefreshAnimationView.this.refreshingStaticLottieAnimation;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.setVisibility(8);
            }
            LottieAnimationView lottieAnimationView5 = PBPullToRefreshAnimationView.this.refreshingDynamicLottieAnimation;
            if (lottieAnimationView5 != null) {
                lottieAnimationView5.setVisibility(8);
            }
            LottieAnimationView lottieAnimationView6 = PBPullToRefreshAnimationView.this.finishAnimation;
            if (lottieAnimationView6 != null) {
                lottieAnimationView6.setVisibility(8);
            }
            PBSwipeRefreshLayout pBSwipeRefreshLayout = this.osx7Pl0E;
            if (pBSwipeRefreshLayout != null) {
                pBSwipeRefreshLayout.osx7Pl0E();
            }
        }

        @Override // Ah.N1vNRFSd
        public void eszJ2B0a() {
            final PBPullToRefreshAnimationView pBPullToRefreshAnimationView = PBPullToRefreshAnimationView.this;
            long j10 = this.zDWsfFRp;
            final long j11 = this.ivfTYNl;
            final PBSwipeRefreshLayout pBSwipeRefreshLayout = this.osx7Pl0E;
            UvR31Td.aXYSYCVY(pBPullToRefreshAnimationView, j10, null, new Function0() { // from class: net.one97.paytm.passbook.utility.ItX6BnZf
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PBPullToRefreshAnimationView.RFQ3AA8.qLLw0g(pBPullToRefreshAnimationView, j11, pBSwipeRefreshLayout);
                }
            }, 2, null);
        }

        @Override // Ah.N1vNRFSd
        public void ivfTYNl() {
            LottieAnimationView lottieAnimationView = PBPullToRefreshAnimationView.this.refreshingStaticLottieAnimation;
            if (lottieAnimationView != null) {
                LottieAnimationView lottieAnimationView2 = PBPullToRefreshAnimationView.this.dragDownStaticLottieAnimation;
                lottieAnimationView.setProgress(1.0f - (lottieAnimationView2 != null ? lottieAnimationView2.getProgress() : 0.0f));
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.resumeAnimation();
            }
            final PBPullToRefreshAnimationView pBPullToRefreshAnimationView = PBPullToRefreshAnimationView.this;
            UvR31Td.aXYSYCVY(pBPullToRefreshAnimationView, this.eLbhX59K, null, new Function0() { // from class: net.one97.paytm.passbook.utility.AliKj1I
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PBPullToRefreshAnimationView.RFQ3AA8.zPJpxWz(pBPullToRefreshAnimationView);
                }
            }, 2, null);
            LottieAnimationView lottieAnimationView3 = PBPullToRefreshAnimationView.this.dragDownStaticLottieAnimation;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setVisibility(8);
            }
            LottieAnimationView lottieAnimationView4 = PBPullToRefreshAnimationView.this.dragDownDynamicLottieAnimationOne;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.setVisibility(8);
            }
            LottieAnimationView lottieAnimationView5 = PBPullToRefreshAnimationView.this.dragDownDynamicAnimationTwo;
            if (lottieAnimationView5 != null) {
                lottieAnimationView5.setVisibility(8);
            }
        }

        @Override // Ah.N1vNRFSd
        public void osx7Pl0E(int i10, int i11) {
            LottieAnimationView lottieAnimationView;
            LottieAnimationView lottieAnimationView2;
            LottieAnimationView lottieAnimationView3;
            LottieAnimationView lottieAnimationView4;
            if (i10 <= 0) {
                LottieAnimationView lottieAnimationView5 = PBPullToRefreshAnimationView.this.dragDownStaticLottieAnimation;
                if (lottieAnimationView5 != null) {
                    lottieAnimationView5.setProgress(0.0f);
                    return;
                }
                return;
            }
            if (i10 >= i11) {
                LottieAnimationView lottieAnimationView6 = PBPullToRefreshAnimationView.this.dragDownStaticLottieAnimation;
                if (lottieAnimationView6 != null) {
                    lottieAnimationView6.setProgress(1.0f);
                    return;
                }
                return;
            }
            LottieAnimationView lottieAnimationView7 = PBPullToRefreshAnimationView.this.dragDownStaticLottieAnimation;
            if (lottieAnimationView7 != null) {
                lottieAnimationView7.setProgress(i10 / i11);
            }
            float f10 = i10;
            float f11 = i11;
            if (f10 > this.dUI84 * f11 && ((lottieAnimationView4 = PBPullToRefreshAnimationView.this.dragDownDynamicAnimationTwo) == null || lottieAnimationView4.getVisibility() != 0)) {
                LottieAnimationView lottieAnimationView8 = PBPullToRefreshAnimationView.this.dragDownDynamicAnimationTwo;
                if (lottieAnimationView8 != null) {
                    lottieAnimationView8.setVisibility(0);
                    lottieAnimationView8.resumeAnimation();
                }
            } else if (f10 <= this.dUI84 * f11 && (lottieAnimationView = PBPullToRefreshAnimationView.this.dragDownDynamicAnimationTwo) != null && lottieAnimationView.getVisibility() == 0 && (lottieAnimationView2 = PBPullToRefreshAnimationView.this.dragDownDynamicAnimationTwo) != null) {
                lottieAnimationView2.setVisibility(8);
                lottieAnimationView2.pauseAnimation();
            }
            if (f10 > this.oZ7qYn * f11 && (lottieAnimationView3 = PBPullToRefreshAnimationView.this.dragDownDynamicLottieAnimationOne) != null && !lottieAnimationView3.isAnimating()) {
                LottieAnimationView lottieAnimationView9 = PBPullToRefreshAnimationView.this.dragDownDynamicLottieAnimationOne;
                if (lottieAnimationView9 != null) {
                    lottieAnimationView9.animate().setDuration(100L).alpha(1.0f);
                    lottieAnimationView9.resumeAnimation();
                    return;
                }
                return;
            }
            if (f10 <= this.oZ7qYn * f11) {
                LottieAnimationView lottieAnimationView10 = PBPullToRefreshAnimationView.this.dragDownDynamicLottieAnimationOne;
                if (lottieAnimationView10 == null || !lottieAnimationView10.isAnimating()) {
                    LottieAnimationView lottieAnimationView11 = PBPullToRefreshAnimationView.this.dragDownDynamicLottieAnimationOne;
                    if (lottieAnimationView11 != null) {
                        lottieAnimationView11.setProgress((this.rjljd6i * f10) / (f11 * this.oZ7qYn));
                        return;
                    }
                    return;
                }
                LottieAnimationView lottieAnimationView12 = PBPullToRefreshAnimationView.this.dragDownDynamicLottieAnimationOne;
                if (lottieAnimationView12 != null) {
                    lottieAnimationView12.animate().setDuration(100L).alpha(this.aXYSYCVY);
                    lottieAnimationView12.pauseAnimation();
                }
            }
        }

        @Override // Ah.N1vNRFSd
        public void zDWsfFRp(int i10) {
            PBPullToRefreshAnimationView.this.isRefreshingState = true;
            PBPullToRefreshAnimationView.this.setVisibility(0);
            LottieAnimationView lottieAnimationView = PBPullToRefreshAnimationView.this.dragDownStaticLottieAnimation;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(0);
            }
            LottieAnimationView lottieAnimationView2 = PBPullToRefreshAnimationView.this.dragDownDynamicLottieAnimationOne;
            if (lottieAnimationView2 != null) {
                float f10 = this.aXYSYCVY;
                lottieAnimationView2.setVisibility(0);
                lottieAnimationView2.setAlpha(f10);
            }
            LottieAnimationView lottieAnimationView3 = PBPullToRefreshAnimationView.this.finishAnimation;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setAlpha(0.0f);
                lottieAnimationView3.setVisibility(0);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PBPullToRefreshAnimationView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final PBPullToRefreshConfiguration jAM6dcNA() {
        return rJCQt16("{\n  \"width\": 750,\n  \"height\": 252,\n  \"dragFactor\": 150,\n  \"refreshingViewHeight\": 40,\n  \"dragDownStaticAnimation\": {\n    \"url\": \"https://tpap-logo.paytm.com/app/json/finjs/ptr_blue_bg.json\"\n  },\n  \"dragDownDynamicAnimation1\": {\n    \"url\": \"https://tpap-logo.paytm.com/app/json/finjs/ptr_anim_bg.json\",\n    \"initialAlpha\": 50,\n    \"fullVisibilityDragOffset\": 60,\n    \"progressFactorBelowOffset\": 16\n  },\n  \"dragDownDynamicAnimation2\": {\n    \"url\": \"https://tpap-logo.paytm.com/app/json/finjs/ptr_anim_book.json\",\n    \"fullVisibilityDragOffset\": 60\n  },\n  \"refreshingStaticAnimation\": {\n    \"url\": \"https://tpap-logo.paytm.com/app/json/finjs/ptr_blue_strip.json\"\n  },\n  \"refreshingDynamicAnimation\": {\n    \"startDelay\": 500,\n    \"url\": \"https://tpap-logo.paytm.com/app/json/finjs/ptr_anim_book_small.json\"\n  },\n  \"doneAnimation\": {\n    \"startDelay\": 1000,\n    \"endDelay\": 1000,\n    \"url\": \"https://tpap-logo.paytm.com/app/json/finjs/ptr_refreshed.json\"\n  }\n}");
    }

    public final void oyaOvpOs(PBSwipeRefreshLayout pullToRefreshView) {
        Configuration doneAnimation;
        Configuration doneAnimation2;
        Configuration refreshingDynamicAnimation;
        Configuration dragDownDynamicAnimation2;
        Configuration dragDownDynamicAnimation1;
        Configuration dragDownDynamicAnimation3;
        Configuration dragDownDynamicAnimation4;
        Intrinsics.checkNotNullParameter(pullToRefreshView, "pullToRefreshView");
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            PBPullToRefreshConfiguration pBPullToRefreshConfiguration = this.pbPullToRefreshConfiguration;
            Integer numValueOf = pBPullToRefreshConfiguration != null ? Integer.valueOf(pBPullToRefreshConfiguration.getWidth()) : null;
            PBPullToRefreshConfiguration pBPullToRefreshConfiguration2 = this.pbPullToRefreshConfiguration;
            layoutParams2.ceTXybVl = numValueOf + p497q7.SFMiYa.COLON + (pBPullToRefreshConfiguration2 != null ? Integer.valueOf(pBPullToRefreshConfiguration2.getHeight()) : null);
        }
        PBPullToRefreshConfiguration pBPullToRefreshConfiguration3 = this.pbPullToRefreshConfiguration;
        int width = pBPullToRefreshConfiguration3 != null ? pBPullToRefreshConfiguration3.getWidth() : 750;
        PBPullToRefreshConfiguration pBPullToRefreshConfiguration4 = this.pbPullToRefreshConfiguration;
        int height = pBPullToRefreshConfiguration4 != null ? pBPullToRefreshConfiguration4.getHeight() : 252;
        PBPullToRefreshConfiguration pBPullToRefreshConfiguration5 = this.pbPullToRefreshConfiguration;
        int dragFactor = pBPullToRefreshConfiguration5 != null ? pBPullToRefreshConfiguration5.getDragFactor() : Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN;
        PBPullToRefreshConfiguration pBPullToRefreshConfiguration6 = this.pbPullToRefreshConfiguration;
        pullToRefreshView.dUI84(width, height, dragFactor, pBPullToRefreshConfiguration6 != null ? pBPullToRefreshConfiguration6.getRefreshingViewHeight() : 40);
        PBPullToRefreshConfiguration pBPullToRefreshConfiguration7 = this.pbPullToRefreshConfiguration;
        float initialAlpha = ((pBPullToRefreshConfiguration7 == null || (dragDownDynamicAnimation4 = pBPullToRefreshConfiguration7.getDragDownDynamicAnimation1()) == null) ? 50 : dragDownDynamicAnimation4.getInitialAlpha()) / 100.0f;
        PBPullToRefreshConfiguration pBPullToRefreshConfiguration8 = this.pbPullToRefreshConfiguration;
        int fullVisibilityDragOffset = 60;
        float fullVisibilityDragOffset2 = ((pBPullToRefreshConfiguration8 == null || (dragDownDynamicAnimation3 = pBPullToRefreshConfiguration8.getDragDownDynamicAnimation1()) == null) ? 60 : dragDownDynamicAnimation3.getFullVisibilityDragOffset()) / 100.0f;
        PBPullToRefreshConfiguration pBPullToRefreshConfiguration9 = this.pbPullToRefreshConfiguration;
        float progressFactorBelowOffset = ((pBPullToRefreshConfiguration9 == null || (dragDownDynamicAnimation1 = pBPullToRefreshConfiguration9.getDragDownDynamicAnimation1()) == null) ? 16 : dragDownDynamicAnimation1.getProgressFactorBelowOffset()) / 100.0f;
        PBPullToRefreshConfiguration pBPullToRefreshConfiguration10 = this.pbPullToRefreshConfiguration;
        if (pBPullToRefreshConfiguration10 != null && (dragDownDynamicAnimation2 = pBPullToRefreshConfiguration10.getDragDownDynamicAnimation2()) != null) {
            fullVisibilityDragOffset = dragDownDynamicAnimation2.getFullVisibilityDragOffset();
        }
        float f10 = fullVisibilityDragOffset / 100.0f;
        PBPullToRefreshConfiguration pBPullToRefreshConfiguration11 = this.pbPullToRefreshConfiguration;
        long startDelay = (pBPullToRefreshConfiguration11 == null || (refreshingDynamicAnimation = pBPullToRefreshConfiguration11.getRefreshingDynamicAnimation()) == null) ? 500 : refreshingDynamicAnimation.getStartDelay();
        PBPullToRefreshConfiguration pBPullToRefreshConfiguration12 = this.pbPullToRefreshConfiguration;
        int endDelay = 1000;
        long startDelay2 = (pBPullToRefreshConfiguration12 == null || (doneAnimation2 = pBPullToRefreshConfiguration12.getDoneAnimation()) == null) ? 1000 : doneAnimation2.getStartDelay();
        PBPullToRefreshConfiguration pBPullToRefreshConfiguration13 = this.pbPullToRefreshConfiguration;
        if (pBPullToRefreshConfiguration13 != null && (doneAnimation = pBPullToRefreshConfiguration13.getDoneAnimation()) != null) {
            endDelay = doneAnimation.getEndDelay();
        }
        pullToRefreshView.setListener(new RFQ3AA8(initialAlpha, startDelay, startDelay2, endDelay, pullToRefreshView, f10, fullVisibilityDragOffset2, progressFactorBelowOffset));
    }

    public final PBPullToRefreshConfiguration rJCQt16(String configJson) {
        try {
            return (PBPullToRefreshConfiguration) new Gson().fromJson(configJson, PBPullToRefreshConfiguration.class);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return null;
        }
    }

    public final PBPullToRefreshConfiguration rtsRj() {
        String strK1RnCK1W = GTMLoader.eszJ2B0a.k1RnCK1W();
        if (strK1RnCK1W.length() == 0) {
            return jAM6dcNA();
        }
        PBPullToRefreshConfiguration pBPullToRefreshConfigurationRJCQt16 = rJCQt16(strK1RnCK1W);
        return pBPullToRefreshConfigurationRJCQt16 == null ? jAM6dcNA() : pBPullToRefreshConfigurationRJCQt16;
    }

    public final void setPullToRefreshAnimation() {
        this.dragDownStaticLottieAnimation = (LottieAnimationView) findViewById(net.one97.paytm.passbook.U080F.drag_static_animation);
        this.dragDownDynamicLottieAnimationOne = (LottieAnimationView) findViewById(net.one97.paytm.passbook.U080F.drag_dynamic_animation_1);
        this.dragDownDynamicAnimationTwo = (LottieAnimationView) findViewById(net.one97.paytm.passbook.U080F.drag_dynamic_animation_2);
        this.refreshingStaticLottieAnimation = (LottieAnimationView) findViewById(net.one97.paytm.passbook.U080F.refreshing_static_animation);
        this.refreshingDynamicLottieAnimation = (LottieAnimationView) findViewById(net.one97.paytm.passbook.U080F.refreshing_dynamic_animation);
        this.finishAnimation = (LottieAnimationView) findViewById(net.one97.paytm.passbook.U080F.done_animation);
        PBPullToRefreshConfiguration pBPullToRefreshConfigurationRtsRj = rtsRj();
        if (pBPullToRefreshConfigurationRtsRj != null) {
            if (pBPullToRefreshConfigurationRtsRj.getWidth() == 0) {
                pBPullToRefreshConfigurationRtsRj.setWidth(750);
            }
            if (pBPullToRefreshConfigurationRtsRj.getHeight() == 0) {
                pBPullToRefreshConfigurationRtsRj.setHeight(252);
            }
            if (pBPullToRefreshConfigurationRtsRj.getDragFactor() == 0) {
                pBPullToRefreshConfigurationRtsRj.setDragFactor(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN);
            }
            if (pBPullToRefreshConfigurationRtsRj.getRefreshingViewHeight() == 0) {
                pBPullToRefreshConfigurationRtsRj.setRefreshingViewHeight(40);
            }
        } else {
            pBPullToRefreshConfigurationRtsRj = null;
        }
        this.pbPullToRefreshConfiguration = pBPullToRefreshConfigurationRtsRj;
        if (pBPullToRefreshConfigurationRtsRj != null) {
            LottieAnimationView lottieAnimationView = this.dragDownStaticLottieAnimation;
            if (lottieAnimationView != null) {
                NUIvmoc.m7KrVcu(lottieAnimationView, pBPullToRefreshConfigurationRtsRj.getDragDownStaticAnimation().getUrl());
                lottieAnimationView.loop(false);
            }
            LottieAnimationView lottieAnimationView2 = this.dragDownDynamicLottieAnimationOne;
            if (lottieAnimationView2 != null) {
                NUIvmoc.m7KrVcu(lottieAnimationView2, pBPullToRefreshConfigurationRtsRj.getDragDownDynamicAnimation1().getUrl());
                lottieAnimationView2.loop(true);
            }
            LottieAnimationView lottieAnimationView3 = this.dragDownDynamicAnimationTwo;
            if (lottieAnimationView3 != null) {
                NUIvmoc.m7KrVcu(lottieAnimationView3, pBPullToRefreshConfigurationRtsRj.getDragDownDynamicAnimation2().getUrl());
                lottieAnimationView3.loop(true);
            }
            LottieAnimationView lottieAnimationView4 = this.refreshingStaticLottieAnimation;
            if (lottieAnimationView4 != null) {
                NUIvmoc.m7KrVcu(lottieAnimationView4, pBPullToRefreshConfigurationRtsRj.getRefreshingStaticAnimation().getUrl());
                lottieAnimationView4.loop(false);
            }
            LottieAnimationView lottieAnimationView5 = this.refreshingDynamicLottieAnimation;
            if (lottieAnimationView5 != null) {
                NUIvmoc.m7KrVcu(lottieAnimationView5, pBPullToRefreshConfigurationRtsRj.getRefreshingDynamicAnimation().getUrl());
                lottieAnimationView5.loop(true);
            }
            LottieAnimationView lottieAnimationView6 = this.finishAnimation;
            if (lottieAnimationView6 != null) {
                NUIvmoc.m7KrVcu(lottieAnimationView6, pBPullToRefreshConfigurationRtsRj.getDoneAnimation().getUrl());
                lottieAnimationView6.loop(false);
            }
        }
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
        LayoutInflater.from(context).inflate(net.one97.paytm.passbook.VI3TfJlk.pass_pull_to_refresh_view, this);
    }
}
