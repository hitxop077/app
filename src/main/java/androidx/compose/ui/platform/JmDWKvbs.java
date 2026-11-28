package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import android.view.ViewParent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JmDWKvbs {
    public static final Map eszJ2B0a = new LinkedHashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements androidx.lifecycle.XR9Xco {
        public final /* synthetic */ androidx.compose.runtime.MNBnd gmzPK;
        public final /* synthetic */ kotlinx.coroutines.QLaNltKD njNibPNp;
        public final /* synthetic */ androidx.compose.runtime.HUwff vo5p9AUA;
        public final /* synthetic */ View xINpNt2d;
        public final /* synthetic */ Ref.ObjectRef zYD7SXW6;

        /* JADX INFO: renamed from: androidx.compose.ui.platform.JmDWKvbs$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0533AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.runtime.MNBnd $recomposer;
            final /* synthetic */ AAnYcst $self;
            final /* synthetic */ androidx.lifecycle.RkdvoZ $source;
            final /* synthetic */ Ref.ObjectRef<IvVqPzQ> $systemDurationScaleSettingConsumer;
            final /* synthetic */ View $this_createLifecycleAwareWindowRecomposer;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: androidx.compose.ui.platform.JmDWKvbs$AAnYcst$AAnYcst$MY3jR */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ kotlinx.coroutines.flow.CWlPQz9u $durationScaleStateFlow;
                final /* synthetic */ IvVqPzQ $it;
                int label;

                /* JADX INFO: renamed from: androidx.compose.ui.platform.JmDWKvbs$AAnYcst$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0534MY3jR implements kotlinx.coroutines.flow.JQAVH {
                    public final /* synthetic */ IvVqPzQ njNibPNp;

                    public C0534MY3jR(IvVqPzQ ivVqPzQ) {
                        this.njNibPNp = ivVqPzQ;
                    }

                    @Override // kotlinx.coroutines.flow.JQAVH
                    public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                        return eszJ2B0a(((Number) obj).floatValue(), continuation);
                    }

                    public final Object eszJ2B0a(float f10, Continuation continuation) {
                        this.njNibPNp.aXYSYCVY(f10);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MY3jR(kotlinx.coroutines.flow.CWlPQz9u cWlPQz9u, IvVqPzQ ivVqPzQ, Continuation<? super MY3jR> continuation) {
                    super(2, continuation);
                    this.$durationScaleStateFlow = cWlPQz9u;
                    this.$it = ivVqPzQ;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new MY3jR(this.$durationScaleStateFlow, this.$it, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.flow.CWlPQz9u cWlPQz9u = this.$durationScaleStateFlow;
                        C0534MY3jR c0534MY3jR = new C0534MY3jR(this.$it);
                        this.label = 1;
                        if (cWlPQz9u.collect(c0534MY3jR, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new KotlinNothingValueException();
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0533AAnYcst(Ref.ObjectRef<IvVqPzQ> objectRef, androidx.compose.runtime.MNBnd mNBnd, androidx.lifecycle.RkdvoZ rkdvoZ, AAnYcst aAnYcst, View view, Continuation<? super C0533AAnYcst> continuation) {
                super(2, continuation);
                this.$systemDurationScaleSettingConsumer = objectRef;
                this.$recomposer = mNBnd;
                this.$source = rkdvoZ;
                this.$self = aAnYcst;
                this.$this_createLifecycleAwareWindowRecomposer = view;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0533AAnYcst c0533AAnYcst = new C0533AAnYcst(this.$systemDurationScaleSettingConsumer, this.$recomposer, this.$source, this.$self, this.$this_createLifecycleAwareWindowRecomposer, continuation);
                c0533AAnYcst.L$0 = obj;
                return c0533AAnYcst;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [int] */
            /* JADX WARN: Type inference failed for: r1v1 */
            /* JADX WARN: Type inference failed for: r1v12, types: [kotlinx.coroutines.IDClkQ0] */
            /* JADX WARN: Type inference failed for: r1v15 */
            /* JADX WARN: Type inference failed for: r1v16 */
            /* JADX WARN: Type inference failed for: r1v17 */
            /* JADX WARN: Type inference failed for: r1v2, types: [kotlinx.coroutines.IDClkQ0] */
            /* JADX WARN: Type inference failed for: r1v4 */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Throwable th2;
                ?? r10;
                kotlinx.coroutines.IDClkQ0 iDClkQ0ZDWsfFRp;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ?? r11 = this.label;
                try {
                    if (r11 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                        try {
                            IvVqPzQ ivVqPzQ = this.$systemDurationScaleSettingConsumer.element;
                            if (ivVqPzQ != null) {
                                kotlinx.coroutines.flow.CWlPQz9u cWlPQz9uIvfTYNl = JmDWKvbs.ivfTYNl(this.$this_createLifecycleAwareWindowRecomposer.getContext().getApplicationContext());
                                ivVqPzQ.aXYSYCVY(((Number) cWlPQz9uIvfTYNl.getValue()).floatValue());
                                iDClkQ0ZDWsfFRp = kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new MY3jR(cWlPQz9uIvfTYNl, ivVqPzQ, null), 3, null);
                            } else {
                                iDClkQ0ZDWsfFRp = null;
                            }
                            androidx.compose.runtime.MNBnd mNBnd = this.$recomposer;
                            this.L$0 = iDClkQ0ZDWsfFRp;
                            this.label = 1;
                            r11 = iDClkQ0ZDWsfFRp;
                            if (mNBnd.aB0u11(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            r10 = 0;
                            if (r10 != 0) {
                                kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(r10, null, 1, null);
                            }
                            this.$source.getLifecycle().zDWsfFRp(this.$self);
                            throw th2;
                        }
                    } else {
                        if (r11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlinx.coroutines.IDClkQ0 iDClkQ0 = (kotlinx.coroutines.IDClkQ0) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        r11 = iDClkQ0;
                    }
                    if (r11 != 0) {
                        kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(r11, null, 1, null);
                    }
                    this.$source.getLifecycle().zDWsfFRp(this.$self);
                    return Unit.INSTANCE;
                } catch (Throwable th4) {
                    th2 = th4;
                    r10 = r11;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C0533AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[androidx.lifecycle.VI3TfJlk.MY3jR.values().length];
                try {
                    iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_START.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_STOP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_PAUSE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_RESUME.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_ANY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                eszJ2B0a = iArr;
            }
        }

        public AAnYcst(kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.compose.runtime.HUwff hUwff, androidx.compose.runtime.MNBnd mNBnd, Ref.ObjectRef objectRef, View view) {
            this.njNibPNp = qLaNltKD;
            this.vo5p9AUA = hUwff;
            this.gmzPK = mNBnd;
            this.zYD7SXW6 = objectRef;
            this.xINpNt2d = view;
        }

        @Override // androidx.lifecycle.XR9Xco
        public void onStateChanged(androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
            int i10 = MY3jR.eszJ2B0a[mY3jR.ordinal()];
            if (i10 == 1) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.njNibPNp, null, kotlinx.coroutines.CWlPQz9u.UNDISPATCHED, new C0533AAnYcst(this.zYD7SXW6, this.gmzPK, rkdvoZ, this, this.xINpNt2d, null), 1, null);
                return;
            }
            if (i10 == 2) {
                androidx.compose.runtime.HUwff hUwff = this.vo5p9AUA;
                if (hUwff != null) {
                    hUwff.eLbhX59K();
                }
                this.gmzPK.u4hrVG5i();
                return;
            }
            if (i10 == 3) {
                this.gmzPK.qCP0O();
            } else {
                if (i10 != 4) {
                    return;
                }
                this.gmzPK.kOOHmYh();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContentObserver {
        public final /* synthetic */ kotlinx.coroutines.channels.W7Cnq5 eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(kotlinx.coroutines.channels.W7Cnq5 w7Cnq5, Handler handler) {
            super(handler);
            this.eszJ2B0a = w7Cnq5;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10, Uri uri) {
            this.eszJ2B0a.eLbhX59K(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Uri $animationScaleUri;
        final /* synthetic */ Context $applicationContext;
        final /* synthetic */ kotlinx.coroutines.channels.W7Cnq5 $channel;
        final /* synthetic */ LNd998w $contentObserver;
        final /* synthetic */ ContentResolver $resolver;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ContentResolver contentResolver, Uri uri, LNd998w lNd998w, kotlinx.coroutines.channels.W7Cnq5 w7Cnq5, Context context, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$resolver = contentResolver;
            this.$animationScaleUri = uri;
            this.$contentObserver = lNd998w;
            this.$channel = w7Cnq5;
            this.$applicationContext = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$resolver, this.$animationScaleUri, this.$contentObserver, this.$channel, this.$applicationContext, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0054  */
        /* JADX WARN: Code duplicated, block: B:21:0x0055  */
        /* JADX WARN: Code duplicated, block: B:24:0x0060 A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0016, B:18:0x0048, B:22:0x0058, B:24:0x0060, B:14:0x002d, B:17:0x0042), top: B:31:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:27:0x0082  */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x007f, code lost:
        
            if (r4.emit(r9, r8) == r0) goto L26;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007f -> B:8:0x0019). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L31
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                java.lang.Object r1 = r8.L$1
                kotlinx.coroutines.channels.HicDZW r1 = (kotlinx.coroutines.channels.HicDZW) r1
                java.lang.Object r4 = r8.L$0
                kotlinx.coroutines.flow.JQAVH r4 = (kotlinx.coroutines.flow.JQAVH) r4
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L1b
            L19:
                r9 = r4
                goto L48
            L1b:
                r9 = move-exception
                goto L8c
            L1d:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L25:
                java.lang.Object r1 = r8.L$1
                kotlinx.coroutines.channels.HicDZW r1 = (kotlinx.coroutines.channels.HicDZW) r1
                java.lang.Object r4 = r8.L$0
                kotlinx.coroutines.flow.JQAVH r4 = (kotlinx.coroutines.flow.JQAVH) r4
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L1b
                goto L58
            L31:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.L$0
                kotlinx.coroutines.flow.JQAVH r9 = (kotlinx.coroutines.flow.JQAVH) r9
                android.content.ContentResolver r1 = r8.$resolver
                android.net.Uri r4 = r8.$animationScaleUri
                r5 = 0
                androidx.compose.ui.platform.JmDWKvbs$LNd998w r6 = r8.$contentObserver
                r1.registerContentObserver(r4, r5, r6)
                kotlinx.coroutines.channels.W7Cnq5 r1 = r8.$channel     // Catch: java.lang.Throwable -> L1b
                kotlinx.coroutines.channels.HicDZW r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1b
            L48:
                r8.L$0 = r9     // Catch: java.lang.Throwable -> L1b
                r8.L$1 = r1     // Catch: java.lang.Throwable -> L1b
                r8.label = r3     // Catch: java.lang.Throwable -> L1b
                java.lang.Object r4 = r1.eszJ2B0a(r8)     // Catch: java.lang.Throwable -> L1b
                if (r4 != r0) goto L55
                goto L81
            L55:
                r7 = r4
                r4 = r9
                r9 = r7
            L58:
                java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L1b
                boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L1b
                if (r9 == 0) goto L82
                r1.next()     // Catch: java.lang.Throwable -> L1b
                android.content.Context r9 = r8.$applicationContext     // Catch: java.lang.Throwable -> L1b
                android.content.ContentResolver r9 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L1b
                java.lang.String r5 = "animator_duration_scale"
                r6 = 1065353216(0x3f800000, float:1.0)
                float r9 = android.provider.Settings.Global.getFloat(r9, r5, r6)     // Catch: java.lang.Throwable -> L1b
                java.lang.Float r9 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r9)     // Catch: java.lang.Throwable -> L1b
                r8.L$0 = r4     // Catch: java.lang.Throwable -> L1b
                r8.L$1 = r1     // Catch: java.lang.Throwable -> L1b
                r8.label = r2     // Catch: java.lang.Throwable -> L1b
                java.lang.Object r9 = r4.emit(r9, r8)     // Catch: java.lang.Throwable -> L1b
                if (r9 != r0) goto L19
            L81:
                return r0
            L82:
                android.content.ContentResolver r9 = r8.$resolver
                androidx.compose.ui.platform.JmDWKvbs$LNd998w r0 = r8.$contentObserver
                r9.unregisterContentObserver(r0)
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            L8c:
                android.content.ContentResolver r0 = r8.$resolver
                androidx.compose.ui.platform.JmDWKvbs$LNd998w r1 = r8.$contentObserver
                r0.unregisterContentObserver(r1)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.JmDWKvbs.RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, androidx.compose.ui.platform.IvVqPzQ] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r10v3, types: [kotlin.coroutines.CoroutineContext] */
    public static final androidx.compose.runtime.MNBnd aXYSYCVY(View view, CoroutineContext coroutineContext, androidx.lifecycle.VI3TfJlk vI3TfJlk) {
        androidx.compose.runtime.HUwff hUwff;
        if (coroutineContext.get(ContinuationInterceptor.INSTANCE) == null || coroutineContext.get(androidx.compose.runtime.D4KLUvX.eLbhX59K) == null) {
            coroutineContext = YcaGN.ca3iT.eszJ2B0a().plus(coroutineContext);
        }
        androidx.compose.runtime.D4KLUvX d4KLUvX = (androidx.compose.runtime.D4KLUvX) coroutineContext.get(androidx.compose.runtime.D4KLUvX.eLbhX59K);
        if (d4KLUvX != null) {
            androidx.compose.runtime.HUwff hUwff2 = new androidx.compose.runtime.HUwff(d4KLUvX);
            hUwff2.aXYSYCVY();
            hUwff = hUwff2;
        } else {
            hUwff = null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        androidx.compose.ui.VVpVRy vVpVRy = (androidx.compose.ui.VVpVRy) coroutineContext.get(androidx.compose.ui.VVpVRy.zDWsfFRp);
        ?? r10 = vVpVRy;
        if (vVpVRy == null) {
            ?? ivVqPzQ = new IvVqPzQ();
            objectRef.element = ivVqPzQ;
            r10 = ivVqPzQ;
        }
        CoroutineContext coroutineContextPlus = coroutineContext.plus(hUwff != null ? hUwff : EmptyCoroutineContext.INSTANCE).plus(r10);
        androidx.compose.runtime.MNBnd mNBnd = new androidx.compose.runtime.MNBnd(coroutineContextPlus);
        mNBnd.qCP0O();
        kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = kotlinx.coroutines.YcaGN.eszJ2B0a(coroutineContextPlus);
        if (vI3TfJlk == null) {
            androidx.lifecycle.RkdvoZ rkdvoZEszJ2B0a = androidx.lifecycle.ROakya.eszJ2B0a(view);
            vI3TfJlk = rkdvoZEszJ2B0a != null ? rkdvoZEszJ2B0a.getLifecycle() : null;
        }
        if (vI3TfJlk != null) {
            view.addOnAttachStateChangeListener(new MY3jR(view, mNBnd));
            vI3TfJlk.eszJ2B0a(new AAnYcst(qLaNltKDEszJ2B0a, hUwff, mNBnd, objectRef, view));
            return mNBnd;
        }
        hery3p.MY3jR.eLbhX59K("ViewTreeLifecycleOwner not found from " + view);
        throw new KotlinNothingValueException();
    }

    public static final View dUI84(View view) {
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            if (view2.getId() == 16908290) {
                break;
            }
            parent = view2.getParent();
            view = view2;
        }
        return view;
    }

    public static /* synthetic */ androidx.compose.runtime.MNBnd eLbhX59K(View view, CoroutineContext coroutineContext, androidx.lifecycle.VI3TfJlk vI3TfJlk, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i10 & 2) != 0) {
            vI3TfJlk = null;
        }
        return aXYSYCVY(view, coroutineContext, vI3TfJlk);
    }

    public static final kotlinx.coroutines.flow.CWlPQz9u ivfTYNl(Context context) {
        kotlinx.coroutines.flow.CWlPQz9u cWlPQz9u;
        Map map = eszJ2B0a;
        synchronized (map) {
            try {
                Object objAkPTh9t = map.get(context);
                if (objAkPTh9t == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    kotlinx.coroutines.channels.W7Cnq5 w7Cnq5AXYSYCVY = kotlinx.coroutines.channels.JQAVH.aXYSYCVY(-1, null, null, 6, null);
                    objAkPTh9t = kotlinx.coroutines.flow.Lx1jI.akPTh9t(kotlinx.coroutines.flow.Lx1jI.egsKh(new RFQ3AA8(contentResolver, uriFor, new LNd998w(w7Cnq5AXYSYCVY, p4g65ppv.HicDZW.eszJ2B0a(Looper.getMainLooper())), w7Cnq5AXYSYCVY, context, null)), kotlinx.coroutines.YcaGN.aXYSYCVY(), kotlinx.coroutines.flow.UvR31Td.MY3jR.aXYSYCVY(kotlinx.coroutines.flow.UvR31Td.eszJ2B0a, 0L, 0L, 3, null), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    map.put(context, objAkPTh9t);
                }
                cWlPQz9u = (kotlinx.coroutines.flow.CWlPQz9u) objAkPTh9t;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cWlPQz9u;
    }

    public static final androidx.compose.runtime.MNBnd oZ7qYn(View view) {
        if (!view.isAttachedToWindow()) {
            hery3p.MY3jR.aXYSYCVY("Cannot locate windowRecomposer; View " + view + " is not attached to a window");
        }
        View viewDUI84 = dUI84(view);
        androidx.compose.runtime.O5Z56VT6 o5z56vt6Osx7Pl0E = osx7Pl0E(viewDUI84);
        if (o5z56vt6Osx7Pl0E == null) {
            return WEiZIW.eszJ2B0a.eszJ2B0a(viewDUI84);
        }
        if (o5z56vt6Osx7Pl0E instanceof androidx.compose.runtime.MNBnd) {
            return (androidx.compose.runtime.MNBnd) o5z56vt6Osx7Pl0E;
        }
        throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
    }

    public static final androidx.compose.runtime.O5Z56VT6 osx7Pl0E(View view) {
        Object tag = view.getTag(androidx.compose.ui.SFMiYa.androidx_compose_ui_view_composition_context);
        if (tag instanceof androidx.compose.runtime.O5Z56VT6) {
            return (androidx.compose.runtime.O5Z56VT6) tag;
        }
        return null;
    }

    public static final void rjljd6i(View view, androidx.compose.runtime.O5Z56VT6 o5z56vt6) {
        view.setTag(androidx.compose.ui.SFMiYa.androidx_compose_ui_view_composition_context, o5z56vt6);
    }

    public static final androidx.compose.runtime.O5Z56VT6 zDWsfFRp(View view) {
        androidx.compose.runtime.O5Z56VT6 o5z56vt6Osx7Pl0E = osx7Pl0E(view);
        if (o5z56vt6Osx7Pl0E != null) {
            return o5z56vt6Osx7Pl0E;
        }
        for (ViewParent parent = view.getParent(); o5z56vt6Osx7Pl0E == null && (parent instanceof View); parent = parent.getParent()) {
            o5z56vt6Osx7Pl0E = osx7Pl0E((View) parent);
        }
        return o5z56vt6Osx7Pl0E;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements View.OnAttachStateChangeListener {
        public final /* synthetic */ View njNibPNp;
        public final /* synthetic */ androidx.compose.runtime.MNBnd vo5p9AUA;

        public MY3jR(View view, androidx.compose.runtime.MNBnd mNBnd) {
            this.njNibPNp = view;
            this.vo5p9AUA = mNBnd;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.njNibPNp.removeOnAttachStateChangeListener(this);
            this.vo5p9AUA.kOOHmYh();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
