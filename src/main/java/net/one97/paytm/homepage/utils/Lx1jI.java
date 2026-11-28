package net.one97.paytm.homepage.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.Window;
import android.widget.TextView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.NetworkModule;
import com.paytm.network.utils.RedirectTrail;
import easypay.manager.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZTkvew3;
import net.one97.paytm.homepage.helper.H8UuVVi;
import net.one97.paytm.homepage.helper.ItX6BnZf;
import net.one97.paytm.homepage.helper.Jg4Z0Io9;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Page;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.FileUtils;
import net.one97.storefront.utils.HomeUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFInterface;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewmodel.HomeResponse;
import p497q7.SFMiYa;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Lx1jI {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final int eszJ2B0a;
    public final Lazy zDWsfFRp;
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final int osx7Pl0E = 8;
    public static final int dUI84 = 1001;
    public static final int oZ7qYn = 1002;
    public static final int rjljd6i = 1003;
    public static final int zPJpxWz = 1004;
    public static final int qLLw0g = HomeUtils.INSTANCE.getDATA_SOURCE_NETWORK();
    public static boolean q1ORKN = true;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class AAnYcst extends AbstractCoroutineContextElement implements QChIE25g {
        public AAnYcst(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            Objects.toString(th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class LNd998w extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Lx1jI.this.zPJpxWz(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes12.dex */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(Context context, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.$context, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Lx1jI.ivfTYNl.yxejkub(this.$context) + SFMiYa.USER_PROFILE_PIC_FILENAME;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.homepage.utils.Lx1jI$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes12.dex */
        public static final class C1635MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            final /* synthetic */ String $file;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1635MY3jR(String str, Context context, Continuation<? super C1635MY3jR> continuation) {
                super(2, continuation);
                this.$file = str;
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1635MY3jR(this.$file, this.$context, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(this.$file, options);
                int iMTWLV = p497q7.Lx1jI.mTWLV(36.0f, this.$context);
                options.inSampleSize = Lx1jI.ivfTYNl.aXYSYCVY(options, iMTWLV, iMTWLV);
                options.inJustDecodeBounds = false;
                return BitmapFactory.decodeFile(this.$file, options);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Bitmap> continuation) {
                return ((C1635MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Object oZ7qYn(MY3jR mY3jR, String str, Context context, UjGBKKw ujGBKKw, Continuation continuation, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                ujGBKKw = Q5YIo.aXYSYCVY();
            }
            return mY3jR.dUI84(str, context, ujGBKKw, continuation);
        }

        public static /* synthetic */ void osx7Pl0E(MY3jR mY3jR, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            mY3jR.ivfTYNl(str, z10);
        }

        public static /* synthetic */ String oyaOvpOs(MY3jR mY3jR, Context context, String str, String str2, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                str2 = "v1";
            }
            return mY3jR.rtsRj(context, str, str2);
        }

        public final int aXYSYCVY(BitmapFactory.Options options, int i10, int i11) {
            int i12 = options.outHeight;
            int i13 = options.outWidth;
            int i14 = 1;
            if (i12 <= i11 && i13 <= i10) {
                return 1;
            }
            int i15 = i12 / 2;
            int i16 = i13 / 2;
            while (i15 / i14 >= i11 && i16 / i14 >= i10) {
                i14 *= 2;
            }
            return i14;
        }

        public final boolean bsO5Vo() {
            return Lx1jI.q1ORKN;
        }

        public final boolean c1pvtY(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            return StringsKt.equals(ViewHolderFactory.TYPE_CAROUSEL_TICKER, view.getType(), false) || StringsKt.equals(ViewHolderFactory.TYPE_SMART_ICON_GRID, view.getType(), false) || StringsKt.equals(ViewHolderFactory.TYPE_SMART_ICON_INPUT_4XN, view.getType(), false) || StringsKt.equals(ViewHolderFactory.TYPE_SMART_ICON_SCROLL_4XN, view.getType(), false) || StringsKt.equals(ViewHolderFactory.TYPE_SMART_ICON_SCROLL_4XN_V2, view.getType(), false) || StringsKt.equals(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN, view.getType(), false) || StringsKt.equals(ViewHolderFactory.LAYOUT_SMART_CARD_4XN, view.getType(), false);
        }

        public final Object dUI84(String str, Context context, UjGBKKw ujGBKKw, Continuation continuation) {
            return kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, new C1635MY3jR(str, context, null), continuation);
        }

        public final void eImdmIyv(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            LogUtils.d("FloatingNav", msg);
        }

        public final byte[] eLbhX59K(Bitmap bitmap) throws Throwable {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            ByteArrayOutputStream byteArrayOutputStream = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream2);
                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                    try {
                        byteArrayOutputStream2.close();
                        return byteArray;
                    } catch (IOException e10) {
                        e10.getMessage();
                        return byteArray;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException e11) {
                            e11.getMessage();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        public final void eTQUrp(TextView textView, int i10) {
            Drawable background = textView != null ? textView.getBackground() : null;
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).setColor(i10);
            }
        }

        public final void ivfTYNl(String message, boolean z10) {
            String str;
            Intrinsics.checkNotNullParameter(message, "message");
            if (z10) {
                str = " Thread = " + Thread.currentThread().getName();
            } else {
                str = "";
            }
            LogUtils.d(Lx1jI.class.getSimpleName(), message + str);
        }

        public final String jAM6dcNA(String url, int i10) {
            Intrinsics.checkNotNullParameter(url, "url");
            if (Jg4Z0Io9.eszJ2B0a.pXVfQS()) {
                return "storefrontuitype_" + mTWLV(url) + "_" + n84TFkA9(i10) + "_darkMode";
            }
            return "storefrontuitype_" + mTWLV(url) + "_" + n84TFkA9(i10) + "_lightMode";
        }

        public final void mK94T(Context context, String key, String value) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            C6.AAnYcst.aXYSYCVY.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).wtGiK9b(key, value, false);
        }

        public final String mTWLV(String url) {
            Object objM429constructorimpl;
            Intrinsics.checkNotNullParameter(url, "url");
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(Uri.parse(url).getLastPathSegment());
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = "";
            }
            String str = (String) objM429constructorimpl;
            return str == null ? "" : str;
        }

        public final String n84TFkA9(int i10) {
            return String.valueOf(i10 != -1);
        }

        public final void nyeBEo(boolean z10) {
            Lx1jI.q1ORKN = z10;
        }

        public final int q1ORKN() {
            return Lx1jI.zPJpxWz;
        }

        public final int qLLw0g() {
            return Lx1jI.qLLw0g;
        }

        public final Object rJCQt16(Context context, Continuation continuation) {
            return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new AAnYcst(context, null), continuation);
        }

        public final int rjljd6i() {
            return Lx1jI.dUI84;
        }

        public final String rtsRj(Context context, String key, String defaultSFUiType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(defaultSFUiType, "defaultSFUiType");
            C6.AAnYcst aAnYcstDUI84 = C6.AAnYcst.aXYSYCVY.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH);
            aAnYcstDUI84.bsO5Vo(key, defaultSFUiType, false);
            return aAnYcstDUI84.bsO5Vo(key, defaultSFUiType, false);
        }

        public final boolean sMxPLer(HomeResponse homeResponse) {
            List<Page> page;
            return (homeResponse == null || (page = homeResponse.getPage()) == null || !(page.isEmpty() ^ true)) ? false : true;
        }

        public final String uTIfLNK0(Context context) {
            String strOZ7qYn;
            p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
            return (mY3jRAXYSYCVY == null || (strOZ7qYn = mY3jRAXYSYCVY.oZ7qYn(context, SFConstants.KEY_NEW_HOME_URL)) == null) ? "https://storefront.paytm.com/v2/h/paytm-homepage" : strOZ7qYn;
        }

        public final int uYRSwDm(Context context, float f10) {
            Intrinsics.checkNotNullParameter(context, "context");
            return (int) (f10 / (context.getResources().getDisplayMetrics().densityDpi / Constants.ACTION_NB_PREVIOUS_BTN_CLICKED));
        }

        public final String yxejkub(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return String.valueOf(context.getExternalFilesDir(null));
        }

        public final Bitmap zDWsfFRp(byte[] src) {
            Intrinsics.checkNotNullParameter(src, "src");
            return BitmapFactory.decodeByteArray(src, 0, src.length);
        }

        public final int zPJpxWz() {
            return Lx1jI.oZ7qYn;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            int label;
            final /* synthetic */ Lx1jI this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(Lx1jI lx1jI, Context context, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = lx1jI;
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.this$0, this.$context, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Lx1jI lx1jI = this.this$0;
                    Context context = this.$context;
                    this.label = 1;
                    if (lx1jI.rjljd6i(context, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            int label;
            final /* synthetic */ Lx1jI this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Lx1jI lx1jI, Context context, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = lx1jI;
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$context, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Lx1jI lx1jI = this.this$0;
                    Context context = this.$context;
                    this.label = 1;
                    if (lx1jI.zPJpxWz(context, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Context context, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = Lx1jI.this.new RFQ3AA8(this.$context, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                Objects.toString(Thread.currentThread());
                ZTkvew3[] zTkvew3Arr = {kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new MY3jR(Lx1jI.this, this.$context, null), 3, null), kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new AAnYcst(Lx1jI.this, this.$context, null), 3, null)};
                this.label = 1;
                if (kotlinx.coroutines.XbU7b.aXYSYCVY(zTkvew3Arr, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Lx1jI.this.d3penA(this.$context, "clearcachestatus", true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public Lx1jI(int i10, String url, String assetFileName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(assetFileName, "assetFileName");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = url;
        this.eLbhX59K = assetFileName;
        this.zDWsfFRp = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.homepage.utils.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Lx1jI.fk0tr(this.njNibPNp);
            }
        });
    }

    public static final String fk0tr(Lx1jI lx1jI) {
        return "storeFront" + lx1jI.mTWLV(lx1jI.aXYSYCVY, lx1jI.eszJ2B0a) + ".txt";
    }

    public static final void q1ORKN(String str, boolean z10) {
        ivfTYNl.ivfTYNl(str, z10);
    }

    public static final int yxejkub(Context context, float f10) {
        return ivfTYNl.uYRSwDm(context, f10);
    }

    public final void aNB31q(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        window.setSoftInputMode(16);
        android.view.View decorView = window.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(RedirectTrail.MAX_SERIALIZED_LEN);
        window.setStatusBarColor(0);
    }

    public final HomeResponse bsO5Vo(String str, Context context, boolean z10, SFContainer sFContainer) {
        Intrinsics.checkNotNullParameter(context, "context");
        MY3jR mY3jR = ivfTYNl;
        mY3jR.ivfTYNl("Trying to get response from Volley Cache ", true);
        if (str != null) {
            str = SFUtils.validateAndModifyUrlForHttp3$default(SFUtils.INSTANCE, str, null, null, null, 14, null);
        }
        HomeResponse storeFrontCacheResponse = sFContainer != null ? sFContainer.getStoreFrontCacheResponse(context, str) : null;
        mY3jR.ivfTYNl("volley cache parsing done, was it a successful parsing = " + (storeFrontCacheResponse != null), true);
        MY3jR.osx7Pl0E(mY3jR, "getNetworkCache: " + z10, false, 2, null);
        if (z10) {
            return storeFrontCacheResponse;
        }
        return null;
    }

    public final HomeResponse c1pvtY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Objects.toString(context);
        boolean zWtGiK9b = wtGiK9b(context);
        if (q1ORKN) {
            if (zWtGiK9b) {
                MY3jR.osx7Pl0E(ivfTYNl, "App upgrade session encountered in prewarming, skipping volley cache & local file as prewarming souces", false, 2, null);
            } else {
                HomeResponse homeResponseN84TFkA9 = n84TFkA9(rJCQt16(context), context, jAM6dcNA(context));
                Objects.toString(homeResponseN84TFkA9);
                MY3jR mY3jR = ivfTYNl;
                if (mY3jR.sMxPLer(homeResponseN84TFkA9)) {
                    if (homeResponseN84TFkA9 != null) {
                        homeResponseN84TFkA9.setDataSource(rjljd6i);
                    }
                    MY3jR.osx7Pl0E(mY3jR, "Prewarming catered from Volley Cache", false, 2, null);
                    return homeResponseN84TFkA9;
                }
                MY3jR.osx7Pl0E(mY3jR, "Volley Cache found no data or was corrupt data", false, 2, null);
                HomeResponse homeResponseCeTXybVl = ceTXybVl(context);
                if (mY3jR.sMxPLer(homeResponseCeTXybVl)) {
                    if (homeResponseCeTXybVl != null) {
                        homeResponseCeTXybVl.setDataSource(oZ7qYn);
                    }
                    MY3jR.osx7Pl0E(mY3jR, "Prewarming catered from cache found from Local File", false, 2, null);
                    return homeResponseCeTXybVl;
                }
                MY3jR.osx7Pl0E(mY3jR, "No local file found so Prewarming catered from Local Asset", false, 2, null);
            }
        }
        HomeResponse homeResponseEgsKh = egsKh(context, this.eLbhX59K);
        Objects.toString(homeResponseEgsKh);
        if (homeResponseEgsKh != null) {
            homeResponseEgsKh.setServerTime("XXXXX");
        }
        if (homeResponseEgsKh != null) {
            homeResponseEgsKh.setDataSource(dUI84);
        }
        return homeResponseEgsKh;
    }

    public final HomeResponse ceTXybVl(Context context) {
        ivfTYNl.ivfTYNl("Reading from local file response filename = " + oyaOvpOs(), true);
        return N1vNRFSd.eszJ2B0a.ivfTYNl(context, oyaOvpOs());
    }

    public final void d3penA(Context context, String key, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).eImdmIyv(key, z10, false);
    }

    public final int eImdmIyv(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (gA0EO(context)) {
            return rtsRj(context, "smstodaycount");
        }
        return 0;
    }

    public final String eTQUrp(Context context, String str) {
        return C6.AAnYcst.aXYSYCVY.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).bsO5Vo(str, "", false);
    }

    public final HomeResponse egsKh(Context context, String filename) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filename, "filename");
        ivfTYNl.ivfTYNl("Reading from file asset. fileName = " + filename, true);
        return (HomeResponse) FileUtils.readFromAsset(context, filename, HomeResponse.class);
    }

    public final void f4bPf(Context applicationContext, HomeResponse response) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(response, "response");
        ivfTYNl.ivfTYNl("Saving sanitized response in local file from API file name = " + oyaOvpOs() + " ", true);
        N1vNRFSd.eszJ2B0a.osx7Pl0E(applicationContext, response, oyaOvpOs(), "SFHomeVM-> onRenderComplete()");
    }

    public final void fIz14cTt(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        m7KrVcu(context, mK94T(context) + 1);
        sVizei(context, eImdmIyv(context) + 1);
    }

    public final boolean gA0EO(Context context) {
        return Intrinsics.areEqual(eTQUrp(context, "smstodaydate"), nyeBEo());
    }

    public final SFContainer jAM6dcNA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ItX6BnZf itX6BnZfYdGaB1bU = Jg4Z0Io9.eszJ2B0a.ydGaB1bU(this.eszJ2B0a);
        int i10 = this.eszJ2B0a;
        return ItX6BnZf.uYRSwDm(itX6BnZfYdGaB1bU, context, null, (i10 == -1 || i10 == 0) ? new MetaDetails("home") : null, 2, null);
    }

    public final boolean jdF33N(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Map<String, Object> parentProperties = item.getParentProperties();
        Object obj = parentProperties != null ? parentProperties.get(SFConstants.VIEW_PROPERTIES) : null;
        Properties properties = obj instanceof Properties ? (Properties) obj : null;
        String popupType = properties != null ? properties.getPopupType() : null;
        if (popupType == null) {
            popupType = "";
        }
        return StringsKt.equals(popupType, "sms-fraud", true);
    }

    public final void m7KrVcu(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        myMyVU(context, "smsglobalCount", i10);
    }

    public final int mK94T(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return rtsRj(context, "smsglobalCount");
    }

    public final String mTWLV(String str, int i10) {
        String strMTWLV = ivfTYNl.mTWLV(str);
        if (StringUtils.isEmpty(strMTWLV)) {
            return String.valueOf(i10);
        }
        if (Jg4Z0Io9.eszJ2B0a.pXVfQS()) {
            return strMTWLV + "-darkMode";
        }
        return strMTWLV + "-lightMode";
    }

    public final void myMyVU(Context context, String str, int i10) {
        C6.AAnYcst.aXYSYCVY.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).eTQUrp(str, i10, false);
    }

    public final HomeResponse n84TFkA9(String str, Context context, SFContainer sFContainer) {
        Intrinsics.checkNotNullParameter(context, "context");
        MY3jR mY3jR = ivfTYNl;
        mY3jR.ivfTYNl("Trying to get response from Volley Cache ", true);
        if (str != null) {
            str = SFUtils.validateAndModifyUrlForHttp3$default(SFUtils.INSTANCE, str, null, null, null, 14, null);
        }
        HomeResponse storeFrontCacheResponse = sFContainer != null ? sFContainer.getStoreFrontCacheResponse(context, str) : null;
        Objects.toString(storeFrontCacheResponse);
        mY3jR.ivfTYNl("volley cache parsing done, was it a successful parsing = " + (storeFrontCacheResponse != null), true);
        return storeFrontCacheResponse;
    }

    public final String nyeBEo() {
        String str = new SimpleDateFormat("MM/dd/yyyy", Locale.ENGLISH).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void oZ7qYn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY().plus(new AAnYcst(QChIE25g.mK94T))), null, null, new RFQ3AA8(context, null), 3, null);
    }

    public final String oyaOvpOs() {
        return (String) this.zDWsfFRp.getValue();
    }

    public final Object qLLw0g(Context context, Continuation continuation) {
        oyaOvpOs();
        N1vNRFSd.eszJ2B0a.eszJ2B0a(context, oyaOvpOs());
        return Unit.INSTANCE;
    }

    public final String rJCQt16(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.aXYSYCVY;
    }

    public final Object rjljd6i(Context context, Continuation continuation) {
        p502qd.N1vNRFSd n1vNRFSd = new p502qd.N1vNRFSd();
        if (p497q7.LNd998w.iQPti(context)) {
            String strOZ7qYn = p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(context, "home_banner_url");
            if (strOZ7qYn == null) {
                strOZ7qYn = "https://storefront.paytm.com/v2/h/flyout";
            }
            String str = new String[]{strOZ7qYn}[0];
            NetworkModule.clearCacheKey(context, str);
            n1vNRFSd.qLLw0g(str, context);
        } else {
            String strOZ7qYn2 = p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(context, "flyout_logout_url");
            if (strOZ7qYn2 == null) {
                strOZ7qYn2 = "https://storefront.paytm.com/v2/h/logout_flyout";
            }
            NetworkModule.clearCacheKey(context, strOZ7qYn2);
            n1vNRFSd.qLLw0g(strOZ7qYn2, context);
        }
        return Unit.INSTANCE;
    }

    public final int rtsRj(Context context, String str) {
        return C6.AAnYcst.aXYSYCVY.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).rJCQt16(str, 0, false);
    }

    public final HomeResponse sMxPLer(int i10) {
        if (i10 != -1 || Jg4Z0Io9.eszJ2B0a.pXVfQS()) {
            return null;
        }
        return HicDZW.aXYSYCVY();
    }

    public final void sVizei(Context context, int i10) {
        if (gA0EO(context)) {
            myMyVU(context, "smstodaycount", i10);
        } else {
            sgXstV(context, "smstodaydate", nyeBEo());
            myMyVU(context, "smstodaycount", 1);
        }
    }

    public final void sgXstV(Context context, String str, String str2) {
        C6.AAnYcst.aXYSYCVY.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).wtGiK9b(str, str2, false);
    }

    public final boolean uTIfLNK0(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).qLLw0g(key, true, false);
    }

    public final HomeResponse uYRSwDm(Context context, SFContainer sFContainer) {
        HomeResponse homeResponseEgsKh;
        Intrinsics.checkNotNullParameter(context, "context");
        MY3jR mY3jR = ivfTYNl;
        mY3jR.ivfTYNl("Interacting with various cache techniques on position = " + this.eszJ2B0a, true);
        if (q1ORKN) {
            homeResponseEgsKh = sMxPLer(this.eszJ2B0a);
            if (mY3jR.sMxPLer(homeResponseEgsKh)) {
                MY3jR.osx7Pl0E(mY3jR, "Cache found from Pre-heat data fragPos = " + this.eszJ2B0a, false, 2, null);
                return homeResponseEgsKh;
            }
            if (wtGiK9b(context)) {
                MY3jR.osx7Pl0E(mY3jR, "Skipping Volley Cache & File Read as appUpgradeSession enocuntered", false, 2, null);
            } else {
                MY3jR.osx7Pl0E(mY3jR, "Cache Not found from Pre-heat data fragPos = " + this.eszJ2B0a, false, 2, null);
                HomeResponse homeResponseN84TFkA9 = n84TFkA9(rJCQt16(context), context, sFContainer);
                if (mY3jR.sMxPLer(homeResponseN84TFkA9)) {
                    if (homeResponseN84TFkA9 != null) {
                        homeResponseN84TFkA9.setDataSource(rjljd6i);
                    }
                    MY3jR.osx7Pl0E(mY3jR, "Cache found from Volley Cache fragPos = " + this.eszJ2B0a, false, 2, null);
                    return homeResponseN84TFkA9;
                }
                MY3jR.osx7Pl0E(mY3jR, "Volley Cache found no data fragPos = " + this.eszJ2B0a, false, 2, null);
                homeResponseEgsKh = ceTXybVl(context);
                if (mY3jR.sMxPLer(homeResponseEgsKh)) {
                    if (homeResponseEgsKh != null) {
                        homeResponseEgsKh.setDataSource(oZ7qYn);
                    }
                    MY3jR.osx7Pl0E(mY3jR, "Cache found from Local File fragPos = " + this.eszJ2B0a, false, 2, null);
                    return homeResponseEgsKh;
                }
                MY3jR.osx7Pl0E(mY3jR, "No data in Local File", false, 2, null);
            }
        } else {
            homeResponseEgsKh = null;
        }
        if (this.eLbhX59K.length() > 0) {
            homeResponseEgsKh = egsKh(context, this.eLbhX59K);
        }
        if (!mY3jR.sMxPLer(homeResponseEgsKh)) {
            MY3jR.osx7Pl0E(mY3jR, "RED ALERT !! No cache data available fragPos = " + this.eszJ2B0a + " ", false, 2, null);
            return null;
        }
        if (homeResponseEgsKh != null) {
            homeResponseEgsKh.setDataSource(dUI84);
        }
        if (homeResponseEgsKh != null) {
            homeResponseEgsKh.setServerTime("XXXXX");
        }
        MY3jR.osx7Pl0E(mY3jR, "Cache found from Asset " + this.eszJ2B0a, false, 2, null);
        return homeResponseEgsKh;
    }

    public final boolean wtGiK9b(Context context) {
        boolean z10;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            z10 = !N1vNRFSd.zDWsfFRp(N1vNRFSd.eszJ2B0a, context, null, oyaOvpOs(), 2, null).exists();
        } catch (Exception unused) {
            z10 = false;
        }
        MY3jR.osx7Pl0E(ivfTYNl, "upgrade session result = " + z10, false, 2, null);
        return z10;
    }

    public final void ydGaB1bU(H8UuVVi h8UuVVi, boolean z10) {
        HicDZW.zDWsfFRp(h8UuVVi, z10);
    }

    public final void z3luKc(String uniqueOrderID) {
        Intrinsics.checkNotNullParameter(uniqueOrderID, "uniqueOrderID");
        SFInterface.INSTANCE.notifySuccessTransaction(uniqueOrderID);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zPJpxWz(Context context, Continuation continuation) {
        LNd998w lNd998w;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object obj = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            String strOZ7qYn = p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(context, SFConstants.KEY_NEW_HOME_URL);
            if (strOZ7qYn == null) {
                strOZ7qYn = "https://storefront.paytm.com/v2/h/paytm-homepage";
            }
            NetworkModule.clearCacheKey(context, strOZ7qYn);
            lNd998w.label = 1;
            if (qLLw0g(context, lNd998w) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        net.one97.paytm.homepage.utils.MY3jR.eLbhX59K().osx7Pl0E(null);
        return Unit.INSTANCE;
    }
}
