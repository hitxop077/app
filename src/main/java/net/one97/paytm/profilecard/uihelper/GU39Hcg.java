package net.one97.paytm.profilecard.uihelper;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Environment;
import android.widget.ImageView;
import android.widget.TextView;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import java.util.Objects;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import net.one97.paytm.landingpage.databinding.ProfileContainerLayoutBinding;
import net.one97.paytm.landingpage.databinding.ProfileContainerLayoutShareBinding;
import net.one97.paytm.profilecard.viewmodel.ProfileCardViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class GU39Hcg {
    public final Context aXYSYCVY;
    public final ProfileCardViewModel eLbhX59K;
    public final ProfileContainerLayoutBinding eszJ2B0a;
    public ProfileContainerLayoutShareBinding ivfTYNl;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isShare;
        final /* synthetic */ String $name;
        final /* synthetic */ Function0<Unit> $onImageReady;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            boolean Z$0;
            int label;
            final /* synthetic */ GU39Hcg this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(GU39Hcg gU39Hcg, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = gU39Hcg;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z10;
                Bitmap bitmap;
                boolean z11;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 == 1) {
                        z11 = this.Z$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z10 = this.Z$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    bitmap = (Bitmap) obj;
                    Objects.toString(bitmap);
                    return new Pair(Boxing.boxBoolean(z10), bitmap);
                }
                ResultKt.throwOnFailure(obj);
                boolean zAJzbOa5L = p497q7.Lx1jI.aJzbOa5L(this.this$0.aXYSYCVY);
                if (!zAJzbOa5L && StringsKt.equals(Environment.getExternalStorageState(), "mounted", true)) {
                    net.one97.paytm.homepage.utils.Lx1jI.MY3jR mY3jR = net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl;
                    Context context = this.this$0.aXYSYCVY;
                    this.Z$0 = zAJzbOa5L;
                    this.label = 1;
                    Object objRJCQt16 = mY3jR.rJCQt16(context, this);
                    if (objRJCQt16 != coroutine_suspended) {
                        z11 = zAJzbOa5L;
                        obj = objRJCQt16;
                    }
                    return coroutine_suspended;
                }
                z10 = zAJzbOa5L;
                bitmap = null;
                Objects.toString(bitmap);
                return new Pair(Boxing.boxBoolean(z10), bitmap);
                net.one97.paytm.homepage.utils.Lx1jI.MY3jR mY3jR2 = net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl;
                Context context2 = this.this$0.aXYSYCVY;
                this.Z$0 = z11;
                this.label = 2;
                obj = net.one97.paytm.homepage.utils.Lx1jI.MY3jR.oZ7qYn(mY3jR2, (String) obj, context2, null, this, 4, null);
                if (obj != coroutine_suspended) {
                    z10 = z11;
                    bitmap = (Bitmap) obj;
                    Objects.toString(bitmap);
                    return new Pair(Boxing.boxBoolean(z10), bitmap);
                }
                return coroutine_suspended;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Pair<Boolean, Bitmap>> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(boolean z10, String str, Function0<Unit> function0, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$isShare = z10;
            this.$name = str;
            this.$onImageReady = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new AAnYcst(this.$isShare, this.$name, this.$onImageReady, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException(lLImZ.ddwalrSxR);
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
                    MY3jR mY3jR = new MY3jR(GU39Hcg.this, null);
                    this.label = 1;
                    obj = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, mY3jR, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                Pair pair = (Pair) obj;
                boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
                Bitmap bitmap = (Bitmap) pair.component2();
                Objects.toString(bitmap);
                if (zBooleanValue || bitmap == null) {
                    GU39Hcg.this.q1ORKN(this.$isShare, this.$name, this.$onImageReady);
                } else {
                    GU39Hcg.this.qLLw0g(bitmap, this.$isShare, this.$name, this.$onImageReady);
                }
            } catch (Exception e10) {
                e10.getMessage();
                GU39Hcg.this.mTWLV(this.$isShare, this.$name);
                Function0<Unit> function0 = this.$onImageReady;
                if (function0 != null) {
                    function0.invoke();
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements B7.RFQ3AA8 {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ Function1 ivfTYNl;
        public final /* synthetic */ Function0 zDWsfFRp;

        public MY3jR(boolean z10, String str, Function0 function0, Function1 function1) {
            this.aXYSYCVY = z10;
            this.eLbhX59K = str;
            this.zDWsfFRp = function0;
            this.ivfTYNl = function1;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            GU39Hcg.this.osx7Pl0E(this.aXYSYCVY, bitmap, this.eLbhX59K);
            Function1 function1 = this.ivfTYNl;
            if (function1 != null) {
                function1.invoke(bitmap);
            }
            Function0 function0 = this.zDWsfFRp;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            GU39Hcg.this.mTWLV(this.aXYSYCVY, this.eLbhX59K);
            Function0 function0 = this.zDWsfFRp;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public GU39Hcg(ProfileContainerLayoutBinding binding, Context context, ProfileCardViewModel viewModel, String storefrontUiType) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        this.eszJ2B0a = binding;
        this.aXYSYCVY = context;
        this.eLbhX59K = viewModel;
        this.zDWsfFRp = storefrontUiType;
    }

    public static /* synthetic */ B7.RFQ3AA8 rjljd6i(GU39Hcg gU39Hcg, boolean z10, String str, Function0 function0, Function1 function1, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            function1 = null;
        }
        return gU39Hcg.oZ7qYn(z10, str, function0, function1);
    }

    public static final Unit uTIfLNK0(GU39Hcg gU39Hcg, String str, Bitmap bitmap) {
        ProfileCardViewModel profileCardViewModel = gU39Hcg.eLbhX59K;
        Intrinsics.checkNotNull(str);
        profileCardViewModel.mdZSo(str);
        return Unit.INSTANCE;
    }

    public final void dUI84(ProfileContainerLayoutShareBinding shareCardBinding) {
        Intrinsics.checkNotNullParameter(shareCardBinding, "shareCardBinding");
        this.ivfTYNl = shareCardBinding;
    }

    public final void jAM6dcNA(String str) {
        ImageView imageView;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        String strYxejkub = yxejkub(str);
        if (strYxejkub == null) {
            ProfileContainerLayoutShareBinding profileContainerLayoutShareBinding = this.ivfTYNl;
            if (profileContainerLayoutShareBinding != null && (textView = profileContainerLayoutShareBinding.icUserNameImgCard) != null) {
                textView.setVisibility(8);
            }
            ProfileContainerLayoutShareBinding profileContainerLayoutShareBinding2 = this.ivfTYNl;
            if (profileContainerLayoutShareBinding2 == null || (imageView = profileContainerLayoutShareBinding2.ivLeftNaviCard) == null) {
                return;
            }
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this.aXYSYCVY, zPJpxWz()));
            return;
        }
        ProfileContainerLayoutShareBinding profileContainerLayoutShareBinding3 = this.ivfTYNl;
        if (profileContainerLayoutShareBinding3 != null && (textView5 = profileContainerLayoutShareBinding3.icUserNameImgCard) != null) {
            textView5.setText(strYxejkub);
        }
        ProfileContainerLayoutShareBinding profileContainerLayoutShareBinding4 = this.ivfTYNl;
        if (profileContainerLayoutShareBinding4 != null && (textView4 = profileContainerLayoutShareBinding4.icUserNameImgCard) != null) {
            textView4.setVisibility(0);
        }
        Pair pairZDWsfFRp = Yc.W7Cnq5.zDWsfFRp(strYxejkub);
        ProfileContainerLayoutShareBinding profileContainerLayoutShareBinding5 = this.ivfTYNl;
        if (profileContainerLayoutShareBinding5 != null && (textView3 = profileContainerLayoutShareBinding5.icUserNameImgCard) != null) {
            net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl.eTQUrp(textView3, ((Number) pairZDWsfFRp.getFirst()).intValue());
        }
        ProfileContainerLayoutShareBinding profileContainerLayoutShareBinding6 = this.ivfTYNl;
        if (profileContainerLayoutShareBinding6 == null || (textView2 = profileContainerLayoutShareBinding6.icUserNameImgCard) == null) {
            return;
        }
        textView2.setTextColor(((Number) pairZDWsfFRp.getSecond()).intValue());
    }

    public final void mTWLV(boolean z10, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (z10) {
            jAM6dcNA(name);
        } else {
            rJCQt16(name);
        }
    }

    public final B7.RFQ3AA8 oZ7qYn(boolean z10, String str, Function0 function0, Function1 function1) {
        return new MY3jR(z10, str, function0, function1);
    }

    public final void osx7Pl0E(boolean z10, Bitmap bitmap, String str) {
        TextView textView;
        ImageView imageView;
        if (!z10) {
            if (bitmap == null) {
                rJCQt16(str);
                return;
            } else {
                this.eszJ2B0a.ivLeftNavi.setImageBitmap(bitmap);
                this.eszJ2B0a.icUserNameImg.setVisibility(8);
                return;
            }
        }
        if (bitmap == null) {
            jAM6dcNA(str);
            return;
        }
        ProfileContainerLayoutShareBinding profileContainerLayoutShareBinding = this.ivfTYNl;
        if (profileContainerLayoutShareBinding != null && (imageView = profileContainerLayoutShareBinding.ivLeftNaviCard) != null) {
            imageView.setImageBitmap(bitmap);
        }
        ProfileContainerLayoutShareBinding profileContainerLayoutShareBinding2 = this.ivfTYNl;
        if (profileContainerLayoutShareBinding2 == null || (textView = profileContainerLayoutShareBinding2.icUserNameImgCard) == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public final void q1ORKN(boolean z10, String str, Function0 function0) {
        final String strK3b39g5 = p497q7.Lx1jI.k3b39g5(this.aXYSYCVY);
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.aXYSYCVY), strK3b39g5, null, 2, null).aB0u11(j7p73.W7Cnq5.aXYSYCVY(this.aXYSYCVY.getResources(), zPJpxWz(), null)).oZ7qYn().aXYSYCVY(), null, oZ7qYn(z10, str, function0, new Function1() { // from class: net.one97.paytm.profilecard.uihelper.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.uTIfLNK0(this.njNibPNp, strK3b39g5, (Bitmap) obj);
            }
        }), 1, null);
    }

    public final void qLLw0g(Bitmap bitmap, boolean z10, String str, Function0 function0) {
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.aXYSYCVY), bitmap, null, 2, null).oZ7qYn().aXYSYCVY(), null, rjljd6i(this, z10, str, function0, null, 8, null), 1, null);
    }

    public final void rJCQt16(String str) {
        String strYxejkub = yxejkub(str);
        if (strYxejkub == null) {
            this.eszJ2B0a.icUserNameImg.setVisibility(8);
            this.eszJ2B0a.ivLeftNavi.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this.aXYSYCVY, zPJpxWz()));
            return;
        }
        this.eszJ2B0a.icUserNameImg.setText(strYxejkub);
        this.eszJ2B0a.icUserNameImg.setVisibility(0);
        Pair pairZDWsfFRp = Yc.W7Cnq5.zDWsfFRp(strYxejkub);
        net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl.eTQUrp(this.eszJ2B0a.icUserNameImg, ((Number) pairZDWsfFRp.getFirst()).intValue());
        this.eszJ2B0a.icUserNameImg.setTextColor(((Number) pairZDWsfFRp.getSecond()).intValue());
    }

    public final void uYRSwDm(String name, boolean z10, Function0 function0, androidx.lifecycle.O5Z56VT6 lifecycleScope) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(lifecycleScope, null, null, new AAnYcst(z10, name, function0, null), 3, null);
    }

    public final String yxejkub(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return p497q7.Lx1jI.yeAakhkZ(str);
    }

    public final int zPJpxWz() {
        return p502qd.N1vNRFSd.eszJ2B0a.eszJ2B0a() ? p229he.XbU7b.home_profile_default_dark : p229he.XbU7b.home_profile_default;
    }
}
