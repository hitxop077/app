package net.one97.paytm.pluginupi.lite;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.google.gson.JsonObject;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 52\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006JK\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\u0016\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0019\u0010\u0017J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010\"\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\n2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\n\u0018\u00010\tH\u0016¢\u0006\u0004\b\"\u0010#J=\u0010$\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010 \u001a\u0004\u0018\u00010\n2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\n\u0018\u00010\tH\u0016¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020\nH\u0002¢\u0006\u0004\b,\u0010-R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00104\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b2\u00103¨\u00067"}, d2 = {"Lnet/one97/paytm/pluginupi/lite/UpiPluginUpiLiteContentProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "", "onCreate", "()Z", "Landroid/net/Uri;", "uri", "", "", "projection", "jsonString", "selectionArgs", "sortOrder", "Landroid/database/Cursor;", p497q7.SFMiYa.INTENT_QUERY, "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "Lcom/google/gson/JsonObject;", "jsonObject", "Landroid/content/Context;", "context", "eszJ2B0a", "(Lcom/google/gson/JsonObject;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dataJson", "zDWsfFRp", "getType", "(Landroid/net/Uri;)Ljava/lang/String;", "Landroid/content/ContentValues;", "values", "insert", "(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;", "selection", "", SFConstants.DELETE_ITEM, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", p497q7.SFMiYa.PARAM_TYPE_UPDATE, "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "path", "result", "eLbhX59K", "(Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "msg", "", "aXYSYCVY", "(Ljava/lang/String;)V", "Landroid/content/UriMatcher;", "njNibPNp", "Landroid/content/UriMatcher;", "URI_MATCHER", "vo5p9AUA", "Ljava/lang/String;", RkpDetection.RKP_TAG, "gmzPK", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPluginUpiLiteContentProvider extends ContentProvider {
    public static final Pair bBHqyf;
    public static final String cOkM2;
    public static final Pair ca3iT;
    public static final Pair dNE3s;
    public static final Uri fdmP9GD;
    public static final Pair i2VlO;
    public static final String pz7TsV;
    public static final String vskcqLTQ;
    public static final Pair xnFvJEz;
    public static final Pair zigsCJW;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public UriMatcher URI_MATCHER;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final String TAG;
    public static final int zYD7SXW6 = 8;
    public static final String xINpNt2d = "net.one97.paytm.upi.lite.provider";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpiPluginUpiLiteContentProvider.this.eszJ2B0a(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements Function1 {
        public final /* synthetic */ Continuation njNibPNp;

        public GU39Hcg(Continuation continuation) {
            this.njNibPNp = continuation;
        }

        public final void eszJ2B0a(String it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            this.njNibPNp.resumeWith(Result.m429constructorimpl(it2));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((String) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $dataJson;
        final /* synthetic */ Ref.ObjectRef<String> $result;
        Object L$0;
        int label;
        final /* synthetic */ UpiPluginUpiLiteContentProvider this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Ref.ObjectRef<String> objectRef, UpiPluginUpiLiteContentProvider upiPluginUpiLiteContentProvider, JsonObject jsonObject, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$result = objectRef;
            this.this$0 = upiPluginUpiLiteContentProvider;
            this.$dataJson = jsonObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$result, this.this$0, this.$dataJson, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef<String> objectRef;
            T t10;
            Ref.ObjectRef<String> objectRef2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                objectRef = this.$result;
                Context context = this.this$0.getContext();
                if (context != null) {
                    UpiPluginUpiLiteContentProvider upiPluginUpiLiteContentProvider = this.this$0;
                    JsonObject jsonObject = this.$dataJson;
                    this.L$0 = objectRef;
                    this.label = 1;
                    Object objZDWsfFRp = upiPluginUpiLiteContentProvider.zDWsfFRp(jsonObject, context, this);
                    if (objZDWsfFRp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef2 = objectRef;
                    obj = objZDWsfFRp;
                } else {
                    t10 = 0;
                }
                objectRef.element = t10;
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef2 = (Ref.ObjectRef) this.L$0;
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef<String> objectRef3 = objectRef2;
            t10 = (String) obj;
            objectRef = objectRef3;
            objectRef.element = t10;
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $dataJson;
        final /* synthetic */ Ref.ObjectRef<String> $result;
        Object L$0;
        int label;
        final /* synthetic */ UpiPluginUpiLiteContentProvider this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Ref.ObjectRef<String> objectRef, UpiPluginUpiLiteContentProvider upiPluginUpiLiteContentProvider, JsonObject jsonObject, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$result = objectRef;
            this.this$0 = upiPluginUpiLiteContentProvider;
            this.$dataJson = jsonObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$result, this.this$0, this.$dataJson, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef<String> objectRef;
            T tValueOf;
            Ref.ObjectRef<String> objectRef2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                objectRef = this.$result;
                Context context = this.this$0.getContext();
                if (context != null) {
                    UpiPluginUpiLiteContentProvider upiPluginUpiLiteContentProvider = this.this$0;
                    JsonObject jsonObject = this.$dataJson;
                    this.L$0 = objectRef;
                    this.label = 1;
                    Object objEszJ2B0a = upiPluginUpiLiteContentProvider.eszJ2B0a(jsonObject, context, this);
                    if (objEszJ2B0a == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef2 = objectRef;
                    obj = objEszJ2B0a;
                } else {
                    tValueOf = 0;
                }
                objectRef.element = tValueOf;
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef2 = (Ref.ObjectRef) this.L$0;
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef<String> objectRef3 = objectRef2;
            tValueOf = String.valueOf(((Boolean) obj).booleanValue());
            objectRef = objectRef3;
            objectRef.element = tValueOf;
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function1 {
        public final /* synthetic */ Continuation njNibPNp;

        public RFQ3AA8(Continuation continuation) {
            this.njNibPNp = continuation;
        }

        public final void eszJ2B0a(boolean z10) {
            this.njNibPNp.resumeWith(Result.m429constructorimpl(Boolean.valueOf(z10)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a(((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpiPluginUpiLiteContentProvider.this.zDWsfFRp(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.ObjectRef<String> $result;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Ref.ObjectRef<String> objectRef, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$result = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$result, continuation);
        }

        /* JADX WARN: Type inference failed for: r4v6, types: [T, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef<String> objectRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef<String> objectRef2 = this.$result;
                UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
                this.L$0 = objectRef2;
                this.label = 1;
                Object objK85yoboL = uPILiteSDKInteractor.k85yoboL(this);
                if (objK85yoboL == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef2;
                obj = objK85yoboL;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            objectRef.element = String.valueOf(((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        Uri uri = Uri.parse("content://net.one97.paytm.upi.lite.provider");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        fdmP9GD = uri;
        vskcqLTQ = "content://net.one97.paytm.upi.lite.provider/";
        pz7TsV = "_id = ? ";
        dNE3s = new Pair("get_arqc", 1111);
        i2VlO = new Pair("check_upi_lite_balance", 1112);
        zigsCJW = new Pair("update_arpc", 1113);
        ca3iT = new Pair("result", 1114);
        bBHqyf = new Pair("check_lite_binding", 1115);
        xnFvJEz = new Pair("is_upi_lite_supported", 1116);
        cOkM2 = "vnd.android.cursor.item/vnd.net.one97.paytm.upi.lite.provider";
    }

    public UpiPluginUpiLiteContentProvider() {
        UriMatcher uriMatcher = new UriMatcher(-1);
        this.URI_MATCHER = uriMatcher;
        this.TAG = "UpiLiteContentProvider";
        String str = xINpNt2d;
        Pair pair = i2VlO;
        uriMatcher.addURI(str, (String) pair.getFirst(), ((Number) pair.getSecond()).intValue());
        Pair pair2 = bBHqyf;
        uriMatcher.addURI(str, (String) pair2.getFirst(), ((Number) pair2.getSecond()).intValue());
        Pair pair3 = xnFvJEz;
        uriMatcher.addURI(str, (String) pair3.getFirst(), ((Number) pair3.getSecond()).intValue());
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    public final Cursor eLbhX59K(String path, String result) {
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{path});
        if (result == null) {
            result = AddMoneyConstants.THIRD_PARTY_ERROR;
        }
        matrixCursor.addRow(new Object[]{result});
        return matrixCursor;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eszJ2B0a(JsonObject jsonObject, Context context, Continuation continuation) {
        AAnYcst aAnYcst;
        UPILiteSDKInteractor uPILiteSDKInteractor;
        String strOwktvLvb;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object orThrow = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(orThrow);
            if (jsonObject == null || (strOwktvLvb = (uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a).owktvLvb(jsonObject, "accRef")) == null || strOwktvLvb.length() == 0) {
                return Boxing.boxBoolean(false);
            }
            aAnYcst.L$0 = jsonObject;
            aAnYcst.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(aAnYcst));
            String strOwktvLvb2 = uPILiteSDKInteractor.owktvLvb(jsonObject, "accRef");
            Intrinsics.checkNotNull(strOwktvLvb2);
            uPILiteSDKInteractor.rxiMtKDl(strOwktvLvb2, new RFQ3AA8(safeContinuation));
            orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(aAnYcst);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(orThrow);
        }
        return Boxing.boxBoolean(((Boolean) orThrow).booleanValue());
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues values) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v17, types: [T, java.lang.String] */
    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] projection, String jsonString, String[] selectionArgs, String sortOrder) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
        Context context = getContext();
        uPILiteSDKInteractor.xtDvlagA(context != null ? context.getApplicationContext() : null);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (jsonString == null || jsonString.length() == 0) {
            objectRef.element = "selection is null or empty";
            return eLbhX59K((String) ca3iT.getFirst(), (String) objectRef.element);
        }
        JsonObject jsonObjectKuaYnerb = uPILiteSDKInteractor.kuaYnerb(jsonString);
        if (jsonObjectKuaYnerb == null) {
            objectRef.element = uPILiteSDKInteractor.pjLCAo(new UPILiteSDKInteractor.Response(false, null, "unable to perform " + uri + " as passed data contains error in parsing", "INT-111", 3, null));
            return eLbhX59K((String) ca3iT.getFirst(), (String) objectRef.element);
        }
        int iMatch = this.URI_MATCHER.match(uri);
        if (iMatch != ((Number) i2VlO.getSecond()).intValue()) {
            if (iMatch == ((Number) zigsCJW.getSecond()).intValue()) {
                kotlinx.coroutines.JQAVH.aXYSYCVY(null, new LNd998w(objectRef, this, jsonObjectKuaYnerb, null), 1, null);
            } else if (iMatch == ((Number) bBHqyf.getSecond()).intValue()) {
                kotlinx.coroutines.JQAVH.aXYSYCVY(null, new N1vNRFSd(objectRef, this, jsonObjectKuaYnerb, null), 1, null);
            } else if (iMatch == ((Number) xnFvJEz.getSecond()).intValue()) {
                kotlinx.coroutines.JQAVH.aXYSYCVY(null, new XbU7b(objectRef, null), 1, null);
            } else {
                aXYSYCVY("NO MATCH FOR THIS URI IN SCHEME.");
                objectRef.element = UPILiteSDKInteractor.pv6OM(uPILiteSDKInteractor, false, null, "NO MATCH FOR THIS URI IN SCHEME.", "INT-116", 3, null);
            }
        }
        return eLbhX59K((String) ca3iT.getFirst(), (String) objectRef.element);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zDWsfFRp(JsonObject jsonObject, Context context, Continuation continuation) {
        W7Cnq5 w7Cnq5;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i10 = w7Cnq5.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i10 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        Object orThrow = w7Cnq5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w7Cnq5.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(orThrow);
            w7Cnq5.L$0 = jsonObject;
            w7Cnq5.L$1 = context;
            w7Cnq5.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(w7Cnq5));
            UPILiteSDKInteractor.eszJ2B0a.iqeJCB(jsonObject, context, new GU39Hcg(safeContinuation));
            orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(w7Cnq5);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(orThrow);
        }
        return (String) orThrow;
    }

    public final void aXYSYCVY(String msg) {
    }
}
