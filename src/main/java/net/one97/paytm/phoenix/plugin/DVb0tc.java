package net.one97.paytm.phoenix.plugin;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.provider.MediaStore;
import android.util.Base64;
import android.webkit.URLUtil;
import androidx.fragment.app.FragmentActivity;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.net.URL;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.AlertDialogDetails;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class DVb0tc extends net.one97.paytm.phoenix.core.AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ H5Event $event;
        final /* synthetic */ URL $urlImage;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.phoenix.plugin.DVb0tc$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1832MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ H5Event $event;
            int label;
            final /* synthetic */ DVb0tc this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1832MY3jR(Bitmap bitmap, DVb0tc dVb0tc, H5Event h5Event, Continuation<? super C1832MY3jR> continuation) {
                super(2, continuation);
                this.$bitmap = bitmap;
                this.this$0 = dVb0tc;
                this.$event = h5Event;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1832MY3jR(this.$bitmap, this.this$0, this.$event, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws JSONException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Bitmap bitmap = this.$bitmap;
                if (bitmap == null) {
                    this.this$0.sendError(this.$event, Fi.AAnYcst.UNKNOWN_ERROR, "bitmap downloading failed");
                } else {
                    this.this$0.n84TFkA9(bitmap, this.$event);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1832MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(URL url, H5Event h5Event, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$urlImage = url;
            this.$event = h5Event;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DVb0tc.this.new MY3jR(this.$urlImage, this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Bitmap bitmapEImdmIyv = DVb0tc.this.eImdmIyv(this.$urlImage);
                kotlinx.coroutines.MNBnd mNBndELbhX59K = kotlinx.coroutines.Q5YIo.eLbhX59K();
                C1832MY3jR c1832MY3jR = new C1832MY3jR(bitmapEImdmIyv, DVb0tc.this, this.$event, null);
                this.label = 1;
                if (kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, c1832MY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public DVb0tc() {
        super("saveImage");
    }

    public static final Unit c1pvtY(DVb0tc dVb0tc, H5Event h5Event) throws JSONException {
        Resources resources;
        String string;
        FragmentActivity containerActivity = dVb0tc.getContainerActivity();
        if (containerActivity != null && (resources = containerActivity.getResources()) != null && (string = resources.getString(net.one97.paytm.phoenix.XR9Xco.ph5_image_save_operation_cancelled)) != null) {
            dVb0tc.sendCustomErrorMessageWithErrorMessageKey(h5Event, Fi.AAnYcst.FORBIDDEN, string);
        }
        return Unit.INSTANCE;
    }

    public static final Unit sMxPLer(DVb0tc dVb0tc, String str, H5Event h5Event) {
        dVb0tc.oyaOvpOs(str, h5Event);
        return Unit.INSTANCE;
    }

    public final boolean bsO5Vo(final String str, final H5Event h5Event) {
        Resources resources;
        String string;
        Resources resources2;
        String string2;
        Resources resources3;
        String string3;
        net.one97.paytm.phoenix.domainLayer.MY3jR phoenixContainerMediator = getPhoenixContainerMediator();
        if (phoenixContainerMediator == null) {
            return true;
        }
        FragmentActivity containerActivity = getContainerActivity();
        String str2 = (containerActivity == null || (resources3 = containerActivity.getResources()) == null || (string3 = resources3.getString(net.one97.paytm.phoenix.XR9Xco.ph5_save_image_to_photos)) == null) ? "" : string3;
        FragmentActivity containerActivity2 = getContainerActivity();
        String str3 = (containerActivity2 == null || (resources2 = containerActivity2.getResources()) == null || (string2 = resources2.getString(net.one97.paytm.phoenix.XR9Xco.f3991ok)) == null) ? "" : string2;
        FragmentActivity containerActivity3 = getContainerActivity();
        phoenixContainerMediator.z3luKc(new AlertDialogDetails(null, str2, str3, (containerActivity3 == null || (resources = containerActivity3.getResources()) == null || (string = resources.getString(net.one97.paytm.phoenix.XR9Xco.cancel)) == null) ? "" : string, false, false, new Function0() { // from class: net.one97.paytm.phoenix.plugin.JjvEnYw
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DVb0tc.sMxPLer(this.njNibPNp, str, h5Event);
            }
        }, true, new Function0() { // from class: net.one97.paytm.phoenix.plugin.BB13E1gA
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DVb0tc.c1pvtY(this.njNibPNp, h5Event);
            }
        }, null, 561, null));
        return true;
    }

    public final Bitmap eImdmIyv(URL url) {
        try {
            return BitmapFactory.decodeStream(FirebasePerfUrlConnection.openStream(url));
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        JSONObject params = event.getParams();
        String strOptString = params != null ? params.optString(p497q7.SFMiYa.SOURCE_PARAM) : null;
        boolean zOptBoolean = params != null ? params.optBoolean("showActionSheet") : false;
        boolean zRtsRj = rtsRj(strOptString, event);
        if (strOptString == null || strOptString.length() == 0) {
            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, event, Fi.AAnYcst.INVALID_PARAM, null, 4, null);
            return false;
        }
        if (zRtsRj) {
            return true;
        }
        if (URLUtil.isValidUrl(strOptString)) {
            return zOptBoolean ? bsO5Vo(strOptString, event) : oyaOvpOs(strOptString, event);
        }
        net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, event, Fi.AAnYcst.INVALID_PARAM, null, 4, null);
        return false;
    }

    public final void n84TFkA9(Bitmap bitmap, H5Event h5Event) throws JSONException {
        FragmentActivity containerActivity = getContainerActivity();
        MediaStore.Images.Media.insertImage(containerActivity != null ? containerActivity.getContentResolver() : null, bitmap, "", "");
        addDataInResult("success", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, true, 2, null);
    }

    public final boolean oyaOvpOs(String str, H5Event h5Event) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new MY3jR(new URL(str), h5Event, null), 3, null);
        return true;
    }

    public final boolean rtsRj(String str, H5Event h5Event) {
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
            Intrinsics.checkNotNull(bitmapDecodeByteArray);
            n84TFkA9(bitmapDecodeByteArray, h5Event);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
