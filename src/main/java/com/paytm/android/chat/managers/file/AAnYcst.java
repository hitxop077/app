package com.paytm.android.chat.managers.file;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.paytm.android.chat.utils.XR9Xco;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;
import java.util.concurrent.Future;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements com.paytm.android.chat.managers.file.MY3jR {
    public final UjGBKKw aXYSYCVY;
    public final String eLbhX59K;
    public final Context eszJ2B0a;
    public final String zDWsfFRp;

    /* JADX INFO: renamed from: com.paytm.android.chat.managers.file.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C0985AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public C0985AAnYcst(Continuation<? super C0985AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new C0985AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                FilesKt.deleteRecursively(new File(AAnYcst.this.zDWsfFRp));
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(Boxing.boxBoolean(true));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return Result.m428boximpl(objM429constructorimpl);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Result<Boolean>> continuation) {
            return ((C0985AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ String $fileName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(String str, Bitmap bitmap, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$fileName = str;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new Bv3FS(this.$fileName, this.$bitmap, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            File file;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                file = new File(AAnYcst.this.eszJ2B0a.getCacheDir(), RatingViewModel.KEY_IMAGES + "/" + this.$fileName + ".png");
                if (!file.exists()) {
                    File file2 = new File(AAnYcst.this.eszJ2B0a.getCacheDir(), RatingViewModel.KEY_IMAGES);
                    file2.mkdirs();
                    FileOutputStream fileOutputStream = new FileOutputStream(file2 + "/" + this.$fileName + ".png");
                    Bitmap bitmap = this.$bitmap;
                    if (bitmap != null) {
                        Boxing.boxBoolean(bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream));
                    }
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    file = new File(file2, this.$fileName + ".png");
                }
            } catch (Exception unused) {
                file = null;
            }
            return XR9Xco.zDWsfFRp(AAnYcst.this.eszJ2B0a, file);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Uri> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ String $fileName;
        final /* synthetic */ String $fileUrl;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(String str, String str2, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$fileUrl = str;
            this.$fileName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new GU39Hcg(this.$fileUrl, this.$fileName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AAnYcst aAnYcst;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                aAnYcst = AAnYcst.this;
                String str = this.$fileUrl;
                this.L$0 = aAnYcst;
                this.label = 1;
                obj = aAnYcst.ivfTYNl(str, this);
                if (obj != coroutine_suspended) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            aAnYcst = (AAnYcst) this.L$0;
            ResultKt.throwOnFailure(obj);
            String str2 = this.$fileName;
            this.L$0 = null;
            this.label = 2;
            Object objOsx7Pl0E = aAnYcst.osx7Pl0E((Bitmap) obj, str2, this);
            return objOsx7Pl0E == coroutine_suspended ? coroutine_suspended : objOsx7Pl0E;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Uri> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class HicDZW extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objRJCQt16 = AAnYcst.this.rJCQt16(null, this);
            return objRJCQt16 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRJCQt16 : Result.m428boximpl(objRJCQt16);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(String str, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            JQAVH jqavh = AAnYcst.this.new JQAVH(this.$name, continuation);
            jqavh.L$0 = obj;
            return jqavh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AAnYcst aAnYcst = AAnYcst.this;
            String str = this.$name;
            try {
                Result.Companion companion = Result.INSTANCE;
                FilesKt.deleteRecursively(new File(aAnYcst.zDWsfFRp, str));
                return Result.m428boximpl(Result.m429constructorimpl(Boxing.boxBoolean(true)));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Object objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
                return thM432exceptionOrNullimpl != null ? Result.m428boximpl(Result.m429constructorimpl(ResultKt.createFailure(thM432exceptionOrNullimpl))) : Result.m428boximpl(objM429constructorimpl);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Result<Boolean>> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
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
            Object objZPJpxWz = AAnYcst.this.zPJpxWz(null, this);
            return objZPJpxWz == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZPJpxWz : Result.m428boximpl(objZPJpxWz);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Lx1jI extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.osx7Pl0E(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objYxejkub = AAnYcst.this.yxejkub(this);
            return objYxejkub == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objYxejkub : Result.m428boximpl(objYxejkub);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String str, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new N1vNRFSd(this.$name, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(new File(AAnYcst.this.zDWsfFRp, this.$name)));
                Object object = objectInputStream.readObject();
                objectInputStream.close();
                objM429constructorimpl = Result.m429constructorimpl(object);
            } catch (Throwable th2) {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return Result.m428boximpl(objM429constructorimpl);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Result<Object>> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new RFQ3AA8(this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Bitmap bitmap;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Future futureXAepMXB = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.xAepMXB(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.android.chat.utils.Lx1jI.eLbhX59K(AAnYcst.this.eszJ2B0a, false, false, 6, null).aXYSYCVY(), this.$url, null, 2, null), 0, 0, 3, null);
            if (futureXAepMXB == null || (bitmap = (Bitmap) futureXAepMXB.get()) == null) {
                throw new Exception("Bitmap is null");
            }
            return bitmap;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Bitmap> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        final /* synthetic */ Object $obj;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(String str, Object obj, Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
            this.$name = str;
            this.$obj = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new SFMiYa(this.$name, this.$obj, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                AAnYcst aAnYcst = AAnYcst.this;
                aAnYcst.zDWsfFRp(aAnYcst.zDWsfFRp);
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(new File(AAnYcst.this.zDWsfFRp, this.$name)));
                objectOutputStream.writeObject(this.$obj);
                objectOutputStream.close();
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(this.$obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return Result.m428boximpl(objM429constructorimpl);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Result<Object>> continuation) {
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class VVpVRy extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public VVpVRy(Continuation<? super VVpVRy> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objUTIfLNK0 = AAnYcst.this.uTIfLNK0(null, null, this);
            return objUTIfLNK0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUTIfLNK0 : Result.m428boximpl(objUTIfLNK0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $extension;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String str, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$extension = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$2$lambda$0(String str, File file, String str2) {
            return str2 != null && StringsKt.endsWith$default(str2, str, false, 2, (Object) null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            W7Cnq5 w7Cnq5 = AAnYcst.this.new W7Cnq5(this.$extension, continuation);
            w7Cnq5.L$0 = obj;
            return w7Cnq5;
        }

        /* JADX WARN: Code duplicated, block: B:21:0x006e A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:6:0x001c, B:24:0x0089, B:27:0x0090, B:19:0x0068, B:21:0x006e, B:28:0x0099, B:30:0x00a0, B:13:0x003c, B:15:0x0052, B:18:0x005a, B:29:0x009c), top: B:38:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0088 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x008f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0086 -> B:24:0x0089). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 203
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.managers.file.AAnYcst.W7Cnq5.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Result<? extends List<? extends Pair<String, Object>>>> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XbU7b extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objMTWLV = AAnYcst.this.mTWLV(null, this);
            return objMTWLV == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMTWLV : Result.m428boximpl(objMTWLV);
        }
    }

    public AAnYcst(Context context, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = context;
        this.aXYSYCVY = ioDispatcher;
        this.eLbhX59K = "FileCacheManager";
        this.zDWsfFRp = context.getCacheDir().getAbsolutePath() + "/chat_cache";
    }

    public Object ivfTYNl(String str, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.aXYSYCVY, new RFQ3AA8(str, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.chat.managers.file.MY3jR
    public Object mTWLV(String str, Continuation continuation) {
        XbU7b xbU7b;
        if (continuation instanceof XbU7b) {
            xbU7b = (XbU7b) continuation;
            int i10 = xbU7b.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xbU7b.label = i10 - Integer.MIN_VALUE;
            } else {
                xbU7b = new XbU7b(continuation);
            }
        } else {
            xbU7b = new XbU7b(continuation);
        }
        Object objDUI84 = xbU7b.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xbU7b.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            UjGBKKw ujGBKKw = this.aXYSYCVY;
            W7Cnq5 w7Cnq5 = new W7Cnq5(str, null);
            xbU7b.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, w7Cnq5, xbU7b);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        return ((Result) objDUI84).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object osx7Pl0E(Bitmap bitmap, String str, Continuation continuation) {
        Lx1jI lx1jI;
        if (continuation instanceof Lx1jI) {
            lx1jI = (Lx1jI) continuation;
            int i10 = lx1jI.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lx1jI.label = i10 - Integer.MIN_VALUE;
            } else {
                lx1jI = new Lx1jI(continuation);
            }
        } else {
            lx1jI = new Lx1jI(continuation);
        }
        Object objDUI84 = lx1jI.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lx1jI.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            UjGBKKw ujGBKKw = this.aXYSYCVY;
            Bv3FS bv3FS = new Bv3FS(str, bitmap, null);
            lx1jI.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, bv3FS, lx1jI);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        Intrinsics.checkNotNullExpressionValue(objDUI84, "withContext(...)");
        return objDUI84;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.chat.managers.file.MY3jR
    public Object rJCQt16(String str, Continuation continuation) {
        HicDZW hicDZW;
        if (continuation instanceof HicDZW) {
            hicDZW = (HicDZW) continuation;
            int i10 = hicDZW.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hicDZW.label = i10 - Integer.MIN_VALUE;
            } else {
                hicDZW = new HicDZW(continuation);
            }
        } else {
            hicDZW = new HicDZW(continuation);
        }
        Object objDUI84 = hicDZW.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = hicDZW.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            UjGBKKw ujGBKKw = this.aXYSYCVY;
            JQAVH jqavh = new JQAVH(str, null);
            hicDZW.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, jqavh, hicDZW);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        return ((Result) objDUI84).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.chat.managers.file.MY3jR
    public Object uTIfLNK0(String str, Object obj, Continuation continuation) {
        VVpVRy vVpVRy;
        if (continuation instanceof VVpVRy) {
            vVpVRy = (VVpVRy) continuation;
            int i10 = vVpVRy.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vVpVRy.label = i10 - Integer.MIN_VALUE;
            } else {
                vVpVRy = new VVpVRy(continuation);
            }
        } else {
            vVpVRy = new VVpVRy(continuation);
        }
        Object objDUI84 = vVpVRy.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = vVpVRy.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            UjGBKKw ujGBKKw = this.aXYSYCVY;
            SFMiYa sFMiYa = new SFMiYa(str, obj, null);
            vVpVRy.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, sFMiYa, vVpVRy);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        return ((Result) objDUI84).getValue();
    }

    @Override // com.paytm.android.chat.managers.file.MY3jR
    public Object uYRSwDm(String str, String str2, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.aXYSYCVY, new GU39Hcg(str2, str, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.chat.managers.file.MY3jR
    public Object yxejkub(Continuation continuation) {
        MY3jR mY3jR;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object objDUI84 = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            UjGBKKw ujGBKKw = this.aXYSYCVY;
            C0985AAnYcst c0985AAnYcst = new C0985AAnYcst(null);
            mY3jR.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, c0985AAnYcst, mY3jR);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        return ((Result) objDUI84).getValue();
    }

    public final void zDWsfFRp(String str) {
        new File(str).mkdirs();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.chat.managers.file.MY3jR
    public Object zPJpxWz(String str, Continuation continuation) {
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
        Object objDUI84 = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            UjGBKKw ujGBKKw = this.aXYSYCVY;
            N1vNRFSd n1vNRFSd = new N1vNRFSd(str, null);
            lNd998w.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, n1vNRFSd, lNd998w);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        return ((Result) objDUI84).getValue();
    }
}
