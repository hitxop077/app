package net.one97.paytm.v2.features.cashbacklanding.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.text.Html;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.entity.vipcashback.CampaignData;
import net.one97.paytm.common.entity.vipcashback.RedemptionMetaData;
import net.one97.paytm.common.entity.vipcashback.ScratchCard;
import net.one97.paytm.common.entity.vipcashback.ScratchCardImagesList;
import net.one97.paytm.common.entity.vipcashback.UnscratchedProperties;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.vipcashback.activity.AJRVIPCashBackActivity;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.R;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class VI3TfJlk extends net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst implements net.one97.paytm.referral.utility.AAnYcst, p682wc.MY3jR {
    public ArrayList bBHqyf;
    public ArrayMap ca3iT;
    public final long dNE3s;
    public String fdmP9GD;
    public final net.one97.paytm.v2.features.cashbacklanding.ui.MY3jR gmzPK;
    public HashMap i2VlO;
    public final long pz7TsV;
    public final /* synthetic */ net.one97.paytm.referral.utility.MY3jR vo5p9AUA;
    public int vskcqLTQ;
    public boolean xINpNt2d;
    public final ArrayList zYD7SXW6;
    public ScratchCardImagesList zigsCJW;
    public static final RFQ3AA8 xnFvJEz = new RFQ3AA8(null);
    public static final int cOkM2 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends androidx.recyclerview.widget.JQAVH.AAnYcst {
        public final List aXYSYCVY;
        public final List eszJ2B0a;

        public AAnYcst(List oldList, List newList) {
            Intrinsics.checkNotNullParameter(oldList, "oldList");
            Intrinsics.checkNotNullParameter(newList, "newList");
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(oldList);
            this.eszJ2B0a = arrayList;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(newList);
            this.aXYSYCVY = arrayList2;
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public boolean areContentsTheSame(int i10, int i11) {
            String strRjljd6i;
            String strRtsRj;
            net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8 = (net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) CollectionsKt.getOrNull(this.eszJ2B0a, i10);
            net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa9 = (net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) CollectionsKt.getOrNull(this.aXYSYCVY, i11);
            if ((rfq3aa8 != null ? rfq3aa8.rtsRj() : null) != null) {
                if ((rfq3aa9 != null ? rfq3aa9.rtsRj() : null) != null) {
                    if (rfq3aa8 == null || (strRtsRj = rfq3aa8.rtsRj()) == null) {
                        return false;
                    }
                    return strRtsRj.equals(rfq3aa9 != null ? rfq3aa9.rtsRj() : null);
                }
            }
            if (rfq3aa8 == null || (strRjljd6i = rfq3aa8.rjljd6i()) == null) {
                return false;
            }
            return strRjljd6i.equals(rfq3aa9 != null ? rfq3aa9.rjljd6i() : null);
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public boolean areItemsTheSame(int i10, int i11) {
            String strRtsRj;
            net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8 = (net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) CollectionsKt.getOrNull(this.eszJ2B0a, i10);
            net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa9 = (net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) CollectionsKt.getOrNull(this.aXYSYCVY, i11);
            if ((rfq3aa8 != null ? rfq3aa8.rtsRj() : null) != null) {
                if ((rfq3aa9 != null ? rfq3aa9.rtsRj() : null) != null) {
                    if (rfq3aa8 == null || (strRtsRj = rfq3aa8.rtsRj()) == null) {
                        return false;
                    }
                    return strRtsRj.equals(rfq3aa9 != null ? rfq3aa9.rtsRj() : null);
                }
            }
            if (rfq3aa8 != null) {
                return rfq3aa8.equals(rfq3aa9);
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public int getNewListSize() {
            return this.aXYSYCVY.size();
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public int getOldListSize() {
            return this.eszJ2B0a.size();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $eventAction;
        final /* synthetic */ String $eventCategory;
        final /* synthetic */ ArrayList<String> $eventLabels;
        final /* synthetic */ String $screenName;
        final /* synthetic */ String $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(Context context, String str, String str2, ArrayList<String> arrayList, String str3, String str4, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$eventCategory = str;
            this.$eventAction = str2;
            this.$eventLabels = arrayList;
            this.$screenName = str3;
            this.$verticalId = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new HicDZW(this.$context, this.$eventCategory, this.$eventAction, this.$eventLabels, this.$screenName, this.$verticalId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(this.$context, this.$eventCategory, this.$eventAction, this.$eventLabels, null, this.$screenName, this.$verticalId);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ VI3TfJlk njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(VI3TfJlk vI3TfJlk, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.njNibPNp = vI3TfJlk;
        }

        public static final void sMxPLer(net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8, LNd998w lNd998w, View view, int i10, VI3TfJlk vI3TfJlk, View view2) {
            ArrayList arrayList = new ArrayList();
            int iZDWsfFRp = rfq3aa8.zDWsfFRp();
            Zp.RFQ3AA8.MY3jR.C0264MY3jR c0264MY3jR = Zp.RFQ3AA8.MY3jR.eszJ2B0a;
            if (iZDWsfFRp != c0264MY3jR.ivfTYNl()) {
                if (iZDWsfFRp == c0264MY3jR.eszJ2B0a()) {
                    arrayList.add("active_offer");
                    String strAXYSYCVY = rfq3aa8.aXYSYCVY();
                    if (strAXYSYCVY != null) {
                        arrayList.add(strAXYSYCVY);
                    }
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    lNd998w.eImdmIyv(context, "active_offer_card_clicked", arrayList);
                } else if (iZDWsfFRp == c0264MY3jR.dUI84()) {
                    arrayList.add("new_offer");
                    String strAXYSYCVY2 = rfq3aa8.aXYSYCVY();
                    if (strAXYSYCVY2 != null) {
                        arrayList.add(strAXYSYCVY2);
                    }
                    Context context2 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    lNd998w.eImdmIyv(context2, "active_offer_card_clicked", arrayList);
                } else if (iZDWsfFRp != c0264MY3jR.zPJpxWz() && iZDWsfFRp == c0264MY3jR.osx7Pl0E()) {
                    arrayList.add(String.valueOf(i10));
                    String strRtsRj = rfq3aa8.rtsRj();
                    if (strRtsRj != null) {
                        arrayList.add(strRtsRj);
                    }
                    Context context3 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    lNd998w.eImdmIyv(context3, "spin_banner_tapped", arrayList);
                }
            }
            if (Integer.valueOf(rfq3aa8.zDWsfFRp()).equals(Integer.valueOf(c0264MY3jR.qLLw0g()))) {
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                Context context4 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                companion.aB0u11(context4);
                return;
            }
            CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
            View itemView = lNd998w.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            companion2.jdF33N(itemView);
            Function2 function2QLLw0g = vI3TfJlk.qLLw0g();
            if (function2QLLw0g != null) {
                function2QLLw0g.invoke(Integer.valueOf(lNd998w.getBindingAdapterPosition()), vI3TfJlk.fdmP9GD);
            }
        }

        /* JADX WARN: Code duplicated, block: B:101:0x023f  */
        /* JADX WARN: Code duplicated, block: B:128:0x0293  */
        /* JADX WARN: Code duplicated, block: B:158:0x0306 A[PHI: r1
  0x0306: PHI (r1v11 java.lang.String) = (r1v7 java.lang.String), (r1v14 java.lang.String) binds: [B:163:0x0314, B:156:0x0303] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:159:0x0308  */
        /* JADX WARN: Code duplicated, block: B:161:0x030e  */
        /* JADX WARN: Code duplicated, block: B:162:0x0313  */
        /* JADX WARN: Code duplicated, block: B:193:0x0406  */
        /* JADX WARN: Code duplicated, block: B:32:0x00db  */
        /* JADX WARN: Code duplicated, block: B:87:0x01ce  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v0 */
        /* JADX WARN: Type inference failed for: r10v1, types: [B7.RFQ3AA8, java.lang.Object, java.util.Map] */
        /* JADX WARN: Type inference failed for: r10v11 */
        /* JADX WARN: Type inference failed for: r10v12 */
        /* JADX WARN: Type inference failed for: r10v13 */
        /* JADX WARN: Type inference failed for: r10v14 */
        /* JADX WARN: Type inference failed for: r10v15 */
        /* JADX WARN: Type inference failed for: r10v16 */
        /* JADX WARN: Type inference failed for: r10v5 */
        /* JADX WARN: Type inference failed for: r10v6 */
        /* JADX WARN: Type inference failed for: r10v7 */
        /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r13v10 */
        /* JADX WARN: Type inference failed for: r13v11 */
        /* JADX WARN: Type inference failed for: r13v12 */
        /* JADX WARN: Type inference failed for: r13v13 */
        /* JADX WARN: Type inference failed for: r13v14 */
        /* JADX WARN: Type inference failed for: r13v15 */
        /* JADX WARN: Type inference failed for: r13v2 */
        /* JADX WARN: Type inference failed for: r13v3, types: [T] */
        /* JADX WARN: Type inference failed for: r13v4 */
        /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r13v6 */
        /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r13v8 */
        /* JADX WARN: Type inference failed for: r13v9 */
        /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v19, types: [T] */
        /* JADX WARN: Type inference failed for: r1v31 */
        /* JADX WARN: Type inference failed for: r1v32 */
        /* JADX WARN: Type inference failed for: r1v51, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v52, types: [T] */
        /* JADX WARN: Type inference failed for: r1v57 */
        /* JADX WARN: Type inference failed for: r1v58 */
        /* JADX WARN: Type inference failed for: r1v59, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v67 */
        /* JADX WARN: Type inference failed for: r1v68 */
        /* JADX WARN: Type inference failed for: r6v14 */
        /* JADX WARN: Type inference failed for: r6v15, types: [T] */
        /* JADX WARN: Type inference failed for: r6v27, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r6v53 */
        /* JADX WARN: Type inference failed for: r7v2, types: [T] */
        /* JADX WARN: Type inference failed for: r7v48 */
        /* JADX WARN: Type inference failed for: r7v49, types: [T] */
        /* JADX WARN: Type inference failed for: r7v62, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r7v65 */
        /* JADX WARN: Type inference failed for: r7v66 */
        /* JADX WARN: Type inference failed for: r7v9 */
        /* JADX WARN: Type inference failed for: r8v8, types: [T, java.lang.String] */
        public final void bsO5Vo(final net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 offer, final int i10) {
            int i11;
            ?? r10;
            ScratchCardImagesList scratchCardImagesList;
            String unsupportedCard;
            UnscratchedProperties unscratchedProperties;
            ?? r11;
            ?? r12;
            Long unlocksAt;
            UnscratchedProperties unscratchedProperties2;
            UnscratchedProperties unscratchedProperties3;
            String bgLockedSkinImgUrl;
            boolean z10;
            ?? r13;
            UnscratchedProperties unscratchedProperties4;
            String bgSkinImgUrl;
            String expireAt;
            UnscratchedProperties unscratchedProperties5;
            String redemptionType;
            ?? r14;
            String amount;
            RedemptionMetaData redemptionMetaData;
            Intrinsics.checkNotNullParameter(offer, "offer");
            ImageView imageView = (ImageView) this.itemView.findViewById(Mp.W7Cnq5.scratchCardImage);
            AppCompatImageView appCompatImageView = (AppCompatImageView) this.itemView.findViewById(Mp.W7Cnq5.lucky_draw_image);
            final View view = this.itemView;
            final VI3TfJlk vI3TfJlk = this.njNibPNp;
            appCompatImageView.setVisibility(8);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? r15 = "";
            objectRef.element = "";
            int iZDWsfFRp = offer.zDWsfFRp();
            Zp.RFQ3AA8.MY3jR.C0264MY3jR c0264MY3jR = Zp.RFQ3AA8.MY3jR.eszJ2B0a;
            if (iZDWsfFRp == c0264MY3jR.zPJpxWz()) {
                imageView.setContentDescription(view.getContext().getString(Mp.HicDZW.accessibility_scratch_cards));
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                objectRef.element = companion.akPTh9t(offer.rjljd6i(), vI3TfJlk.zigsCJW);
                ScratchCard scratchCardOyaOvpOs = offer.oyaOvpOs();
                if (scratchCardOyaOvpOs != null && (redemptionType = scratchCardOyaOvpOs.getRedemptionType()) != null) {
                    if (companion.rCZ0V(redemptionType)) {
                        if (!"COINS".equals(redemptionType) && !Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a.osx7Pl0E().equals(redemptionType)) {
                            ScratchCard scratchCardOyaOvpOs2 = offer.oyaOvpOs();
                            if (scratchCardOyaOvpOs2 == null || (redemptionMetaData = scratchCardOyaOvpOs2.getRedemptionMetaData()) == null || (amount = redemptionMetaData.getAmount()) == null) {
                                amount = "";
                            }
                            if (vI3TfJlk.wtGiK9b(amount) >= Tp.N1vNRFSd.eszJ2B0a.ydGaB1bU()) {
                                objectRef.element = vI3TfJlk.zigsCJW.getGoldCard();
                            }
                        }
                    } else if ("COLLECTIBLE".equals(redemptionType) && vI3TfJlk.i2VlO.containsKey(offer.oZ7qYn())) {
                        net.one97.paytm.v2.features.cashbacklanding.model.LNd998w lNd998w = (net.one97.paytm.v2.features.cashbacklanding.model.LNd998w) vI3TfJlk.i2VlO.get(offer.oZ7qYn());
                        if (lNd998w != null) {
                            String bgImage = lNd998w.getBgImage();
                            r14 = bgImage;
                            if (bgImage == null) {
                                r14 = "";
                            }
                        } else {
                            r14 = "";
                        }
                        objectRef.element = r14;
                    }
                }
                View view2 = this.itemView;
                int i12 = Mp.W7Cnq5.unlockText;
                ((TextView) view2.findViewById(i12)).setText("");
                ((TextView) this.itemView.findViewById(i12)).setVisibility(8);
                ScratchCard scratchCardOyaOvpOs3 = offer.oyaOvpOs();
                if ((scratchCardOyaOvpOs3 == null || (unscratchedProperties5 = scratchCardOyaOvpOs3.getUnscratchedProperties()) == null) ? false : Intrinsics.areEqual(unscratchedProperties5.getShowExpiryTimer(), Boolean.TRUE)) {
                    View itemView = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    ScratchCard scratchCardOyaOvpOs4 = offer.oyaOvpOs();
                    z10 = true;
                    VI3TfJlk.f4bPf(vI3TfJlk, itemView, (scratchCardOyaOvpOs4 == null || (expireAt = scratchCardOyaOvpOs4.getExpireAt()) == null) ? 0L : Long.parseLong(expireAt), false, 4, null);
                } else {
                    z10 = true;
                    ScratchCard scratchCardOyaOvpOs5 = offer.oyaOvpOs();
                    String expireAt2 = scratchCardOyaOvpOs5 != null ? scratchCardOyaOvpOs5.getExpireAt() : null;
                    if (expireAt2 == null || expireAt2.length() == 0) {
                        View itemView2 = this.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        vI3TfJlk.z3luKc(itemView2, offer.oyaOvpOs());
                    } else {
                        View itemView3 = this.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
                        vI3TfJlk.egsKh(itemView3, offer.oyaOvpOs());
                    }
                }
                if (offer.sMxPLer() == z10 ? z10 : false) {
                    objectRef.element = c1pvtY(offer);
                    appCompatImageView.setVisibility(0);
                    imageView.setContentDescription(view.getContext().getString(Mp.HicDZW.accessibility_lucky_draw_card));
                    com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context);
                    ScratchCard scratchCardOyaOvpOs6 = offer.oyaOvpOs();
                    ?? r16 = r15;
                    if (scratchCardOyaOvpOs6 != null) {
                        UnscratchedProperties unscratchedProperties6 = scratchCardOyaOvpOs6.getUnscratchedProperties();
                        r16 = r15;
                        if (unscratchedProperties6 != null) {
                            String str = unscratchedProperties6.rewardImageUrl;
                            r16 = r15;
                            if (str != null) {
                                r16 = str;
                            }
                        }
                    }
                    i11 = 2;
                    r10 = 0;
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, r16, null, 2, null), appCompatImageView, null, 2, null);
                } else {
                    i11 = 2;
                    r10 = 0;
                }
                ScratchCard scratchCardOyaOvpOs7 = offer.oyaOvpOs();
                if (scratchCardOyaOvpOs7 == null || (unscratchedProperties4 = scratchCardOyaOvpOs7.getUnscratchedProperties()) == null || (bgSkinImgUrl = unscratchedProperties4.getBgSkinImgUrl()) == null) {
                    r13 = (String) objectRef.element;
                } else {
                    boolean zIsEmpty = TextUtils.isEmpty(bgSkinImgUrl);
                    r13 = bgSkinImgUrl;
                    if (zIsEmpty) {
                        r13 = r10;
                    }
                    if (r13 == 0) {
                        r13 = (String) objectRef.element;
                    }
                }
                objectRef.element = r13;
                Function1 function1EszJ2B0a = vI3TfJlk.nyeBEo().eszJ2B0a();
                View itemView4 = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView4, "itemView");
                function1EszJ2B0a.invoke(itemView4);
            } else {
                i11 = 2;
                r10 = 0;
                r10 = 0;
                r10 = 0;
                r10 = 0;
                r10 = 0;
                r10 = 0;
                r10 = 0;
                if (iZDWsfFRp == c0264MY3jR.ivfTYNl()) {
                    View view3 = this.itemView;
                    int i13 = Mp.W7Cnq5.unlockText;
                    ((TextView) view3.findViewById(i13)).setText("");
                    ((TextView) this.itemView.findViewById(i13)).setVisibility(8);
                    if (offer.sMxPLer()) {
                        appCompatImageView.setContentDescription(view.getContext().getString(Mp.HicDZW.accessibility_lucky_draw_card));
                        objectRef.element = c1pvtY(offer);
                    } else {
                        imageView.setContentDescription(view.getContext().getString(Mp.HicDZW.accessibility_locked_card));
                        ScratchCardImagesList scratchCardImagesList2 = vI3TfJlk.zigsCJW;
                        if (scratchCardImagesList2 != null) {
                            String lockedCard = scratchCardImagesList2.getLockedCard();
                            r11 = lockedCard;
                            if (lockedCard == null) {
                                r11 = "";
                            }
                        } else {
                            r11 = "";
                        }
                        objectRef.element = r11;
                    }
                    if (offer.sMxPLer()) {
                        appCompatImageView.setVisibility(0);
                        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                        Context context2 = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a2 = mY3jR2.eszJ2B0a(context2);
                        ScratchCard scratchCardOyaOvpOs8 = offer.oyaOvpOs();
                        ?? r17 = r15;
                        if (scratchCardOyaOvpOs8 != null) {
                            UnscratchedProperties unscratchedProperties7 = scratchCardOyaOvpOs8.getUnscratchedProperties();
                            r17 = r15;
                            if (unscratchedProperties7 != null) {
                                String str2 = unscratchedProperties7.rewardImageUrl;
                                r17 = r15;
                                if (str2 != null) {
                                    r17 = str2;
                                }
                            }
                        }
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a2, r17, null, 2, null), appCompatImageView, null, 2, null);
                    }
                    ScratchCard scratchCardOyaOvpOs9 = offer.oyaOvpOs();
                    if (scratchCardOyaOvpOs9 == null || (unscratchedProperties3 = scratchCardOyaOvpOs9.getUnscratchedProperties()) == null || (bgLockedSkinImgUrl = unscratchedProperties3.getBgLockedSkinImgUrl()) == null) {
                        r12 = (String) objectRef.element;
                    } else {
                        boolean zIsEmpty2 = TextUtils.isEmpty(bgLockedSkinImgUrl);
                        r12 = bgLockedSkinImgUrl;
                        if (zIsEmpty2) {
                            r12 = 0;
                        }
                        if (r12 == 0) {
                            r12 = (String) objectRef.element;
                        }
                    }
                    objectRef.element = r12;
                    Function1 function1EszJ2B0a2 = vI3TfJlk.nyeBEo().eszJ2B0a();
                    View itemView5 = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView5, "itemView");
                    function1EszJ2B0a2.invoke(itemView5);
                    ScratchCard scratchCardOyaOvpOs10 = offer.oyaOvpOs();
                    if ((scratchCardOyaOvpOs10 == null || (unscratchedProperties2 = scratchCardOyaOvpOs10.getUnscratchedProperties()) == null) ? false : Intrinsics.areEqual(unscratchedProperties2.getShowExpiryTimer(), Boolean.TRUE)) {
                        View itemView6 = this.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView6, "itemView");
                        ScratchCard scratchCardOyaOvpOs11 = offer.oyaOvpOs();
                        vI3TfJlk.d3penA(itemView6, (scratchCardOyaOvpOs11 == null || (unlocksAt = scratchCardOyaOvpOs11.getUnlocksAt()) == null) ? 0L : unlocksAt.longValue(), false);
                    }
                } else if (iZDWsfFRp == c0264MY3jR.qLLw0g()) {
                    ScratchCard scratchCardOyaOvpOs12 = offer.oyaOvpOs();
                    if (scratchCardOyaOvpOs12 == null || (unscratchedProperties = scratchCardOyaOvpOs12.getUnscratchedProperties()) == null || (unsupportedCard = unscratchedProperties.getBgSkinImgUrl()) == null) {
                        scratchCardImagesList = vI3TfJlk.zigsCJW;
                        if (scratchCardImagesList != null) {
                            unsupportedCard = scratchCardImagesList.getUnsupportedCard();
                        } else {
                            unsupportedCard = null;
                        }
                        r15 = unsupportedCard != null ? unsupportedCard : "";
                    } else {
                        if (TextUtils.isEmpty(unsupportedCard)) {
                            unsupportedCard = null;
                        }
                        if (unsupportedCard == null) {
                            scratchCardImagesList = vI3TfJlk.zigsCJW;
                            if (scratchCardImagesList != null) {
                                unsupportedCard = scratchCardImagesList.getUnsupportedCard();
                            } else {
                                unsupportedCard = null;
                            }
                            if (unsupportedCard != null) {
                            }
                        }
                    }
                    objectRef.element = r15;
                    Function1 function1EszJ2B0a3 = vI3TfJlk.nyeBEo().eszJ2B0a();
                    View itemView7 = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView7, "itemView");
                    function1EszJ2B0a3.invoke(itemView7);
                } else if (iZDWsfFRp == c0264MY3jR.osx7Pl0E()) {
                    String strZPJpxWz = offer.zPJpxWz();
                    ?? r18 = strZPJpxWz;
                    if (strZPJpxWz == null) {
                        r18 = "";
                    }
                    objectRef.element = r18;
                    imageView.setContentDescription(view.getContext().getString(Mp.HicDZW.accessibility_lucky_wheel));
                    ((TextView) this.itemView.findViewById(Mp.W7Cnq5.unlockText)).setVisibility(8);
                    if (!vI3TfJlk.ca3iT.containsValue(offer.rtsRj())) {
                        String strRtsRj = offer.rtsRj();
                        if (!(strRtsRj == null || strRtsRj.length() == 0)) {
                            ArrayMap arrayMap = vI3TfJlk.ca3iT;
                            Integer numValueOf = Integer.valueOf(i10);
                            String strRtsRj2 = offer.rtsRj();
                            if (strRtsRj2 == null) {
                                strRtsRj2 = "";
                            }
                            arrayMap.put(numValueOf, strRtsRj2);
                            Context context3 = view.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            String strValueOf = String.valueOf(i10);
                            String strRtsRj3 = offer.rtsRj();
                            ?? r19 = r15;
                            if (strRtsRj3 != null) {
                                r19 = strRtsRj3;
                            }
                            eImdmIyv(context3, "spin_banner_visible", CollectionsKt.arrayListOf(strValueOf, r19));
                        }
                    }
                }
            }
            if (Build.VERSION.SDK_INT < 26) {
                net.one97.paytm.vipcashback.utils.EY5bX.MY3jR mY3jR3 = net.one97.paytm.vipcashback.utils.EY5bX.eszJ2B0a;
                if (mY3jR3.zDWsfFRp()) {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR4 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                    Context context4 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR4.eszJ2B0a(context4), objectRef.element, r10, i11, r10).aXYSYCVY().pv6OM(mY3jR3.osx7Pl0E(this.itemView.getContext().getResources().getDimensionPixelOffset(Mp.N1vNRFSd.sc_landing_height)), mY3jR3.osx7Pl0E(this.itemView.getContext().getResources().getDimensionPixelOffset(Mp.N1vNRFSd.sc_landing_width))).aB0u11(Integer.valueOf(Mp.XbU7b.sc_place_holder)), imageView, r10, i11, r10);
                } else {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR5 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                    Context context5 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR5.eszJ2B0a(context5).aB0u11(Integer.valueOf(Mp.XbU7b.sc_place_holder)), objectRef.element, r10, i11, r10), imageView, r10, i11, r10);
                }
            } else {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR6 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context6 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR6.eszJ2B0a(context6).aB0u11(Integer.valueOf(Mp.XbU7b.sc_place_holder)), objectRef.element, r10, i11, r10), imageView, r10, i11, r10);
            }
            view.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.Gyx10a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    VI3TfJlk.LNd998w.sMxPLer(offer, this, view, i10, vI3TfJlk, view4);
                }
            });
        }

        public final String c1pvtY(net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8) {
            String luckyDrawCard;
            ScratchCard scratchCardOyaOvpOs;
            UnscratchedProperties unscratchedProperties;
            String str;
            String luckyDrawTop;
            String luckyDrawCard2;
            if (rfq3aa8 == null || (scratchCardOyaOvpOs = rfq3aa8.oyaOvpOs()) == null || (unscratchedProperties = scratchCardOyaOvpOs.getUnscratchedProperties()) == null || (str = unscratchedProperties.rewardImageUrl) == null) {
                ScratchCardImagesList scratchCardImagesList = this.njNibPNp.zigsCJW;
                return (scratchCardImagesList == null || (luckyDrawCard = scratchCardImagesList.getLuckyDrawCard()) == null) ? "" : luckyDrawCard;
            }
            VI3TfJlk vI3TfJlk = this.njNibPNp;
            if (str.length() == 0) {
                ScratchCardImagesList scratchCardImagesList2 = vI3TfJlk.zigsCJW;
                return (scratchCardImagesList2 == null || (luckyDrawCard2 = scratchCardImagesList2.getLuckyDrawCard()) == null) ? "" : luckyDrawCard2;
            }
            ScratchCardImagesList scratchCardImagesList3 = vI3TfJlk.zigsCJW;
            return (scratchCardImagesList3 == null || (luckyDrawTop = scratchCardImagesList3.getLuckyDrawTop()) == null) ? "" : luckyDrawTop;
        }

        public final void eImdmIyv(Context context, String actionName, ArrayList labels) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(actionName, "actionName");
            Intrinsics.checkNotNullParameter(labels, "labels");
            this.njNibPNp.myMyVU(context, "cashback_offers", actionName, labels, context instanceof AJRVIPCashBackActivity ? "/cashback-landing" : "/cashback-offers", "cashback");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ VI3TfJlk dNE3s;
        public final AppCompatButton fdmP9GD;
        public final TextView gmzPK;
        public final ConstraintLayout njNibPNp;
        public final TextView pz7TsV;
        public final ConstraintLayout vo5p9AUA;
        public final AppCompatImageView vskcqLTQ;
        public final LottieAnimationView xINpNt2d;
        public final TextView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(VI3TfJlk vI3TfJlk, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.dNE3s = vI3TfJlk;
            View viewFindViewById = itemView.findViewById(Mp.W7Cnq5.clTopOfferRoot);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById;
            this.njNibPNp = constraintLayout;
            View viewFindViewById2 = itemView.findViewById(Mp.W7Cnq5.clTopOffer);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            ConstraintLayout constraintLayout2 = (ConstraintLayout) viewFindViewById2;
            this.vo5p9AUA = constraintLayout2;
            View viewFindViewById3 = itemView.findViewById(Mp.W7Cnq5.tvTopOfferTitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.gmzPK = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(Mp.W7Cnq5.tvTopOfferDescription);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.zYD7SXW6 = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(Mp.W7Cnq5.activateLoader);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            LottieAnimationView lottieAnimationView = (LottieAnimationView) viewFindViewById5;
            this.xINpNt2d = lottieAnimationView;
            View viewFindViewById6 = itemView.findViewById(Mp.W7Cnq5.btnTopOffer);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            AppCompatButton appCompatButton = (AppCompatButton) viewFindViewById6;
            this.fdmP9GD = appCompatButton;
            View viewFindViewById7 = itemView.findViewById(Mp.W7Cnq5.ivTopOfferImage);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.vskcqLTQ = (AppCompatImageView) viewFindViewById7;
            View viewFindViewById8 = itemView.findViewById(Mp.W7Cnq5.tvTopOfferText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.pz7TsV = (TextView) viewFindViewById8;
            GradientDrawable gradientDrawable = new GradientDrawable();
            Context context = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int i10 = Mp.N1vNRFSd.dimen_24;
            gradientDrawable.setCornerRadius(Pc.W7Cnq5.eszJ2B0a(context, i10));
            Context context2 = itemView.getContext();
            int i11 = R.color.color_00B8F5;
            gradientDrawable.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(context2, i11));
            appCompatButton.setBackground(gradientDrawable);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            Context context3 = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            gradientDrawable2.setCornerRadius(Pc.W7Cnq5.eszJ2B0a(context3, i10));
            gradientDrawable2.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(itemView.getContext(), R.color.white));
            Context context4 = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            int i12 = Mp.N1vNRFSd.dimen_1dp;
            gradientDrawable2.setStroke(Pc.W7Cnq5.eszJ2B0a(context4, i12), fc6oya3h.RFQ3AA8.eLbhX59K(itemView.getContext(), i11));
            lottieAnimationView.setBackground(gradientDrawable2);
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            Context context5 = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            int i13 = Mp.N1vNRFSd.dimen_12;
            gradientDrawable3.setCornerRadius(Pc.W7Cnq5.eszJ2B0a(context5, i13));
            gradientDrawable3.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(itemView.getContext(), R.color.color_FFFFFF));
            Context context6 = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            int iEszJ2B0a = Pc.W7Cnq5.eszJ2B0a(context6, i12);
            Context context7 = itemView.getContext();
            int i14 = R.color.sf_smart_button_border_color;
            gradientDrawable3.setStroke(iEszJ2B0a, fc6oya3h.RFQ3AA8.eLbhX59K(context7, i14));
            constraintLayout2.setBackground(gradientDrawable3);
            GradientDrawable gradientDrawable4 = new GradientDrawable();
            Context context8 = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
            gradientDrawable4.setCornerRadius(Pc.W7Cnq5.eszJ2B0a(context8, i13));
            gradientDrawable4.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(itemView.getContext(), R.color.color_F5F9FE));
            Context context9 = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
            gradientDrawable4.setStroke(Pc.W7Cnq5.eszJ2B0a(context9, i12), fc6oya3h.RFQ3AA8.eLbhX59K(itemView.getContext(), i14));
            constraintLayout.setBackground(gradientDrawable4);
            sMxPLer();
        }

        public static final void eImdmIyv(net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8, N1vNRFSd n1vNRFSd, VI3TfJlk vI3TfJlk, View view) {
            if (rfq3aa8.eszJ2B0a()) {
                net.one97.paytm.vipcashback.utils.LksRT6.eszJ2B0a.eLbhX59K(true);
                String strIvfTYNl = rfq3aa8.ivfTYNl();
                if (strIvfTYNl == null || strIvfTYNl.length() == 0) {
                    return;
                }
                net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(n1vNRFSd.itemView.getContext(), rfq3aa8.ivfTYNl());
                return;
            }
            n1vNRFSd.fdmP9GD.setVisibility(4);
            vI3TfJlk.ceTXybVl(n1vNRFSd.xINpNt2d, Boolean.TRUE);
            Function2 function2QLLw0g = vI3TfJlk.qLLw0g();
            if (function2QLLw0g != null) {
                function2QLLw0g.invoke(Integer.valueOf(n1vNRFSd.getBindingAdapterPosition()), vI3TfJlk.fdmP9GD);
            }
            vI3TfJlk.mnnFu(n1vNRFSd.itemView.getContext(), "cashback_offers", "top_offer_activate_CTA_clicked", CollectionsKt.arrayListOf(String.valueOf(rfq3aa8.rjljd6i()), SDKConstants.FALSE), "/cashback-landing", "cashback");
        }

        public static final void mK94T(net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8, N1vNRFSd n1vNRFSd, VI3TfJlk vI3TfJlk, View view) {
            String strN84TFkA9 = rfq3aa8.n84TFkA9();
            if (strN84TFkA9 != null && strN84TFkA9.length() != 0) {
                net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(n1vNRFSd.itemView.getContext(), rfq3aa8.n84TFkA9());
            }
            vI3TfJlk.mnnFu(n1vNRFSd.itemView.getContext(), "cashback_offers", "top_offer_card_clicked", CollectionsKt.arrayListOf(String.valueOf(rfq3aa8.rjljd6i()), String.valueOf(rfq3aa8.eszJ2B0a())), "/cashback-landing", "cashback");
        }

        public final void c1pvtY(final net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 offer, int i10) {
            Intrinsics.checkNotNullParameter(offer, "offer");
            sMxPLer();
            this.fdmP9GD.setVisibility(0);
            this.dNE3s.ceTXybVl(this.xINpNt2d, Boolean.FALSE);
            int i11 = (int) (((double) this.itemView.getContext().getResources().getDisplayMetrics().widthPixels) * 0.8d);
            ViewGroup.LayoutParams layoutParams = this.njNibPNp.getLayoutParams();
            layoutParams.width = i11;
            this.njNibPNp.setLayoutParams(layoutParams);
            if (offer.eszJ2B0a()) {
                this.fdmP9GD.setText(offer.osx7Pl0E());
            } else {
                this.fdmP9GD.setText(this.itemView.getContext().getString(Mp.HicDZW.activate));
            }
            AppCompatButton appCompatButton = this.fdmP9GD;
            final VI3TfJlk vI3TfJlk = this.dNE3s;
            appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.NUIvmoc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VI3TfJlk.N1vNRFSd.eImdmIyv(offer, this, vI3TfJlk, view);
                }
            });
            this.gmzPK.setText(offer.jAM6dcNA());
            this.zYD7SXW6.setText(offer.mTWLV());
            this.pz7TsV.setText(Html.fromHtml(offer.uTIfLNK0(), 63));
            sMxPLer();
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context);
            String strZPJpxWz = offer.zPJpxWz();
            if (strZPJpxWz == null) {
                strZPJpxWz = "";
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, strZPJpxWz, null, 2, null), this.vskcqLTQ, null, 2, null);
            ConstraintLayout constraintLayout = this.njNibPNp;
            final VI3TfJlk vI3TfJlk2 = this.dNE3s;
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.O5Z56VT6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VI3TfJlk.N1vNRFSd.mK94T(offer, this, vI3TfJlk2, view);
                }
            });
            if (offer.yxejkub()) {
                return;
            }
            this.dNE3s.mnnFu(this.itemView.getContext(), "cashback_offers", "top_offer_card_impression", CollectionsKt.arrayListOf(String.valueOf(offer.rjljd6i()), String.valueOf(offer.eszJ2B0a())), "/cashback-landing", "cashback");
        }

        public final void sMxPLer() {
            Qq2TyU2J qq2TyU2J = Qq2TyU2J.eszJ2B0a;
            qq2TyU2J.eszJ2B0a(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.pz7TsV, this.xINpNt2d, (64 & 64) != 0 ? qq2TyU2J.oZ7qYn() : false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class W7Cnq5 extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ VI3TfJlk njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(VI3TfJlk vI3TfJlk, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.njNibPNp = vI3TfJlk;
        }

        public static final void sMxPLer(W7Cnq5 w7Cnq5, VI3TfJlk vI3TfJlk, View view) {
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            View itemView = w7Cnq5.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            companion.jdF33N(itemView);
            Function2 function2QLLw0g = vI3TfJlk.qLLw0g();
            if (function2QLLw0g != null) {
                function2QLLw0g.invoke(Integer.valueOf(w7Cnq5.getBindingAdapterPosition()), vI3TfJlk.fdmP9GD);
            }
        }

        public final void bsO5Vo(net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 offer, int i10) {
            Intrinsics.checkNotNullParameter(offer, "offer");
            net.one97.paytm.vipcashback.utils.MY3jR mY3jR = net.one97.paytm.vipcashback.utils.MY3jR.eszJ2B0a;
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            mY3jR.eszJ2B0a(itemView);
            View view = this.itemView;
            final VI3TfJlk vI3TfJlk = this.njNibPNp;
            view.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.JmXmcSi
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    VI3TfJlk.W7Cnq5.sMxPLer(this.njNibPNp, vI3TfJlk, view2);
                }
            });
        }
    }

    public VI3TfJlk(net.one97.paytm.v2.features.cashbacklanding.ui.MY3jR adapterHelper) {
        Intrinsics.checkNotNullParameter(adapterHelper, "adapterHelper");
        this.vo5p9AUA = new net.one97.paytm.referral.utility.MY3jR(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()));
        this.gmzPK = adapterHelper;
        this.zYD7SXW6 = new ArrayList();
        this.fdmP9GD = "";
        this.pz7TsV = 7L;
        this.dNE3s = 24L;
        this.i2VlO = new HashMap();
        this.zigsCJW = new ScratchCardImagesList();
        this.ca3iT = new ArrayMap();
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        this.i2VlO = companion.m7KrVcu();
        this.zigsCJW = companion.zlPyDfl();
        this.bBHqyf = new ArrayList();
    }

    public static /* synthetic */ void f4bPf(VI3TfJlk vI3TfJlk, View view, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        vI3TfJlk.d3penA(view, j10, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long wtGiK9b(String str) {
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return (long) Float.parseFloat(str);
    }

    public void ceTXybVl(LottieAnimationView lottieAnimationView, Boolean bool) {
        p682wc.MY3jR.C2315MY3jR.eszJ2B0a(this, lottieAnimationView, bool);
    }

    public final void d3penA(View view, long j10, boolean z10) {
        String str;
        String str2;
        long jIvfTYNl = j10 - ZQB7k.eszJ2B0a.ivfTYNl();
        if (jIvfTYNl > 0) {
            long j11 = jIvfTYNl / ((long) 60000);
            long j12 = jIvfTYNl / ((long) 3600000);
            long j13 = jIvfTYNl / ((long) 86400000);
            if (j11 < 60) {
                str = " " + j11 + " " + (j11 == 1 ? view.getContext().getString(Mp.HicDZW.cashback_min) : view.getContext().getString(Mp.HicDZW.cashback_mins));
            } else if (1 > j12 || j12 >= 73) {
                str = " " + j13 + " " + view.getContext().getString(Mp.HicDZW.days_scratch_card);
            } else {
                str = " " + j12 + " " + (j12 == 1 ? view.getContext().getString(Mp.HicDZW.cashback_hr) : view.getContext().getString(Mp.HicDZW.cashback_hrs));
            }
            TextView textView = (TextView) view.findViewById(Mp.W7Cnq5.unlockText);
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setBackground(companion.oqgjooY(context, Mp.LNd998w.color_FED533, 0.0f, 0.0f));
            if (z10) {
                str2 = view.getContext().getString(Mp.HicDZW.expiring_in_scratch_card) + str;
            } else {
                str2 = view.getContext().getString(Mp.HicDZW.unlocking_in_scratch_card) + str;
            }
            textView.setText(str2);
            textView.setVisibility(0);
        }
    }

    public final float eTQUrp(float f10) {
        int i10;
        try {
            i10 = (int) (f10 * Resources.getSystem().getDisplayMetrics().density);
        } catch (Exception unused) {
            i10 = 0;
        }
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0008  */
    public final void egsKh(View view, ScratchCard scratchCard) {
        String expireAt;
        String str;
        if (scratchCard != null) {
            try {
                expireAt = scratchCard.getExpireAt();
                if (expireAt == null) {
                    expireAt = "0";
                }
            } catch (Exception unused) {
                return;
            }
        } else {
            expireAt = "0";
        }
        long jIvfTYNl = ZQB7k.eszJ2B0a.ivfTYNl();
        long j10 = (Long.parseLong(expireAt) - jIvfTYNl) / ((long) 3600000);
        if (0 > j10 || j10 >= 49) {
            z3luKc(view, scratchCard);
            return;
        }
        if (j10 == 0) {
            long j11 = (Long.parseLong(expireAt) - jIvfTYNl) / ((long) 60000);
            if (j11 <= 0) {
                z3luKc(view, scratchCard);
                return;
            }
            String string = j11 == 1 ? view.getContext().getString(Mp.HicDZW.minute_scratch_card) : view.getContext().getString(Mp.HicDZW.minutes_scratch_card);
            Intrinsics.checkNotNull(string);
            str = view.getContext().getString(Mp.HicDZW.expiring_in_scratch_card) + " " + j11 + " " + string;
        } else {
            String string2 = j10 == 1 ? view.getContext().getString(Mp.HicDZW.hour_scratch_card) : view.getContext().getString(Mp.HicDZW.hours_scratch_card);
            Intrinsics.checkNotNull(string2);
            str = view.getContext().getString(Mp.HicDZW.expiring_in_scratch_card) + " " + j10 + " " + string2;
        }
        TextView textView = (TextView) view.findViewById(Mp.W7Cnq5.unlockText);
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setBackground(companion.oqgjooY(context, Mp.LNd998w.color_FED533, 0.0f, 0.0f));
        textView.setText(str);
        textView.setVisibility(0);
    }

    public final void fk0tr(boolean z10) {
        this.xINpNt2d = z10;
    }

    public final void gA0EO(String str) {
        if (str == null || str.length() == 0) {
            str = "";
        }
        this.fdmP9GD = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.zYD7SXW6.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        int iZDWsfFRp = ((net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) this.zYD7SXW6.get(i10)).zDWsfFRp();
        Zp.RFQ3AA8.MY3jR.C0264MY3jR c0264MY3jR = Zp.RFQ3AA8.MY3jR.eszJ2B0a;
        if (iZDWsfFRp == c0264MY3jR.zPJpxWz() || iZDWsfFRp == c0264MY3jR.ivfTYNl() || iZDWsfFRp == c0264MY3jR.qLLw0g() || iZDWsfFRp == c0264MY3jR.osx7Pl0E()) {
            return c0264MY3jR.zPJpxWz();
        }
        if (iZDWsfFRp == c0264MY3jR.rjljd6i()) {
            return c0264MY3jR.rjljd6i();
        }
        return (iZDWsfFRp == c0264MY3jR.eszJ2B0a() || iZDWsfFRp == c0264MY3jR.dUI84()) ? c0264MY3jR.eszJ2B0a() : iZDWsfFRp;
    }

    public final Bitmap jdF33N(Bitmap bitmap, Context context, int i10) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(context, "context");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i11 = height / 2;
        int i12 = width / 2;
        int iMin = Math.min(i11, i12);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width + 8, height + 8, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setStyle(Paint.Style.FILL);
        float f10 = i12 + 4;
        float f11 = i11 + 4;
        float f12 = iMin;
        canvas.drawCircle(f10, f11, f12, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, 4.0f, 4.0f, paint);
        paint.setXfermode(null);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(i10);
        paint.setStrokeWidth(context.getResources().getDimension(Mp.N1vNRFSd.dimen_2dp));
        canvas.drawCircle(f10, f11, f12, paint);
        return bitmapCreateBitmap;
    }

    @Override // net.one97.paytm.referral.utility.AAnYcst
    public void mnnFu(Context context, String str, String str2, ArrayList arrayList, String str3, String str4) {
        this.vo5p9AUA.mnnFu(context, str, str2, arrayList, str3, str4);
    }

    public final void myMyVU(Context context, String str, String str2, ArrayList arrayList, String str3, String str4) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new HicDZW(context, str, str2, arrayList, str3, str4, null), 3, null);
    }

    public final net.one97.paytm.v2.features.cashbacklanding.ui.MY3jR nyeBEo() {
        return this.gmzPK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = this.zYD7SXW6.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8 = (net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) obj;
        if (holder instanceof LNd998w) {
            ((LNd998w) holder).bsO5Vo(rfq3aa8, i10);
            return;
        }
        if (holder instanceof XbU7b) {
            ((XbU7b) holder).sMxPLer(rfq3aa8, i10);
            return;
        }
        if (holder instanceof W7Cnq5) {
            ((W7Cnq5) holder).bsO5Vo(rfq3aa8, i10);
            return;
        }
        if (holder instanceof GU39Hcg) {
            ((GU39Hcg) holder).bsO5Vo(rfq3aa8, i10);
        } else if (holder instanceof N1vNRFSd) {
            ((N1vNRFSd) holder).c1pvtY(rfq3aa8, i10);
        } else if (holder instanceof MY3jR) {
            ((MY3jR) holder).sMxPLer(rfq3aa8, i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Zp.RFQ3AA8.MY3jR.C0264MY3jR c0264MY3jR = Zp.RFQ3AA8.MY3jR.eszJ2B0a;
        if (i10 == c0264MY3jR.zPJpxWz()) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(Mp.GU39Hcg.scratch_card_list_item, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new LNd998w(this, viewInflate);
        }
        if (i10 == c0264MY3jR.rjljd6i()) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(Mp.GU39Hcg.top_offers_item, parent, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new XbU7b(this, viewInflate2);
        }
        if (i10 == c0264MY3jR.zDWsfFRp() || i10 == c0264MY3jR.uTIfLNK0()) {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(Mp.GU39Hcg.top_offers_list_item, parent, false);
            Intrinsics.checkNotNull(viewInflate3);
            return new GU39Hcg(this, viewInflate3);
        }
        if (i10 == c0264MY3jR.eszJ2B0a() || i10 == c0264MY3jR.dUI84()) {
            View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(Mp.GU39Hcg.item_active_offers_v2, parent, false);
            Intrinsics.checkNotNull(viewInflate4);
            return new MY3jR(this, viewInflate4);
        }
        if (i10 == c0264MY3jR.oZ7qYn()) {
            View viewInflate5 = LayoutInflater.from(parent.getContext()).inflate(Mp.GU39Hcg.item_top_offers, parent, false);
            Intrinsics.checkNotNull(viewInflate5);
            return new N1vNRFSd(this, viewInflate5);
        }
        View viewInflate6 = LayoutInflater.from(parent.getContext()).inflate(Mp.GU39Hcg.cashback_list_viewall_item, parent, false);
        ImageView imageView = (ImageView) viewInflate6.findViewById(Mp.W7Cnq5.viewAllImage);
        imageView.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(imageView.getContext(), Mp.LNd998w.color_00ACED));
        Intrinsics.checkNotNull(viewInflate6);
        return new W7Cnq5(this, viewInflate6);
    }

    @Override // net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst
    public void rjljd6i(ArrayList data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.xINpNt2d) {
            data.add(new net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8(null, null, null, null, Zp.RFQ3AA8.MY3jR.eszJ2B0a.q1ORKN(), false, 32, null));
        }
        androidx.recyclerview.widget.JQAVH.N1vNRFSd n1vNRFSdAXYSYCVY = androidx.recyclerview.widget.JQAVH.aXYSYCVY(new AAnYcst(this.zYD7SXW6, data));
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdAXYSYCVY, "calculateDiff(...)");
        ArrayList arrayList = this.zYD7SXW6;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.zYD7SXW6.addAll(data);
        n1vNRFSdAXYSYCVY.zDWsfFRp(this);
    }

    @Override // net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst
    public void uTIfLNK0(int i10) {
        this.vskcqLTQ = i10;
    }

    public final void z3luKc(View view, ScratchCard scratchCard) {
        String redemptionType;
        String frontendRedemptionType;
        if (!Tp.N1vNRFSd.eszJ2B0a.bzHsCEa()) {
            ((TextView) view.findViewById(Mp.W7Cnq5.unlockText)).setVisibility(8);
            return;
        }
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        String str = "";
        if (scratchCard == null || (redemptionType = scratchCard.getRedemptionType()) == null) {
            redemptionType = "";
        }
        if (companion.rCZ0V(redemptionType) && scratchCard != null && (frontendRedemptionType = scratchCard.getFrontendRedemptionType()) != null) {
            str = frontendRedemptionType;
        }
        if (str.length() > 0) {
            TextView textView = (TextView) view.findViewById(Mp.W7Cnq5.unlockText);
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setBackground(companion.oqgjooY(context, Mp.LNd998w.color_FED533, 0.0f, 0.0f));
            textView.setText(str);
            textView.setVisibility(0);
        }
    }

    @Override // net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst
    public void zPJpxWz(Stack customViewObj, Stack headerViewObj) {
        Intrinsics.checkNotNullParameter(customViewObj, "customViewObj");
        Intrinsics.checkNotNullParameter(headerViewObj, "headerViewObj");
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class GU39Hcg extends RecyclerView.GMtmhHQ {
        public int fdmP9GD;
        public final Drawable gmzPK;
        public final TextView njNibPNp;
        public final TextView vo5p9AUA;
        public final /* synthetic */ VI3TfJlk vskcqLTQ;
        public final ImageView xINpNt2d;
        public final RelativeLayout zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(VI3TfJlk vI3TfJlk, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.vskcqLTQ = vI3TfJlk;
            View viewFindViewById = itemView.findViewById(Mp.W7Cnq5.offerTitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(Mp.W7Cnq5.offerSubTitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (TextView) viewFindViewById2;
            this.gmzPK = fc6oya3h.RFQ3AA8.osx7Pl0E(itemView.getContext(), Mp.XbU7b.cashback_offer_item_overlay);
            View viewFindViewById3 = itemView.findViewById(Mp.W7Cnq5.overlayView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.zYD7SXW6 = (RelativeLayout) viewFindViewById3;
            ImageView imageView = (ImageView) itemView.findViewById(Mp.W7Cnq5.offerLogo);
            this.xINpNt2d = imageView;
            this.fdmP9GD = fc6oya3h.RFQ3AA8.eLbhX59K(imageView.getContext(), Mp.LNd998w.color_E8EDF3);
        }

        public static final void sMxPLer(GU39Hcg gU39Hcg, VI3TfJlk vI3TfJlk, View view) {
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            View itemView = gU39Hcg.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            companion.jdF33N(itemView);
            Function2 function2QLLw0g = vI3TfJlk.qLLw0g();
            if (function2QLLw0g != null) {
                function2QLLw0g.invoke(Integer.valueOf(gU39Hcg.getBindingAdapterPosition()), vI3TfJlk.fdmP9GD);
            }
        }

        public final void bsO5Vo(net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 offer, int i10) {
            Intrinsics.checkNotNullParameter(offer, "offer");
            View view = this.itemView;
            if (view != null) {
                final VI3TfJlk vI3TfJlk = this.vskcqLTQ;
                view.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.Jg4Z0Io9
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        VI3TfJlk.GU39Hcg.sMxPLer(this.njNibPNp, vI3TfJlk, view2);
                    }
                });
                Function1 function1EszJ2B0a = vI3TfJlk.nyeBEo().eszJ2B0a();
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                function1EszJ2B0a.invoke(itemView);
                this.njNibPNp.setText(offer.jAM6dcNA());
                if (Integer.valueOf(getItemViewType()).equals(Integer.valueOf(Zp.RFQ3AA8.MY3jR.eszJ2B0a.zDWsfFRp()))) {
                    net.one97.paytm.referral.utility.RFQ3AA8.osx7Pl0E(this.vo5p9AUA, offer.mTWLV());
                } else {
                    TextView textView = this.vo5p9AUA;
                    String strMTWLV = offer.mTWLV();
                    textView.setText((strMTWLV == null || strMTWLV.length() <= 0) ? "" : offer.mTWLV());
                }
                TextView textView2 = this.njNibPNp;
                Context context = this.itemView.getContext();
                int i11 = Mp.LNd998w.black;
                textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i11));
                this.vo5p9AUA.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), i11));
                this.zYD7SXW6.setBackground(this.gmzPK);
                MY3jR mY3jR = new MY3jR(vI3TfJlk);
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context2 = this.xINpNt2d.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jROZ7qYn = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context2), offer.zPJpxWz(), null, 2, null).aXYSYCVY().oZ7qYn();
                int i12 = Mp.XbU7b.voucher_deal_placeholder;
                c1237MY3jROZ7qYn.aB0u11(Integer.valueOf(i12)).zPJpxWz(Integer.valueOf(i12)).gbFHS2(this.xINpNt2d, mY3jR);
                Function1 function1EszJ2B0a2 = vI3TfJlk.nyeBEo().eszJ2B0a();
                View itemView2 = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                function1EszJ2B0a2.invoke(itemView2);
            }
        }

        public final int c1pvtY() {
            return this.fdmP9GD;
        }

        public final ImageView eImdmIyv() {
            return this.xINpNt2d;
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements B7.RFQ3AA8 {
            public final /* synthetic */ VI3TfJlk aXYSYCVY;

            public MY3jR(VI3TfJlk vI3TfJlk) {
                this.aXYSYCVY = vI3TfJlk;
            }

            public static final void eLbhX59K(Bitmap bitmap, GU39Hcg gU39Hcg, VI3TfJlk vI3TfJlk) {
                if (bitmap != null) {
                    ImageView imageViewEImdmIyv = gU39Hcg.eImdmIyv();
                    Resources resources = gU39Hcg.eImdmIyv().getResources();
                    Context context = gU39Hcg.eImdmIyv().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    kvnq9ju.LNd998w lNd998wEszJ2B0a = kvnq9ju.N1vNRFSd.eszJ2B0a(resources, vI3TfJlk.jdF33N(bitmap, context, gU39Hcg.c1pvtY()));
                    lNd998wEszJ2B0a.ivfTYNl(true);
                    imageViewEImdmIyv.setImageDrawable(lNd998wEszJ2B0a);
                }
            }

            @Override // B7.RFQ3AA8
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public void onSuccess(final Bitmap bitmap, B7.LNd998w lNd998w) {
                Handler handler = new Handler();
                final GU39Hcg gU39Hcg = GU39Hcg.this;
                final VI3TfJlk vI3TfJlk = this.aXYSYCVY;
                handler.post(new Runnable() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.XR9Xco
                    @Override // java.lang.Runnable
                    public final void run() {
                        VI3TfJlk.GU39Hcg.MY3jR.eLbhX59K(bitmap, gU39Hcg, vI3TfJlk);
                    }
                });
            }

            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final ImageView fdmP9GD;
        public final TextView gmzPK;
        public final ImageView njNibPNp;
        public final TextView vo5p9AUA;
        public final /* synthetic */ VI3TfJlk vskcqLTQ;
        public final ConstraintLayout xINpNt2d;
        public final ProgressBar zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(VI3TfJlk vI3TfJlk, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.vskcqLTQ = vI3TfJlk;
            this.njNibPNp = (ImageView) view.findViewById(Mp.W7Cnq5.imageActiveOffers);
            this.vo5p9AUA = (TextView) view.findViewById(Mp.W7Cnq5.detailsTextActiveOffers);
            this.gmzPK = (TextView) view.findViewById(Mp.W7Cnq5.titleTextActiveOffers);
            this.zYD7SXW6 = (ProgressBar) view.findViewById(Mp.W7Cnq5.seekActiveOffers);
            this.xINpNt2d = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.containerNewActiveOffers);
            this.fdmP9GD = (ImageView) view.findViewById(Mp.W7Cnq5.right_arrow_active_offers);
        }

        public static final void c1pvtY(net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8, MY3jR mY3jR, VI3TfJlk vI3TfJlk, View view) {
            String strN84TFkA9 = rfq3aa8.n84TFkA9();
            if (strN84TFkA9 == null || strN84TFkA9.length() == 0) {
                return;
            }
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(mY3jR.xINpNt2d.getContext(), rfq3aa8.n84TFkA9());
            vI3TfJlk.mnnFu(mY3jR.xINpNt2d.getContext(), "cashback_offers", "active_offer_popup_card_clicked", CollectionsKt.arrayListOf(String.valueOf(rfq3aa8.aXYSYCVY())), "/active-offers-popup", "cashback");
        }

        private final int mK94T(int i10, int i11) {
            try {
                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(this.itemView.getContext(), Kc.Lx1jI.Theme_Paytm_Dark_Translucent_v3);
                TypedValue typedValue = new TypedValue();
                if (!contextThemeWrapper.getTheme().resolveAttribute(i10, typedValue, true)) {
                    return fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), i11);
                }
                int i12 = typedValue.resourceId;
                return i12 != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(contextThemeWrapper, i12) : typedValue.data;
            } catch (Exception unused) {
                return fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), i11);
            }
        }

        public final void bsO5Vo() {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K;
            try {
                hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            } catch (Exception unused) {
            }
            if (hicDZWELbhX59K != null ? hicDZWELbhX59K.isDarkModeEnabled() : false) {
                int iMK94T = mK94T(Mp.RFQ3AA8.surface2, Mp.LNd998w.color_1d252d);
                int i10 = Mp.RFQ3AA8.textNeutralStrong;
                int i11 = Mp.LNd998w.white;
                int iMK94T2 = mK94T(i10, i11);
                int iMK94T3 = mK94T(Mp.RFQ3AA8.iconNeutralStrong, i11);
                int iMK94T4 = mK94T(Mp.RFQ3AA8.borderNeutralWeak, i11);
                float f10 = this.itemView.getResources().getDisplayMetrics().density * 12.0f;
                ConstraintLayout constraintLayout = this.xINpNt2d;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(f10);
                gradientDrawable.setColor(iMK94T);
                gradientDrawable.setStroke(RangesKt.coerceAtLeast((int) (1 * this.itemView.getResources().getDisplayMetrics().density), 1), iMK94T4);
                constraintLayout.setBackground(gradientDrawable);
                TextView textView = this.gmzPK;
                if (textView != null) {
                    textView.setTextColor(iMK94T2);
                }
                ImageView imageView = this.fdmP9GD;
                if (imageView != null) {
                    imageView.setColorFilter(iMK94T3);
                }
            }
        }

        public final ImageView eImdmIyv() {
            return this.njNibPNp;
        }

        public final void sMxPLer(final net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 offer, int i10) {
            int i11;
            String message;
            String offerTextOverride;
            p411nc.Jg4Z0Io9 activeOfferData;
            p411nc.NUIvmoc info;
            p411nc.MY3jR campaign;
            p411nc.Jg4Z0Io9 activeOfferData2;
            p411nc.NUIvmoc info2;
            ArrayList<p411nc.RFQ3AA8> transactions;
            p411nc.Jg4Z0Io9 activeOfferData3;
            p411nc.NUIvmoc info3;
            ArrayList<p411nc.RFQ3AA8> transactions2;
            p411nc.Jg4Z0Io9 activeOfferData4;
            p411nc.NUIvmoc info4;
            ArrayList<p411nc.RFQ3AA8> transactions3;
            Intrinsics.checkNotNullParameter(offer, "offer");
            net.one97.paytm.v2.features.cashbacklanding.model.MY3jR mY3jRELbhX59K = offer.eLbhX59K();
            int size = 0;
            if (mY3jRELbhX59K == null || (activeOfferData3 = mY3jRELbhX59K.getActiveOfferData()) == null || (info3 = activeOfferData3.getInfo()) == null || (transactions2 = info3.getTransactions()) == null) {
                i11 = 0;
            } else {
                Iterator<T> it2 = transactions2.iterator();
                i11 = 0;
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(((p411nc.RFQ3AA8) it2.next()).getStatus(), Zp.RFQ3AA8.Bv3FS.eszJ2B0a.aXYSYCVY())) {
                        net.one97.paytm.v2.features.cashbacklanding.model.MY3jR mY3jRELbhX59K2 = offer.eLbhX59K();
                        if (i11 <= ((mY3jRELbhX59K2 == null || (activeOfferData4 = mY3jRELbhX59K2.getActiveOfferData()) == null || (info4 = activeOfferData4.getInfo()) == null || (transactions3 = info4.getTransactions()) == null) ? 0 : transactions3.size())) {
                            i11++;
                        }
                    }
                }
            }
            double d10 = i11;
            net.one97.paytm.v2.features.cashbacklanding.model.MY3jR mY3jRELbhX59K3 = offer.eLbhX59K();
            if (mY3jRELbhX59K3 != null && (activeOfferData2 = mY3jRELbhX59K3.getActiveOfferData()) != null && (info2 = activeOfferData2.getInfo()) != null && (transactions = info2.getTransactions()) != null) {
                size = transactions.size();
            }
            double d11 = (d10 / ((double) size)) * ((double) 100);
            if (d11 == 0.0d) {
                d11 = 4.0d;
            }
            ProgressBar progressBar = this.zYD7SXW6;
            if (progressBar != null) {
                progressBar.setProgress((int) d11);
            }
            TextView textView = this.vo5p9AUA;
            if (textView != null) {
                net.one97.paytm.v2.features.cashbacklanding.model.MY3jR mY3jRELbhX59K4 = offer.eLbhX59K();
                if (mY3jRELbhX59K4 == null || (activeOfferData = mY3jRELbhX59K4.getActiveOfferData()) == null || (info = activeOfferData.getInfo()) == null || (campaign = info.getCampaign()) == null || (offerTextOverride = campaign.getOfferTextOverride()) == null) {
                    offerTextOverride = "";
                }
                textView.setText(offerTextOverride);
            }
            TextView textView2 = this.gmzPK;
            if (textView2 != null) {
                net.one97.paytm.v2.features.cashbacklanding.model.MY3jR mY3jRELbhX59K5 = offer.eLbhX59K();
                if (mY3jRELbhX59K5 == null || (message = mY3jRELbhX59K5.getMessage()) == null) {
                    message = "";
                }
                textView2.setText(message);
            }
            bsO5Vo();
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context);
            String strQLLw0g = offer.qLLw0g();
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, strQLLw0g != null ? strQLLw0g : "", null, 2, null).aXYSYCVY().oZ7qYn().gbFHS2(null, new C2079MY3jR(this.vskcqLTQ));
            ConstraintLayout constraintLayout = this.xINpNt2d;
            final VI3TfJlk vI3TfJlk = this.vskcqLTQ;
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.U080F
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VI3TfJlk.MY3jR.c1pvtY(offer, this, vI3TfJlk, view);
                }
            });
            this.vskcqLTQ.mnnFu(this.itemView.getContext(), "cashback_offers", "active_offer_popup_card_impression", CollectionsKt.arrayListOf(String.valueOf(offer.aXYSYCVY())), "/active-offers-popup", "cashback");
        }

        /* JADX INFO: renamed from: net.one97.paytm.v2.features.cashbacklanding.ui.VI3TfJlk$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2079MY3jR implements B7.RFQ3AA8 {
            public final /* synthetic */ VI3TfJlk aXYSYCVY;

            public C2079MY3jR(VI3TfJlk vI3TfJlk) {
                this.aXYSYCVY = vI3TfJlk;
            }

            @Override // B7.RFQ3AA8
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
                if (bitmap != null) {
                    MY3jR mY3jR = MY3jR.this;
                    VI3TfJlk vI3TfJlk = this.aXYSYCVY;
                    ImageView imageViewEImdmIyv = mY3jR.eImdmIyv();
                    Resources resources = mY3jR.eImdmIyv().getResources();
                    Context context = mY3jR.eImdmIyv().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    kvnq9ju.LNd998w lNd998wEszJ2B0a = kvnq9ju.N1vNRFSd.eszJ2B0a(resources, vI3TfJlk.jdF33N(bitmap, context, fc6oya3h.RFQ3AA8.eLbhX59K(mY3jR.eImdmIyv().getContext(), Mp.LNd998w.color_21101010)));
                    lNd998wEszJ2B0a.ivfTYNl(true);
                    imageViewEImdmIyv.setImageDrawable(lNd998wEszJ2B0a);
                }
            }

            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class XbU7b extends RecyclerView.GMtmhHQ {
        public final GradientDrawable fdmP9GD;
        public final ImageView gmzPK;
        public final TextView njNibPNp;
        public final TextView vo5p9AUA;
        public final /* synthetic */ VI3TfJlk vskcqLTQ;
        public final ImageView xINpNt2d;
        public final ImageView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(VI3TfJlk vI3TfJlk, View itemView) {
            Drawable background;
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.vskcqLTQ = vI3TfJlk;
            View viewFindViewById = itemView.findViewById(Mp.W7Cnq5.tv_offerTitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(Mp.W7Cnq5.tv_offerSubTitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (TextView) viewFindViewById2;
            this.gmzPK = (ImageView) itemView.findViewById(Mp.W7Cnq5.tv_timer_image_view);
            this.zYD7SXW6 = (ImageView) itemView.findViewById(Mp.W7Cnq5.tv_expiring_soon_image_view);
            this.xINpNt2d = (ImageView) itemView.findViewById(Mp.W7Cnq5.tv_offerLogo);
            RelativeLayout relativeLayout = (RelativeLayout) itemView.findViewById(Mp.W7Cnq5.tv_overlayView);
            Drawable drawableMutate = (relativeLayout == null || (background = relativeLayout.getBackground()) == null) ? null : background.mutate();
            Intrinsics.checkNotNull(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            this.fdmP9GD = (GradientDrawable) drawableMutate;
        }

        public static final void c1pvtY(XbU7b xbU7b, net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8, VI3TfJlk vI3TfJlk, View view) {
            String strQ1ORKN;
            String strRjljd6i;
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            View itemView = xbU7b.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            companion.jdF33N(itemView);
            ArrayList arrayList = new ArrayList();
            if (rfq3aa8 != null && (strRjljd6i = rfq3aa8.rjljd6i()) != null) {
                arrayList.add(strRjljd6i);
            }
            if (rfq3aa8 != null && (strQ1ORKN = rfq3aa8.q1ORKN()) != null) {
                arrayList.add(strQ1ORKN);
            }
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            vI3TfJlk.myMyVU(context, "cashback_offers", "offer_card_clicked", arrayList, "/cashback-offers", "cashback");
            Function2 function2QLLw0g = vI3TfJlk.qLLw0g();
            if (function2QLLw0g != null) {
                function2QLLw0g.invoke(Integer.valueOf(xbU7b.getBindingAdapterPosition()), vI3TfJlk.fdmP9GD);
            }
        }

        public final GradientDrawable getRectangularShape(int i10) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(i10);
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 25.0f, 25.0f, 25.0f, 25.0f});
            return gradientDrawable;
        }

        public final Date getTodaysDate() {
            return Calendar.getInstance().getTime();
        }

        public final Date getValidDate(String str) {
            if (str == null) {
                return null;
            }
            try {
                return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'").parse(str);
            } catch (Exception unused) {
                return null;
            }
        }

        public final void sMxPLer(final net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 offer, int i10) {
            String border_color;
            Date todaysDate;
            String outline_color;
            String strReplace$default;
            Intrinsics.checkNotNullParameter(offer, "offer");
            View view = this.itemView;
            final VI3TfJlk vI3TfJlk = this.vskcqLTQ;
            if (offer.zDWsfFRp() == Zp.RFQ3AA8.MY3jR.eszJ2B0a.rjljd6i()) {
                Function1 function1EszJ2B0a = vI3TfJlk.nyeBEo().eszJ2B0a();
                Intrinsics.checkNotNull(view);
                function1EszJ2B0a.invoke(view);
                TextView textView = this.njNibPNp;
                if (textView != null) {
                    String strJAM6dcNA = offer.jAM6dcNA();
                    textView.setText((strJAM6dcNA == null || (strReplace$default = StringsKt.replace$default(strJAM6dcNA, SDKConstants.Amount_KEY, "", false, 4, (Object) null)) == null) ? null : StringsKt.capitalize(strReplace$default));
                }
                TextView textView2 = this.vo5p9AUA;
                if (textView2 != null) {
                    String strMTWLV = offer.mTWLV();
                    textView2.setText(strMTWLV != null ? StringsKt.replace$default(strMTWLV, SDKConstants.Amount_KEY, "", false, 4, (Object) null) : null);
                }
                this.gmzPK.setVisibility(8);
                this.zYD7SXW6.setVisibility(8);
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = fc6oya3h.RFQ3AA8.eLbhX59K(this.xINpNt2d.getContext(), Mp.LNd998w.color_E8EDF3);
                CampaignData.TagItemLayoutModel tagItemLayoutModelRJCQt16 = offer.rJCQt16();
                if (tagItemLayoutModelRJCQt16 != null && (outline_color = tagItemLayoutModelRJCQt16.getOutline_color()) != null && outline_color.length() != 0) {
                    intRef.element = Color.parseColor(outline_color);
                }
                MY3jR mY3jR = new MY3jR(vI3TfJlk, intRef);
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context = this.xINpNt2d.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context), offer.qLLw0g(), null, 2, null).aXYSYCVY().oZ7qYn().gbFHS2(null, mY3jR);
                try {
                    TextView textView3 = this.njNibPNp;
                    Context context2 = textView3.getContext();
                    int i11 = Mp.LNd998w.color_101010;
                    textView3.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context2, i11));
                    this.vo5p9AUA.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.njNibPNp.getContext(), i11));
                } catch (Exception unused) {
                }
                Date validDate = getValidDate(offer.bsO5Vo());
                if (validDate != null && (todaysDate = getTodaysDate()) != null) {
                    long time = validDate.getTime() - todaysDate.getTime();
                    if (time >= 0 && time <= TimeUnit.HOURS.toMillis(vI3TfJlk.dNE3s)) {
                        this.zYD7SXW6.setVisibility(0);
                        this.gmzPK.setVisibility(8);
                    } else if (time >= 0 && time <= TimeUnit.DAYS.toMillis(vI3TfJlk.pz7TsV)) {
                        this.zYD7SXW6.setVisibility(8);
                        this.gmzPK.setVisibility(0);
                    }
                }
                CampaignData.TagItemLayoutModel tagItemLayoutModelRJCQt17 = offer.rJCQt16();
                if (tagItemLayoutModelRJCQt17 != null) {
                    String title_text_color = tagItemLayoutModelRJCQt17.getTitle_text_color();
                    if (title_text_color != null && title_text_color.length() != 0) {
                        this.njNibPNp.setTextColor(Color.parseColor(title_text_color));
                    }
                    String subtitle_text_color = tagItemLayoutModelRJCQt17.getSubtitle_text_color();
                    if (subtitle_text_color != null && subtitle_text_color.length() != 0) {
                        this.vo5p9AUA.setTextColor(Color.parseColor(subtitle_text_color));
                    }
                    String bg_color = tagItemLayoutModelRJCQt17.getBg_color();
                    if (bg_color != null && bg_color.length() != 0) {
                        CampaignData.TagItemLayoutModel tagItemLayoutModelRJCQt18 = offer.rJCQt16();
                        if (tagItemLayoutModelRJCQt18 != null && (border_color = tagItemLayoutModelRJCQt18.getBorder_color()) != null && border_color.length() != 0) {
                            this.fdmP9GD.setStroke((int) vI3TfJlk.eTQUrp(1.0f), Color.parseColor(border_color));
                            this.vo5p9AUA.setBackground(getRectangularShape(Color.parseColor(border_color)));
                        }
                        this.fdmP9GD.setColor(Color.parseColor(bg_color));
                    }
                }
            }
            view.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.AXWzg4r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    VI3TfJlk.XbU7b.c1pvtY(this.njNibPNp, offer, vI3TfJlk, view2);
                }
            });
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements B7.RFQ3AA8 {
            public final /* synthetic */ VI3TfJlk aXYSYCVY;
            public final /* synthetic */ Ref.IntRef eLbhX59K;

            public MY3jR(VI3TfJlk vI3TfJlk, Ref.IntRef intRef) {
                this.aXYSYCVY = vI3TfJlk;
                this.eLbhX59K = intRef;
            }

            @Override // B7.RFQ3AA8
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
                if (bitmap != null) {
                    XbU7b xbU7b = XbU7b.this;
                    VI3TfJlk vI3TfJlk = this.aXYSYCVY;
                    Ref.IntRef intRef = this.eLbhX59K;
                    ImageView imageView = xbU7b.xINpNt2d;
                    Resources resources = xbU7b.xINpNt2d.getResources();
                    Context context = xbU7b.xINpNt2d.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    kvnq9ju.LNd998w lNd998wEszJ2B0a = kvnq9ju.N1vNRFSd.eszJ2B0a(resources, vI3TfJlk.jdF33N(bitmap, context, intRef.element));
                    lNd998wEszJ2B0a.ivfTYNl(true);
                    imageView.setImageDrawable(lNd998wEszJ2B0a);
                }
            }

            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
            }
        }
    }
}
