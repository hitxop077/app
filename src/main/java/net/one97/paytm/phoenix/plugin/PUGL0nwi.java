package net.one97.paytm.phoenix.plugin;

import android.content.ContentResolver;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PUGL0nwi extends net.one97.paytm.phoenix.core.AAnYcst {
    public final kotlinx.coroutines.QLaNltKD gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Object $arg;
        final /* synthetic */ H5Event $event;
        int label;
        final /* synthetic */ PUGL0nwi this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Object obj, PUGL0nwi pUGL0nwi, H5Event h5Event, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$arg = obj;
            this.this$0 = pUGL0nwi;
            this.$event = h5Event;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$arg, this.this$0, this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.$arg;
                if ((obj2 instanceof ArrayList) && (CollectionsKt.first((List) obj2) instanceof Uri)) {
                    PUGL0nwi pUGL0nwi = this.this$0;
                    ArrayList arrayList = (ArrayList) this.$arg;
                    H5Event h5Event = this.$event;
                    this.label = 1;
                    if (pUGL0nwi.z3luKc(arrayList, h5Event, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (Intrinsics.areEqual(this.$arg, Boxing.boxBoolean(false))) {
                    this.this$0.sendError(this.$event, Fi.AAnYcst.UNKNOWN_ERROR, "action cancelled!");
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ ContentResolver $contentResolver;
        final /* synthetic */ H5Event $event;
        final /* synthetic */ JSONArray $extensionsAllowed;
        final /* synthetic */ long $maxLengthPerFile;
        final /* synthetic */ Uri $uri;
        int label;
        final /* synthetic */ PUGL0nwi this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Uri uri, ContentResolver contentResolver, JSONArray jSONArray, PUGL0nwi pUGL0nwi, H5Event h5Event, long j10, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$contentResolver = contentResolver;
            this.$extensionsAllowed = jSONArray;
            this.this$0 = pUGL0nwi;
            this.$event = h5Event;
            this.$maxLengthPerFile = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$uri, this.$contentResolver, this.$extensionsAllowed, this.this$0, this.$event, this.$maxLengthPerFile, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.phoenix.util.Kuh1mAB7 kuh1mAB7 = new net.one97.paytm.phoenix.util.Kuh1mAB7(this.$uri, this.$contentResolver);
            String strELbhX59K = kuh1mAB7.eLbhX59K();
            if (strELbhX59K != null && this.$extensionsAllowed != null && !StringsKt.isBlank(strELbhX59K)) {
                String string = this.$extensionsAllowed.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (!StringsKt.contains$default((CharSequence) string, (CharSequence) strELbhX59K, false, 2, (Object) null)) {
                    this.this$0.egsKh(this.$event, 3, "Extension not supported");
                    return null;
                }
            }
            Long lIvfTYNl = kuh1mAB7.ivfTYNl();
            long jLongValue = lIvfTYNl != null ? lIvfTYNl.longValue() : Long.MIN_VALUE;
            if (jLongValue <= 0) {
                this.this$0.egsKh(this.$event, 4, "Can't read this file");
                return null;
            }
            if (jLongValue > this.$maxLengthPerFile) {
                this.this$0.egsKh(this.$event, 2, "File max size limit exceeded");
                return null;
            }
            try {
                String strEszJ2B0a = kuh1mAB7.eszJ2B0a();
                if (strEszJ2B0a == null || strEszJ2B0a.length() == 0) {
                    this.this$0.sendError(this.$event, Fi.AAnYcst.UNKNOWN_ERROR, "Error!");
                    return null;
                }
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put(HawkEyeUtils.FILE_NAME, kuh1mAB7.zDWsfFRp());
                jSONObject.put("fileType", strELbhX59K);
                jSONObject.put("fileSize", jLongValue);
                jSONObject2.put("base64", strEszJ2B0a);
                jSONObject2.put("meta", jSONObject);
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixURIUtil", "object : " + jSONObject2);
                return jSONObject2;
            } catch (Exception e10) {
                this.this$0.egsKh(this.$event, 4, "Can't read this file");
                net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
                String localizedMessage = e10.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "error!";
                }
                ycaGN.eszJ2B0a("PhoenixURIUtil", localizedMessage);
                PUGL0nwi pUGL0nwi = this.this$0;
                String strEImdmIyv = pUGL0nwi.eImdmIyv();
                String simpleName = e10.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                String message = e10.getMessage();
                if (message == null) {
                    message = "";
                }
                PUGL0nwi.nyeBEo(pUGL0nwi, strEImdmIyv, simpleName, message, this.$event, null, 16, null);
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super JSONObject> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PUGL0nwi.this.z3luKc(null, null, this);
        }
    }

    public PUGL0nwi() {
        super("paytmOpenGallery", "paytmShareText", "paytmShareTextAndImage", "paytmCaptureImageFromCamera", "paytmPickFile", "openInBrowser");
        this.njNibPNp = "paytmCaptureImageFromCameraLogger";
        this.vo5p9AUA = "paytmPickFile_Base64Encoding_10.10.0";
        this.gmzPK = kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY().plus(kotlinx.coroutines.S104V.aXYSYCVY(null, 1, null)));
    }

    public static final void c1pvtY(PUGL0nwi pUGL0nwi, H5Event h5Event, Observable observable, Object obj) {
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableQ1ORKN;
        pUGL0nwi.mK94T(h5Event, obj);
        Pi.MY3jR archServiceProviderImpl = pUGL0nwi.getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableQ1ORKN = aAnYcstOZ7qYn.q1ORKN()) == null) {
            return;
        }
        observableQ1ORKN.deleteObservers();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 2211. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void jdF33N(net.one97.paytm.phoenix.plugin.PUGL0nwi r9, net.one97.paytm.phoenix.api.H5Event r10, java.util.Observable r11, java.lang.Object r12) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.plugin.PUGL0nwi.jdF33N(net.one97.paytm.phoenix.plugin.PUGL0nwi, net.one97.paytm.phoenix.api.H5Event, java.util.Observable, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v16, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v20, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v24, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v29, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r12v7, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r13v12, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v15, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v4, types: [T, java.lang.String] */
    public static final void n84TFkA9(PUGL0nwi pUGL0nwi, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4, Ref.ObjectRef objectRef5, H5Event h5Event, Ref.ObjectRef objectRef6, FragmentActivity fragmentActivity, Observable observable, Object obj) throws JSONException {
        H5Event h5Event2;
        Exception exc;
        Pi.MY3jR archServiceProviderImpl;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableQ1ORKN;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            try {
                try {
                    if (Build.VERSION.SDK_INT > 29) {
                        Uri uri = (Uri) objectRef.element;
                        if (uri != null) {
                            objectRef6.element = net.one97.paytm.phoenix.util.NUIvmoc.eLbhX59K(fragmentActivity, uri, p497q7.SFMiYa.REQUEST_CODE_SEND_FEEDBACK, p497q7.SFMiYa.REQUEST_CODE_SEND_FEEDBACK);
                        }
                    } else {
                        T t10 = objectRef2.element;
                        if (((File) t10) != null) {
                            objectRef6.element = net.one97.paytm.phoenix.util.NUIvmoc.aXYSYCVY((File) t10, p497q7.SFMiYa.REQUEST_CODE_SEND_FEEDBACK, p497q7.SFMiYa.REQUEST_CODE_SEND_FEEDBACK);
                        }
                    }
                    objectRef3.element = objectRef3.element + "bitmap retrieved -> ";
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    Bitmap bitmap = (Bitmap) objectRef6.element;
                    if (bitmap != null) {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 75, byteArrayOutputStream);
                    }
                    objectRef3.element = objectRef3.element + "bitmap?.compress done -> ";
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    objectRef3.element = objectRef3.element + "it.toByteArray done -> ";
                    String strEncodeToString = Base64.encodeToString(byteArray, 0);
                    Intrinsics.checkNotNull(strEncodeToString);
                    pUGL0nwi.addDataInResult("base64", strEncodeToString);
                    long length = byteArray.length;
                    objectRef3.element = objectRef3.element + "size: " + length + " -> ";
                    if (StringsKt.isBlank(strEncodeToString) || ((int) length) == 0) {
                        objectRef3.element = objectRef3.element + "final Base64 is empty or size 0 -> ";
                        h5Event2 = h5Event;
                        try {
                            pUGL0nwi.eTQUrp(pUGL0nwi.njNibPNp, "final Base64 is empty or size 0", "final data is " + strEncodeToString + " " + length, h5Event2, (String) objectRef3.element);
                        } catch (Exception e10) {
                            e = e10;
                            exc = e;
                            net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
                            ycaGN.aXYSYCVY("PhoenixExternalIntentPlugin", String.valueOf(exc.getMessage()));
                            pUGL0nwi.sendError(h5Event2, Fi.AAnYcst.UNKNOWN_ERROR, "Error!");
                            ycaGN.aXYSYCVY("bridgeJourney", (String) objectRef3.element);
                            objectRef3.element = objectRef3.element + "catch block4 " + exc.getMessage() + " -> ";
                            pUGL0nwi.eTQUrp(pUGL0nwi.njNibPNp, "Exception after getting success result arg == true", exc.getMessage(), h5Event2, (String) objectRef3.element);
                            archServiceProviderImpl = pUGL0nwi.getArchServiceProviderImpl();
                            if (archServiceProviderImpl != null) {
                                return;
                            } else {
                                return;
                            }
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(p497q7.SFMiYa.KEY_CONTACT_IMAGENAME, objectRef4.element);
                    jSONObject.put("imageType", objectRef5.element);
                    jSONObject.put("imageSize", length);
                    pUGL0nwi.addDataInResult("meta", jSONObject);
                    objectRef3.element = objectRef3.element + "metadata -> " + jSONObject;
                    try {
                        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(pUGL0nwi, h5Event, null, false, 6, null);
                        h5Event2 = h5Event;
                        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("bridgeJourney", (String) objectRef3.element);
                    } catch (Exception e11) {
                        e = e11;
                        h5Event2 = h5Event;
                        exc = e;
                        net.one97.paytm.phoenix.util.YcaGN ycaGN2 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
                        ycaGN2.aXYSYCVY("PhoenixExternalIntentPlugin", String.valueOf(exc.getMessage()));
                        pUGL0nwi.sendError(h5Event2, Fi.AAnYcst.UNKNOWN_ERROR, "Error!");
                        ycaGN2.aXYSYCVY("bridgeJourney", (String) objectRef3.element);
                        objectRef3.element = objectRef3.element + "catch block4 " + exc.getMessage() + " -> ";
                        pUGL0nwi.eTQUrp(pUGL0nwi.njNibPNp, "Exception after getting success result arg == true", exc.getMessage(), h5Event2, (String) objectRef3.element);
                    }
                } catch (Exception e12) {
                    exc = e12;
                    h5Event2 = h5Event;
                    net.one97.paytm.phoenix.util.YcaGN ycaGN3 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
                    ycaGN3.aXYSYCVY("PhoenixExternalIntentPlugin", String.valueOf(exc.getMessage()));
                    pUGL0nwi.sendError(h5Event2, Fi.AAnYcst.UNKNOWN_ERROR, "Error!");
                    ycaGN3.aXYSYCVY("bridgeJourney", (String) objectRef3.element);
                    objectRef3.element = objectRef3.element + "catch block4 " + exc.getMessage() + " -> ";
                    pUGL0nwi.eTQUrp(pUGL0nwi.njNibPNp, "Exception after getting success result arg == true", exc.getMessage(), h5Event2, (String) objectRef3.element);
                }
            } catch (Exception e13) {
                e = e13;
                h5Event2 = h5Event;
            }
        } else {
            pUGL0nwi.sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "action cancelled!");
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("bridgeJourney", (String) objectRef3.element);
        }
        archServiceProviderImpl = pUGL0nwi.getArchServiceProviderImpl();
        if (archServiceProviderImpl != null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableQ1ORKN = aAnYcstOZ7qYn.q1ORKN()) == null) {
            return;
        }
        observableQ1ORKN.deleteObservers();
    }

    public static /* synthetic */ void nyeBEo(PUGL0nwi pUGL0nwi, String str, String str2, String str3, H5Event h5Event, String str4, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            str4 = "";
        }
        pUGL0nwi.eTQUrp(str, str2, str3, h5Event, str4);
    }

    public final Object bsO5Vo(Uri uri, ContentResolver contentResolver, H5Event h5Event, long j10, JSONArray jSONArray, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.gmzPK.getCoroutineContext(), new MY3jR(uri, contentResolver, jSONArray, this, h5Event, j10, null), continuation);
    }

    public final boolean ceTXybVl(H5Event h5Event) throws JSONException {
        FragmentActivity containerActivity;
        JSONObject params = h5Event.getParams();
        if (params == null) {
            params = new JSONObject();
        }
        String strOptString = params.optString("subject");
        String strOptString2 = params.optString("text");
        String strOptString3 = params.optString("title");
        String strOptString4 = params.optString("image");
        if (StringsKt.equals(strOptString4, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, true)) {
            strOptString4 = "";
        }
        if (Build.VERSION.SDK_INT < 29 && strOptString4 != null && !StringsKt.isBlank(strOptString4) && (containerActivity = getContainerActivity()) != null && fc6oya3h.RFQ3AA8.eszJ2B0a(containerActivity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            sendError(h5Event, Fi.AAnYcst.FORBIDDEN, "storage permission needed");
            return false;
        }
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.SUBJECT", strOptString);
            intent.putExtra("android.intent.extra.TEXT", strOptString2);
            FragmentActivity containerActivity2 = getContainerActivity();
            if (containerActivity2 != null) {
                if (strOptString4 != null && !StringsKt.isBlank(strOptString4)) {
                    byte[] bArrDecode = Base64.decode(strOptString4, 0);
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                    net.one97.paytm.phoenix.util.UvR31Td uvR31Td = net.one97.paytm.phoenix.util.UvR31Td.eszJ2B0a;
                    Intrinsics.checkNotNull(bitmapDecodeByteArray);
                    Uri uriYxejkub = net.one97.paytm.phoenix.util.UvR31Td.yxejkub(uvR31Td, containerActivity2, bitmapDecodeByteArray, null, null, 12, null);
                    if (uriYxejkub != null) {
                        intent.setType("image/png");
                        intent.putExtra("android.intent.extra.STREAM", uriYxejkub);
                        intent.addFlags(1);
                    }
                }
                if (intent.resolveActivity(containerActivity2.getPackageManager()) != null) {
                    if (strOptString3 == null || StringsKt.isBlank(strOptString3)) {
                        containerActivity2.startActivity(intent);
                    } else {
                        containerActivity2.startActivity(Intent.createChooser(intent, strOptString3));
                    }
                    addDataInResult("success", Boolean.TRUE);
                    net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
            if (phoenixAnalyticsEventProvider != null) {
                phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(th2);
            }
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PhoenixExternalIntentPlugin", String.valueOf(th2.getMessage()));
            return false;
        }
    }

    public final boolean d3penA(H5Event h5Event) {
        JSONObject params = h5Event.getParams();
        if (params == null) {
            params = new JSONObject();
        }
        String strOptString = params.optString("subject");
        String strOptString2 = params.optString("text");
        String strOptString3 = params.optString("title");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.SUBJECT", strOptString);
        intent.putExtra("android.intent.extra.TEXT", strOptString2);
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity == null || intent.resolveActivity(containerActivity.getPackageManager()) == null) {
            return false;
        }
        if (strOptString3 == null || strOptString3.length() == 0) {
            containerActivity.startActivity(intent);
            return true;
        }
        containerActivity.startActivity(Intent.createChooser(intent, strOptString3));
        return true;
    }

    public final String eImdmIyv() {
        return this.vo5p9AUA;
    }

    public final void eTQUrp(String str, String str2, String str3, H5Event h5Event, String str4) {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI85;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN2;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI86;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN3;
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        String strWtGiK9b = (archServiceProviderImpl == null || (mY3jRDUI86 = archServiceProviderImpl.dUI84()) == null || (mY3jRQ1ORKN3 = mY3jRDUI86.q1ORKN()) == null) ? null : mY3jRQ1ORKN3.wtGiK9b();
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        String strFk0tr = (archServiceProviderImpl2 == null || (mY3jRDUI85 = archServiceProviderImpl2.dUI84()) == null || (mY3jRQ1ORKN2 = mY3jRDUI85.q1ORKN()) == null) ? null : mY3jRQ1ORKN2.fk0tr();
        Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
        String strSgXstV = (archServiceProviderImpl3 == null || (mY3jRDUI84 = archServiceProviderImpl3.dUI84()) == null || (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) == null) ? null : mY3jRQ1ORKN.sgXstV();
        Yi.O5Z56VT6.MY3jR containerData = getContainerData();
        HashMap mapUTIfLNK0 = PhoenixCommonUtils.uTIfLNK0(phoenixCommonUtils, str, strWtGiK9b, "", strFk0tr, strSgXstV, null, containerData != null ? containerData.aNB31q() : null, 32, null);
        mapUTIfLNK0.put("customMessage", str2);
        mapUTIfLNK0.put("customMessage1", str4);
        mapUTIfLNK0.put("errorMessage", str3);
        net.one97.paytm.phoenix.util.O0DWnU.eszJ2B0a.aXYSYCVY(mapUTIfLNK0);
    }

    public final void egsKh(H5Event h5Event, int i10, String str) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorMessage", str);
        jSONObject.put("errorCode", i10);
        jSONArray.put(jSONObject);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, jSONArray, false, 4, null);
    }

    public final boolean fk0tr(H5Event h5Event) throws JSONException {
        JSONObject params = h5Event.getParams();
        if (params == null) {
            params = new JSONObject();
        }
        String strOptString = params.optString("url");
        if (strOptString == null || strOptString.length() == 0) {
            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.INVALID_PARAM, null, 4, null);
            return false;
        }
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity == null) {
            return false;
        }
        try {
            containerActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)));
            addDataInResult("success", Boolean.TRUE);
            sendSuccessResult(h5Event, null, true);
            return true;
        } catch (Exception e10) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PhoenixExternalIntentPlugin", String.valueOf(e10.getMessage()));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", false);
            sendError(h5Event, jSONObject);
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        String action$phoenix_release;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event) || (action$phoenix_release = event.getAction$phoenix_release()) == null) {
            return false;
        }
        switch (action$phoenix_release.hashCode()) {
            case -724697319:
                if (action$phoenix_release.equals("openInBrowser")) {
                    return fk0tr(event);
                }
                return false;
            case 600163783:
                if (action$phoenix_release.equals("paytmOpenGallery")) {
                    FragmentActivity containerActivity = getContainerActivity();
                    if (Intrinsics.areEqual(containerActivity != null ? Boolean.valueOf(Si.W7Cnq5.eszJ2B0a(containerActivity)) : null, Boolean.TRUE)) {
                        return wtGiK9b(event);
                    }
                    sendCustomErrorMessage(event, Fi.AAnYcst.INVALID_PARAM, "Not authorized to access Photos, first use the request permissions bridge to get access to Photos!");
                    return false;
                }
                return false;
            case 700206469:
                if (action$phoenix_release.equals("paytmCaptureImageFromCamera")) {
                    FragmentActivity containerActivity2 = getContainerActivity();
                    if (Intrinsics.areEqual(containerActivity2 != null ? Boolean.valueOf(Si.W7Cnq5.aXYSYCVY(containerActivity2, "android.permission.CAMERA")) : null, Boolean.TRUE)) {
                        return oyaOvpOs(event);
                    }
                    sendCustomErrorMessage(event, Fi.AAnYcst.INVALID_PARAM, "CaptureImageFromCameraHandler: Not authorized to access Camera, first use the request permissions bridge to get access to Camera!");
                    return false;
                }
                return false;
            case 1142855791:
                if (action$phoenix_release.equals("paytmShareTextAndImage")) {
                    return ceTXybVl(event);
                }
                return false;
            case 1306974590:
                if (action$phoenix_release.equals("paytmPickFile")) {
                    return sMxPLer(event);
                }
                return false;
            case 1739661707:
                if (action$phoenix_release.equals("paytmShareText")) {
                    return d3penA(event);
                }
                return false;
            default:
                return false;
        }
    }

    public final void mK94T(H5Event h5Event, Object obj) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.gmzPK, null, null, new AAnYcst(obj, this, h5Event, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0406  */
    /* JADX WARN: Code duplicated, block: B:115:0x0371 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:74:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:77:0x031d A[LOOP:0: B:75:0x0317->B:77:0x031d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x0347  */
    /* JADX WARN: Code duplicated, block: B:85:0x0369  */
    /* JADX WARN: Code duplicated, block: B:92:0x039f A[Catch: Exception -> 0x0397, TryCatch #4 {Exception -> 0x0397, blocks: (B:87:0x0371, B:90:0x0399, B:92:0x039f, B:98:0x03b0), top: B:115:0x0371 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.io.File] */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, android.net.Uri] */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v34, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v41, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v48, types: [T, android.net.Uri, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v49, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v58, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v61, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v4, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v12, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v20, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v27, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v39, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v16, types: [T, java.lang.String] */
    public final boolean oyaOvpOs(final H5Event h5Event) throws JSONException {
        int i10;
        boolean z10;
        String str;
        String str2;
        Ref.ObjectRef objectRef;
        String str3;
        boolean z11;
        final Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        Uri uri;
        Iterator<ResolveInfo> it2;
        Pi.MY3jR archServiceProviderImpl;
        PUGL0nwi pUGL0nwi;
        final Ref.ObjectRef objectRef4;
        Pi.MY3jR archServiceProviderImpl2;
        Ni.MY3jR mY3jREszJ2B0a;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableQ1ORKN;
        Integer numValueOf;
        Ref.ObjectRef objectRef5;
        Ref.ObjectRef objectRef6;
        Exception e10;
        T string;
        JSONObject params = h5Event.getParams();
        if (params == null) {
            params = new JSONObject();
        }
        int iOptInt = params.optInt(CJRWalletConstants.REQUEST_CODE);
        Object objOpt = params.opt("useFrontCamera");
        Boolean bool = objOpt instanceof Boolean ? (Boolean) objOpt : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        params.optString("title");
        String action$phoenix_release = h5Event.getAction$phoenix_release();
        Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
        objectRef7.element = "init-> ";
        final FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity == null) {
            return false;
        }
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(containerActivity.getPackageManager()) == null) {
            sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "No matching activity found");
            ?? r10 = objectRef7.element + "Unable to resolveActivity, flow returned ";
            objectRef7.element = r10;
            eTQUrp(this.njNibPNp, "Unable to resolveActivity", "takePictureIntent.resolveActivity(activity.packageManager) == null", h5Event, r10);
            return false;
        }
        objectRef7.element = objectRef7.element + "resolveActivity, flow continued-> ";
        if (intent.resolveActivity(containerActivity.getPackageManager()) == null) {
            return true;
        }
        final Ref.ObjectRef objectRef8 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef9 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef10 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef11 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef12 = new Ref.ObjectRef();
        if (Build.VERSION.SDK_INT > 29) {
            Ref.ObjectRef objectRef13 = objectRef11;
            i10 = iOptInt;
            str2 = " -> ";
            str = action$phoenix_release;
            objectRef = objectRef12;
            z10 = zBooleanValue;
            str3 = "PhoenixExternalIntentPlugin";
            ?? UTIfLNK0 = net.one97.paytm.phoenix.util.UvR31Td.uTIfLNK0(net.one97.paytm.phoenix.util.UvR31Td.eszJ2B0a, containerActivity, null, "jpeg", 2, null);
            objectRef9.element = UTIfLNK0;
            objectRef7.element = objectRef7.element + "photo uri for version > Q: " + ((Object) UTIfLNK0) + str2;
            Uri uri2 = (Uri) objectRef9.element;
            if (uri2 != null) {
                Cursor cursorQuery = containerActivity.getContentResolver().query(uri2, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        try {
                            numValueOf = Integer.valueOf(cursorQuery.getColumnIndex("_display_name"));
                        } catch (Exception e11) {
                            e10 = e11;
                            objectRef6 = objectRef8;
                            objectRef5 = objectRef9;
                            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY(str3, String.valueOf(e10.getMessage()));
                            sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Error!");
                            objectRef7.element = objectRef7.element + "catch block1 " + e10.getMessage() + str2;
                            z11 = true;
                            eTQUrp(this.njNibPNp, "Exception in getting photoUri,fileName,extension for > Android Q", e10.getMessage(), h5Event, (String) objectRef7.element);
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            objectRef8 = objectRef6;
                            objectRef2 = objectRef5;
                            objectRef3 = objectRef13;
                            uri = (Uri) objectRef2.element;
                            if (uri == null) {
                                return z11;
                            }
                            intent.putExtra("output", uri);
                            List<ResolveInfo> listQueryIntentActivities = containerActivity.getPackageManager().queryIntentActivities(intent, 65536);
                            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
                            it2 = listQueryIntentActivities.iterator();
                            while (it2.hasNext()) {
                                containerActivity.grantUriPermission(it2.next().activityInfo.packageName, uri, 3);
                            }
                            objectRef7.element = objectRef7.element + "Common code after > < Q photoUri ";
                            archServiceProviderImpl = getArchServiceProviderImpl();
                            if (archServiceProviderImpl != null) {
                                pUGL0nwi = this;
                                objectRef4 = objectRef7;
                            } else {
                                pUGL0nwi = this;
                                objectRef4 = objectRef7;
                            }
                            if (z10) {
                                try {
                                    intent.putExtra("android.intent.extras.CAMERA_FACING", (int) z11);
                                    intent.putExtra("android.intent.extras.LENS_FACING_FRONT", (int) z11);
                                    intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", z11);
                                    objectRef4.element = objectRef4.element + "start front camera intent ";
                                } catch (Exception e12) {
                                    net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY(str3, String.valueOf(e12.getMessage()));
                                    objectRef4.element = objectRef4.element + "catch block5 " + e12.getMessage() + str2;
                                    String str4 = pUGL0nwi.njNibPNp;
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("Exception in starting camera with intent,useFrontCamera ");
                                    sb2.append(z10);
                                    pUGL0nwi.eTQUrp(str4, sb2.toString(), e12.getMessage(), h5Event, (String) objectRef4.element);
                                    return z11;
                                }
                            }
                            archServiceProviderImpl2 = pUGL0nwi.getArchServiceProviderImpl();
                            if (archServiceProviderImpl2 != null) {
                                return z11;
                            }
                            return z11;
                        }
                    } catch (Throwable th2) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        throw th2;
                    }
                } else {
                    numValueOf = null;
                }
                if (cursorQuery != null) {
                    cursorQuery.moveToFirst();
                }
                if (numValueOf != null) {
                    objectRef6 = objectRef8;
                    try {
                        string = cursorQuery.getString(numValueOf.intValue());
                    } catch (Exception e13) {
                        e10 = e13;
                        objectRef5 = objectRef9;
                        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY(str3, String.valueOf(e10.getMessage()));
                        sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Error!");
                        objectRef7.element = objectRef7.element + "catch block1 " + e10.getMessage() + str2;
                        z11 = true;
                        eTQUrp(this.njNibPNp, "Exception in getting photoUri,fileName,extension for > Android Q", e10.getMessage(), h5Event, (String) objectRef7.element);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        objectRef8 = objectRef6;
                        objectRef2 = objectRef5;
                        objectRef3 = objectRef13;
                        uri = (Uri) objectRef2.element;
                        if (uri == null) {
                            return z11;
                        }
                        intent.putExtra("output", uri);
                        List<ResolveInfo> listQueryIntentActivities2 = containerActivity.getPackageManager().queryIntentActivities(intent, 65536);
                        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities2, "queryIntentActivities(...)");
                        it2 = listQueryIntentActivities2.iterator();
                        while (it2.hasNext()) {
                            containerActivity.grantUriPermission(it2.next().activityInfo.packageName, uri, 3);
                        }
                        objectRef7.element = objectRef7.element + "Common code after > < Q photoUri ";
                        archServiceProviderImpl = getArchServiceProviderImpl();
                        if (archServiceProviderImpl != null) {
                            pUGL0nwi = this;
                            objectRef4 = objectRef7;
                        } else {
                            pUGL0nwi = this;
                            objectRef4 = objectRef7;
                        }
                        if (z10) {
                            intent.putExtra("android.intent.extras.CAMERA_FACING", (int) z11);
                            intent.putExtra("android.intent.extras.LENS_FACING_FRONT", (int) z11);
                            intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", z11);
                            objectRef4.element = objectRef4.element + "start front camera intent ";
                        }
                        archServiceProviderImpl2 = pUGL0nwi.getArchServiceProviderImpl();
                        if (archServiceProviderImpl2 != null) {
                            return z11;
                        }
                        return z11;
                    }
                } else {
                    objectRef6 = objectRef8;
                    string = 0;
                }
                objectRef13.element = string;
                ?? F4bPf = PhoenixCommonUtils.eszJ2B0a.f4bPf(containerActivity, uri2);
                objectRef.element = F4bPf;
                objectRef5 = objectRef9;
                try {
                    objectRef13 = objectRef13;
                    try {
                        objectRef7.element = objectRef7.element + "try block1 " + numValueOf + ": " + objectRef13.element + ": " + ((Object) F4bPf) + ": -> ";
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        z11 = true;
                    } catch (Exception e14) {
                        e10 = e14;
                        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY(str3, String.valueOf(e10.getMessage()));
                        sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Error!");
                        objectRef7.element = objectRef7.element + "catch block1 " + e10.getMessage() + str2;
                        z11 = true;
                        eTQUrp(this.njNibPNp, "Exception in getting photoUri,fileName,extension for > Android Q", e10.getMessage(), h5Event, (String) objectRef7.element);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                } catch (Exception e15) {
                    e10 = e15;
                    objectRef13 = objectRef13;
                }
                objectRef8 = objectRef6;
                objectRef2 = objectRef5;
                objectRef3 = objectRef13;
            } else {
                z11 = true;
                objectRef3 = objectRef13;
                objectRef2 = objectRef9;
            }
        } else {
            i10 = iOptInt;
            z10 = zBooleanValue;
            str = action$phoenix_release;
            str2 = " -> ";
            objectRef = objectRef12;
            str3 = "PhoenixExternalIntentPlugin";
            z11 = true;
            try {
                objectRef7.element = objectRef7.element + "Create photo file for version < Q ";
                objectRef8 = objectRef8;
                objectRef2 = objectRef9;
                objectRef3 = objectRef11;
                ?? AXYSYCVY = net.one97.paytm.phoenix.util.UvR31Td.aXYSYCVY(net.one97.paytm.phoenix.util.UvR31Td.eszJ2B0a, containerActivity, null, ".jpg", 2, null);
                objectRef8.element = AXYSYCVY;
                if (AXYSYCVY != 0) {
                    try {
                        objectRef7.element = objectRef7.element + "Create uri from file -> ";
                        objectRef2.element = FileProvider.oZ7qYn(containerActivity, containerActivity.getPackageName() + ".provider", AXYSYCVY);
                        objectRef3.element = ((File) objectRef8.element).getName();
                        objectRef.element = FilesKt.getExtension((File) objectRef8.element);
                    } catch (Exception e16) {
                        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY(str3, String.valueOf(e16.getMessage()));
                        sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Exception while getting uri for file");
                        objectRef7.element = objectRef7.element + "catch block3 " + e16.getMessage() + str2;
                        eTQUrp(this.njNibPNp, "Exception in getting photoUri for =< Android Q", e16.getMessage(), h5Event, (String) objectRef7.element);
                        return false;
                    }
                }
                objectRef7.element = objectRef7.element + "photoUri " + objectRef2.element + ": " + objectRef3.element + ": " + objectRef.element + ": -> ";
            } catch (IOException e17) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY(str3, String.valueOf(e17.getMessage()));
                sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Exception while creating file");
                objectRef7.element = objectRef7.element + "catch block2 " + e17.getMessage() + str2;
                eTQUrp(this.njNibPNp, "Exception in getting photoFile object for =< Android Q ", e17.getMessage(), h5Event, (String) objectRef7.element);
                return false;
            }
        }
        uri = (Uri) objectRef2.element;
        if (uri == null) {
            return z11;
        }
        intent.putExtra("output", uri);
        List<ResolveInfo> listQueryIntentActivities3 = containerActivity.getPackageManager().queryIntentActivities(intent, 65536);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities3, "queryIntentActivities(...)");
        it2 = listQueryIntentActivities3.iterator();
        while (it2.hasNext()) {
            containerActivity.grantUriPermission(it2.next().activityInfo.packageName, uri, 3);
        }
        objectRef7.element = objectRef7.element + "Common code after > < Q photoUri ";
        archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl != null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableQ1ORKN = aAnYcstOZ7qYn.q1ORKN()) == null) {
            pUGL0nwi = this;
            objectRef4 = objectRef7;
        } else {
            final PUGL0nwi pUGL0nwi2 = this;
            final Ref.ObjectRef objectRef14 = objectRef3;
            objectRef4 = objectRef7;
            final Ref.ObjectRef objectRef15 = objectRef;
            observableQ1ORKN.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.JyjRhy
                @Override // java.util.Observer
                public final void update(Observable observable, Object obj) throws JSONException {
                    PUGL0nwi.n84TFkA9(this.eszJ2B0a, objectRef2, objectRef8, objectRef4, objectRef14, objectRef15, h5Event, objectRef10, containerActivity, observable, obj);
                }
            });
            pUGL0nwi = pUGL0nwi2;
        }
        if (z10) {
            intent.putExtra("android.intent.extras.CAMERA_FACING", (int) z11);
            intent.putExtra("android.intent.extras.LENS_FACING_FRONT", (int) z11);
            intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", z11);
            objectRef4.element = objectRef4.element + "start front camera intent ";
        }
        archServiceProviderImpl2 = pUGL0nwi.getArchServiceProviderImpl();
        if (archServiceProviderImpl2 != null || (mY3jREszJ2B0a = archServiceProviderImpl2.eszJ2B0a()) == null) {
            return z11;
        }
        mY3jREszJ2B0a.yxejkub(intent, i10, str == null ? "paytmCaptureImageFromCamera" : str);
        return z11;
    }

    public final boolean sMxPLer(final H5Event h5Event) throws JSONException {
        Ni.MY3jR mY3jREszJ2B0a;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableQ1ORKN;
        JSONObject params = h5Event.getParams();
        if (params == null) {
            params = new JSONObject();
        }
        int iOptInt = params.optInt(CJRWalletConstants.REQUEST_CODE);
        String strOptString = params.optString("title");
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity != null) {
            if (!Si.W7Cnq5.aXYSYCVY(containerActivity, "read_external_storage")) {
                sendError(h5Event, Fi.AAnYcst.FORBIDDEN, "Please request storage permission first");
                return false;
            }
            net.one97.paytm.phoenix.util.FsJiNjAN fsJiNjAN = net.one97.paytm.phoenix.util.FsJiNjAN.eszJ2B0a;
            Intent intentEszJ2B0a = fsJiNjAN.eszJ2B0a();
            if (intentEszJ2B0a.resolveActivity(containerActivity.getPackageManager()) != null) {
                Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
                if (archServiceProviderImpl != null && (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) != null && (observableQ1ORKN = aAnYcstOZ7qYn.q1ORKN()) != null) {
                    observableQ1ORKN.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.QwG7ExJ
                        @Override // java.util.Observer
                        public final void update(Observable observable, Object obj) {
                            PUGL0nwi.c1pvtY(this.eszJ2B0a, h5Event, observable, obj);
                        }
                    });
                }
                Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
                if (archServiceProviderImpl2 == null || (mY3jREszJ2B0a = archServiceProviderImpl2.eszJ2B0a()) == null) {
                    return true;
                }
                Intrinsics.checkNotNull(strOptString);
                fsJiNjAN.aXYSYCVY(intentEszJ2B0a, mY3jREszJ2B0a, iOptInt, strOptString);
                return true;
            }
            sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "No matching activity found");
        }
        return false;
    }

    public final boolean wtGiK9b(final H5Event h5Event) throws JSONException {
        Ni.MY3jR mY3jREszJ2B0a;
        Ni.MY3jR mY3jREszJ2B0a2;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableQ1ORKN;
        JSONObject params = h5Event.getParams();
        if (params == null) {
            params = new JSONObject();
        }
        int iOptInt = params.optInt(CJRWalletConstants.REQUEST_CODE);
        Object objOpt = params.opt("type");
        if (objOpt == null) {
            objOpt = "image";
        }
        String strOptString = params.optString("title");
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType(Intrinsics.areEqual(objOpt, "image") ? "image/*" : p497q7.SFMiYa.ACCEPT_VALUE);
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity != null) {
            if (intent.resolveActivity(containerActivity.getPackageManager()) != null) {
                Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
                if (archServiceProviderImpl != null && (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) != null && (observableQ1ORKN = aAnYcstOZ7qYn.q1ORKN()) != null) {
                    observableQ1ORKN.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.Pjwub
                        @Override // java.util.Observer
                        public final void update(Observable observable, Object obj) throws JSONException {
                            PUGL0nwi.jdF33N(this.eszJ2B0a, h5Event, observable, obj);
                        }
                    });
                }
                if (strOptString == null || StringsKt.isBlank(strOptString)) {
                    Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
                    if (archServiceProviderImpl2 == null || (mY3jREszJ2B0a = archServiceProviderImpl2.eszJ2B0a()) == null) {
                        return true;
                    }
                    mY3jREszJ2B0a.yxejkub(intent, iOptInt, "paytmOpenGallery");
                    return true;
                }
                Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
                if (archServiceProviderImpl3 == null || (mY3jREszJ2B0a2 = archServiceProviderImpl3.eszJ2B0a()) == null) {
                    return true;
                }
                Intent intentCreateChooser = Intent.createChooser(intent, strOptString);
                Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "createChooser(...)");
                mY3jREszJ2B0a2.yxejkub(intentCreateChooser, iOptInt, "paytmOpenGallery");
                return true;
            }
            sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "No matching activity found");
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d5 A[Catch: Exception -> 0x011c, TRY_LEAVE, TryCatch #0 {Exception -> 0x011c, blocks: (B:45:0x00cf, B:47:0x00d5), top: B:78:0x00cf }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0102  */
    /* JADX WARN: Code duplicated, block: B:59:0x012a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x0160 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0102 -> B:53:0x010a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x012a -> B:67:0x015e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0159 -> B:67:0x015e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object z3luKc(java.util.ArrayList r21, net.one97.paytm.phoenix.api.H5Event r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instruction units count: 384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.plugin.PUGL0nwi.z3luKc(java.util.ArrayList, net.one97.paytm.phoenix.api.H5Event, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
