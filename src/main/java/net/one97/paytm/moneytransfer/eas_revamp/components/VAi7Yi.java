package net.one97.paytm.moneytransfer.eas_revamp.components;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class VAi7Yi {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Pair<String, String> $displayInitialsHex;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $isImageLoaded$delegate;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $loadedUrl$delegate;
        final /* synthetic */ Function1<kf.MY3jR.N1vNRFSd, Unit> $onProfileDisplayStateChanged;
        final /* synthetic */ p713xf.W7Cnq5 $profileModel;
        final /* synthetic */ List<String> $urls;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(androidx.compose.runtime.FjjWA4N fjjWA4N, Function1<? super kf.MY3jR.N1vNRFSd, Unit> function1, List<String> list, androidx.compose.runtime.FjjWA4N fjjWA4N2, p713xf.W7Cnq5 w7Cnq5, Pair<String, String> pair, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$loadedUrl$delegate = fjjWA4N;
            this.$onProfileDisplayStateChanged = function1;
            this.$urls = list;
            this.$isImageLoaded$delegate = fjjWA4N2;
            this.$profileModel = w7Cnq5;
            this.$displayInitialsHex = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$loadedUrl$delegate, this.$onProfileDisplayStateChanged, this.$urls, this.$isImageLoaded$delegate, this.$profileModel, this.$displayInitialsHex, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String strWtGiK9b = VAi7Yi.wtGiK9b(this.$loadedUrl$delegate);
            if (strWtGiK9b != null) {
                Function1<kf.MY3jR.N1vNRFSd, Unit> function1 = this.$onProfileDisplayStateChanged;
                List<String> list = this.$urls;
                if (VAi7Yi.yxejkub(this.$isImageLoaded$delegate)) {
                    function1.invoke(new kf.MY3jR.N1vNRFSd.C1493MY3jR((String) CollectionsKt.firstOrNull((List) list), strWtGiK9b));
                }
            } else {
                Function1<kf.MY3jR.N1vNRFSd, Unit> function2 = this.$onProfileDisplayStateChanged;
                p713xf.W7Cnq5 w7Cnq5 = this.$profileModel;
                Pair<String, String> pair = this.$displayInitialsHex;
                function2.invoke(new kf.MY3jR.N1vNRFSd.AAnYcst(w7Cnq5.zDWsfFRp(), pair.getFirst(), pair.getSecond()));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $currentDrawable$delegate;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $isImageLoaded$delegate;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $loadedUrl$delegate;
        final /* synthetic */ List<String> $urls;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(List<String> list, Context context, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.runtime.FjjWA4N fjjWA4N3, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$urls = list;
            this.$context = context;
            this.$currentDrawable$delegate = fjjWA4N;
            this.$loadedUrl$delegate = fjjWA4N2;
            this.$isImageLoaded$delegate = fjjWA4N3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.runtime.FjjWA4N fjjWA4N3, Drawable drawable, String str) {
            VAi7Yi.nyeBEo(fjjWA4N, drawable);
            VAi7Yi.uYRSwDm(fjjWA4N2, str);
            VAi7Yi.mTWLV(fjjWA4N3, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.runtime.FjjWA4N fjjWA4N3) {
            VAi7Yi.nyeBEo(fjjWA4N, null);
            VAi7Yi.uYRSwDm(fjjWA4N2, null);
            VAi7Yi.mTWLV(fjjWA4N3, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$urls, this.$context, this.$currentDrawable$delegate, this.$loadedUrl$delegate, this.$isImageLoaded$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.$urls.isEmpty()) {
                net.one97.paytm.moneytransfer.eas_revamp.usecase.payeeinfo.LNd998w lNd998w = new net.one97.paytm.moneytransfer.eas_revamp.usecase.payeeinfo.LNd998w();
                ArrayList arrayList = new ArrayList(this.$urls);
                Context context = this.$context;
                final androidx.compose.runtime.FjjWA4N fjjWA4N = this.$currentDrawable$delegate;
                final androidx.compose.runtime.FjjWA4N fjjWA4N2 = this.$loadedUrl$delegate;
                final androidx.compose.runtime.FjjWA4N fjjWA4N3 = this.$isImageLoaded$delegate;
                Function2 function2 = new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.UWnL2i
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return VAi7Yi.MY3jR.invokeSuspend$lambda$0(fjjWA4N, fjjWA4N2, fjjWA4N3, (Drawable) obj2, (String) obj3);
                    }
                };
                final androidx.compose.runtime.FjjWA4N fjjWA4N4 = this.$currentDrawable$delegate;
                final androidx.compose.runtime.FjjWA4N fjjWA4N5 = this.$loadedUrl$delegate;
                final androidx.compose.runtime.FjjWA4N fjjWA4N6 = this.$isImageLoaded$delegate;
                lNd998w.aXYSYCVY(arrayList, context, function2, new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ITxD9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VAi7Yi.MY3jR.invokeSuspend$lambda$1(fjjWA4N4, fjjWA4N5, fjjWA4N6);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<Integer, Unit> $onVerifiedIconShown;
        final /* synthetic */ p713xf.W7Cnq5 $profileModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(p713xf.W7Cnq5 w7Cnq5, Function1<? super Integer, Unit> function1, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$profileModel = w7Cnq5;
            this.$onVerifiedIconShown = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$profileModel, this.$onVerifiedIconShown, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List listEszJ2B0a = this.$profileModel.eszJ2B0a().eszJ2B0a();
            if (listEszJ2B0a != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listEszJ2B0a) {
                    if (obj2 instanceof xf.N1vNRFSd.MY3jR) {
                        arrayList.add(obj2);
                    }
                }
                xf.N1vNRFSd.MY3jR mY3jR = (xf.N1vNRFSd.MY3jR) CollectionsKt.firstOrNull((List) arrayList);
                if (mY3jR != null) {
                    this.$onVerifiedIconShown.invoke(Boxing.boxInt(mY3jR.eszJ2B0a()));
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit bsO5Vo(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "bank-address");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final Unit c1pvtY(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "subheader-name-tick");
        return Unit.INSTANCE;
    }

    public static final Unit eImdmIyv(p713xf.LNd998w lNd998w, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "subheader-name");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, lNd998w.aXYSYCVY());
        return Unit.INSTANCE;
    }

    public static final Drawable eTQUrp(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (Drawable) fjjWA4N.getValue();
    }

    public static final Unit jAM6dcNA(Context context, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "profile-pic-initials");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, context.getString(net.one97.paytm.moneytransfer.XR9Xco.description_view_to_show_initials_of_user_name_when_display_image_is_not_avail));
        return Unit.INSTANCE;
    }

    public static final Unit mK94T(androidx.compose.ui.JQAVH jqavh, p713xf.W7Cnq5 w7Cnq5, Function1 function1, Function1 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        q1ORKN(jqavh, w7Cnq5, function1, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final void mTWLV(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit n84TFkA9(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "display-name-tick");
        return Unit.INSTANCE;
    }

    public static final void nyeBEo(androidx.compose.runtime.FjjWA4N fjjWA4N, Drawable drawable) {
        fjjWA4N.setValue(drawable);
    }

    public static final Unit oyaOvpOs(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "display-name");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:103:0x0215  */
    /* JADX WARN: Code duplicated, block: B:109:0x0222  */
    /* JADX WARN: Code duplicated, block: B:112:0x0229  */
    /* JADX WARN: Code duplicated, block: B:113:0x022b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0233  */
    /* JADX WARN: Code duplicated, block: B:120:0x023c  */
    /* JADX WARN: Code duplicated, block: B:123:0x027d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0289  */
    /* JADX WARN: Code duplicated, block: B:127:0x028d  */
    /* JADX WARN: Code duplicated, block: B:130:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:132:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:135:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:138:0x033f  */
    /* JADX WARN: Code duplicated, block: B:141:0x034b  */
    /* JADX WARN: Code duplicated, block: B:142:0x034f  */
    /* JADX WARN: Code duplicated, block: B:145:0x036e  */
    /* JADX WARN: Code duplicated, block: B:147:0x037c  */
    /* JADX WARN: Code duplicated, block: B:150:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:152:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:155:0x041d  */
    /* JADX WARN: Code duplicated, block: B:156:0x0420  */
    /* JADX WARN: Code duplicated, block: B:158:0x0439  */
    /* JADX WARN: Code duplicated, block: B:161:0x0458  */
    /* JADX WARN: Code duplicated, block: B:162:0x045b  */
    /* JADX WARN: Code duplicated, block: B:166:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:169:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:170:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:173:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:175:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:178:0x052f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0535  */
    /* JADX WARN: Code duplicated, block: B:184:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:186:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:190:0x0618  */
    /* JADX WARN: Code duplicated, block: B:191:0x061c  */
    /* JADX WARN: Code duplicated, block: B:193:0x0650  */
    /* JADX WARN: Code duplicated, block: B:196:0x065c  */
    /* JADX WARN: Code duplicated, block: B:197:0x0660  */
    /* JADX WARN: Code duplicated, block: B:200:0x067f  */
    /* JADX WARN: Code duplicated, block: B:202:0x068d  */
    /* JADX WARN: Code duplicated, block: B:205:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:207:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:210:0x072c  */
    /* JADX WARN: Code duplicated, block: B:215:0x073c  */
    /* JADX WARN: Code duplicated, block: B:219:0x0746  */
    /* JADX WARN: Code duplicated, block: B:221:0x076a  */
    /* JADX WARN: Code duplicated, block: B:227:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:229:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:232:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:233:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:236:0x0819  */
    /* JADX WARN: Code duplicated, block: B:238:0x0827  */
    /* JADX WARN: Code duplicated, block: B:242:0x0849  */
    /* JADX WARN: Code duplicated, block: B:244:0x0861  */
    /* JADX WARN: Code duplicated, block: B:248:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:250:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:254:0x0936  */
    /* JADX WARN: Code duplicated, block: B:258:0x0942  */
    /* JADX WARN: Code duplicated, block: B:260:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:70:0x011a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0138  */
    /* JADX WARN: Code duplicated, block: B:76:0x016a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0177  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r5v38, types: [androidx.compose.foundation.layout.BcXKTU, androidx.compose.foundation.layout.CPitRVD] */
    /* JADX WARN: Type inference failed for: r6v15, types: [boolean] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void q1ORKN(androidx.compose.ui.JQAVH jqavh, final p713xf.W7Cnq5 w7Cnq5, final Function1 onProfileDisplayStateChanged, Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        Function1 function2;
        androidx.compose.ui.JQAVH jqavh3;
        Context context;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        androidx.compose.runtime.FjjWA4N fjjWA4N;
        Object objSgXstV2;
        androidx.compose.runtime.FjjWA4N fjjWA4N2;
        Object objSgXstV3;
        androidx.compose.runtime.FjjWA4N fjjWA4N3;
        Pair pairELbhX59K;
        List listIvfTYNl;
        boolean zANB31q;
        Object objSgXstV4;
        Context context2;
        List list;
        boolean z10;
        int i13;
        boolean z11;
        boolean zMTWLV;
        Object objSgXstV5;
        ?? r14;
        Pair pair;
        androidx.compose.runtime.FjjWA4N fjjWA4N4;
        ?? r10;
        ?? r11;
        ?? r12;
        Object objSgXstV6;
        Object obj;
        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2;
        androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd;
        int iEszJ2B0a;
        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.ui.JQAVH.MY3jR mY3jR4;
        Object objSgXstV7;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        final Context context3;
        boolean zANB31q2;
        Object objSgXstV8;
        ?? r13;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Drawable drawableETQUrp;
        Object objSgXstV9;
        float f10;
        float f11;
        float f12;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        ?? r15;
        final String strELbhX59K;
        boolean zMTWLV2;
        Object objSgXstV10;
        androidx.compose.ui.text.style.AXWzg4r.MY3jR mY3jR5;
        androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR6;
        int i14;
        List listEszJ2B0a;
        p713xf.LNd998w lNd998wAXYSYCVY;
        float f13;
        int iEszJ2B0a4;
        Function0 function0EszJ2B0a4;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4;
        Function2 function2AXYSYCVY4;
        final String strELbhX59K2;
        boolean zMTWLV3;
        Object objSgXstV11;
        p713xf.LNd998w lNd998wAXYSYCVY2;
        List listEszJ2B0a2;
        Object objSgXstV12;
        final p713xf.LNd998w lNd998wELbhX59K;
        final androidx.compose.ui.JQAVH jqavh4;
        int iEszJ2B0a5;
        Function0 function0EszJ2B0a5;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a5;
        Function2 function2AXYSYCVY5;
        List listEszJ2B0a3;
        boolean zANB31q3;
        Object objSgXstV13;
        Object objSgXstV14;
        Object objSgXstV15;
        Object objSgXstV16;
        final Function1 function3;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        p713xf.W7Cnq5 profileModel = w7Cnq5;
        Intrinsics.checkNotNullParameter(profileModel, "profileModel");
        Intrinsics.checkNotNullParameter(onProfileDisplayStateChanged, "onProfileDisplayStateChanged");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(486947392);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= (i10 & 64) == 0 ? sFMiYaMK94T.mTWLV(profileModel) : sFMiYaMK94T.aNB31q(profileModel) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onProfileDisplayStateChanged) ? 256 : 128;
        }
        int i16 = i11 & 8;
        if (i16 == 0) {
            if ((i10 & 3072) == 0) {
                function2 = function1;
                i12 |= sFMiYaMK94T.aNB31q(function2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(-1817318418);
                    objSgXstV16 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV16 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV16 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Eu8HaRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return VAi7Yi.uTIfLNK0(((Integer) obj2).intValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV16);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function1) objSgXstV16;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(486947392, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.ProfileSectionNew (ProfileSectionNew.kt:56)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                sFMiYaMK94T.rJCQt16(-1817315896);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1817313902);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1817311792);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                pairELbhX59K = Yc.W7Cnq5.eLbhX59K(profileModel.eszJ2B0a().aXYSYCVY());
                listIvfTYNl = profileModel.ivfTYNl();
                sFMiYaMK94T.rJCQt16(-1817299026);
                zANB31q = sFMiYaMK94T.aNB31q(listIvfTYNl) | sFMiYaMK94T.aNB31q(context);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (!zANB31q || objSgXstV4 == mY3jR.eszJ2B0a()) {
                    context2 = context;
                    objSgXstV4 = new MY3jR(listIvfTYNl, context2, fjjWA4N2, fjjWA4N3, fjjWA4N, null);
                    list = listIvfTYNl;
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    context2 = context;
                    list = listIvfTYNl;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(list, (Function2) objSgXstV4, sFMiYaMK94T, 0);
                Boolean boolValueOf = Boolean.valueOf(yxejkub(fjjWA4N));
                String strWtGiK9b = wtGiK9b(fjjWA4N3);
                sFMiYaMK94T.rJCQt16(-1817276081);
                if ((i12 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zANB31q4 = z10 | sFMiYaMK94T.aNB31q(list);
                i13 = i12 & 112;
                if (i13 != 32 || ((i12 & 64) != 0 && sFMiYaMK94T.aNB31q(profileModel))) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zMTWLV = zANB31q4 | z11 | sFMiYaMK94T.mTWLV(pairELbhX59K);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (!zMTWLV || objSgXstV5 == mY3jR.eszJ2B0a()) {
                    r14 = 0;
                    pair = pairELbhX59K;
                    fjjWA4N4 = fjjWA4N;
                    objSgXstV5 = new AAnYcst(fjjWA4N3, onProfileDisplayStateChanged, list, fjjWA4N4, profileModel, pair, null);
                    profileModel = profileModel;
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    r14 = 0;
                    pair = pairELbhX59K;
                    fjjWA4N4 = fjjWA4N;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.osx7Pl0E(boolValueOf, strWtGiK9b, (Function2) objSgXstV5, sFMiYaMK94T, r14);
                List listEszJ2B0a4 = profileModel.eszJ2B0a().eszJ2B0a();
                sFMiYaMK94T.rJCQt16(-1817253102);
                if (i13 != 32 || ((i12 & 64) != 0 && sFMiYaMK94T.aNB31q(profileModel))) {
                    r10 = 1;
                } else {
                    r10 = r14;
                }
                if ((i12 & 7168) == 2048) {
                    r11 = 1;
                } else {
                    r11 = r14;
                }
                r12 = r10 | r11;
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (r12 == 0 || objSgXstV6 == mY3jR.eszJ2B0a()) {
                    obj = null;
                    objSgXstV6 = new RFQ3AA8(profileModel, function2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                } else {
                    obj = null;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(listEszJ2B0a4, (Function2) objSgXstV6, sFMiYaMK94T, r14);
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, obj);
                mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI84 = mY3jR2.dUI84();
                n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), aAnYcstDUI84, sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r14);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
                mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(48)), r11p5ikb.GU39Hcg.oZ7qYn());
                sFMiYaMK94T.rJCQt16(-1600469904);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                    objSgXstV7 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.S2Bdu
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VAi7Yi.rJCQt16((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a, r14, (Function1) objSgXstV7, 1, null), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor((String) pair.getFirst())), null, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), r14);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r14);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
                function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                String strZDWsfFRp = profileModel.zDWsfFRp();
                androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                long jAXYSYCVY = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor((String) pair.getSecond()));
                sFMiYaMK94T.rJCQt16(90575320);
                context3 = context2;
                zANB31q2 = sFMiYaMK94T.aNB31q(context3);
                objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (zANB31q2 || objSgXstV8 == mY3jR.eszJ2B0a()) {
                    objSgXstV8 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.WLWkA
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VAi7Yi.jAM6dcNA(context3, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                }
                sFMiYaMK94T.uYRSwDm();
                r13 = r14;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(strZDWsfFRp, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR4, r14, (Function1) objSgXstV8, 1, null), jAXYSYCVY, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3AXYSYCVY, sFMiYaMK94T, 0, 0, 65528);
                sFMiYa2 = sFMiYaMK94T;
                drawableETQUrp = eTQUrp(fjjWA4N2);
                sFMiYa2.rJCQt16(90586170);
                if (drawableETQUrp == null) {
                    f11 = 1.0f;
                } else {
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wDUI84 = p677w7.LNd998w.dUI84(drawableETQUrp, sFMiYa2, r13 == true ? 1 : 0);
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null);
                    sFMiYa2.rJCQt16(455518500);
                    objSgXstV9 = sFMiYa2.sgXstV();
                    if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                        objSgXstV9 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.WGMCB1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return VAi7Yi.rtsRj((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV9);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhOsx7Pl0E3, r13, (Function1) objSgXstV9, 1, null), r11p5ikb.GU39Hcg.oZ7qYn());
                    if (yxejkub(fjjWA4N4)) {
                        f10 = 1.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    f11 = 1.0f;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wDUI84, null, androidx.compose.ui.draw.MY3jR.eszJ2B0a(jqavhEszJ2B0a2, f10), null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, sFMiYa2, 24624, 104);
                    sFMiYa2 = sFMiYa2;
                    Unit unit = Unit.INSTANCE;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                f12 = 16;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa2, 6);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYa2, 48);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, r13 == true ? 1 : 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, mY3jR4);
                function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
                function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
                r15 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                strELbhX59K = yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_payee_name, new Object[]{profileModel.eszJ2B0a().aXYSYCVY()}, sFMiYa2, r13 == true ? 1 : 0);
                androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = r15.eszJ2B0a(mY3jR4, f11, r13);
                sFMiYa2.rJCQt16(90621234);
                zMTWLV2 = sFMiYa2.mTWLV(strELbhX59K);
                objSgXstV10 = sFMiYa2.sgXstV();
                if (zMTWLV2 || objSgXstV10 == mY3jR.eszJ2B0a()) {
                    objSgXstV10 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.XxnYoM8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VAi7Yi.oyaOvpOs(strELbhX59K, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV10);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a3, r13, (Function1) objSgXstV10, 1, null);
                String strAXYSYCVY = profileModel.eszJ2B0a().aXYSYCVY();
                mY3jR5 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a;
                int iAXYSYCVY = mY3jR5.aXYSYCVY();
                androidx.compose.ui.text.ZTkvew3 zTkvew3WtGiK9b = ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).wtGiK9b();
                mY3jR6 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
                int iEszJ2B0a6 = mY3jR6.eszJ2B0a();
                i14 = Kc.AAnYcst.textNeutralStrong;
                androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYa2;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY, jqavhZDWsfFRp2, C7hy1o.uYRSwDm(i14, sFMiYa2, r13 == true ? 1 : 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a6), 0L, iAXYSYCVY, false, 1, 0, null, zTkvew3WtGiK9b, sFMiYa3, 0, 3120, 54776);
                sFMiYaMK94T = sFMiYa3;
                listEszJ2B0a = profileModel.eszJ2B0a().eszJ2B0a();
                sFMiYaMK94T.rJCQt16(90638437);
                if (listEszJ2B0a != null) {
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYaMK94T, 6);
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(18));
                    sFMiYaMK94T.rJCQt16(455570340);
                    objSgXstV15 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                        objSgXstV15 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZUn3V
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return VAi7Yi.n84TFkA9((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV15);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    BUkEd.aXYSYCVY(listEszJ2B0a, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhJAM6dcNA, r13, (Function1) objSgXstV15, 1, null), androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), null, null, null, "Verified", null, sFMiYaMK94T, 14380416, 0);
                    sFMiYaMK94T = sFMiYaMK94T;
                    Unit unit2 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                lNd998wAXYSYCVY = profileModel.aXYSYCVY();
                sFMiYaMK94T.rJCQt16(-1600368696);
                if (lNd998wAXYSYCVY != null) {
                    f13 = 4;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f13)), sFMiYaMK94T, 6);
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
                    iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r13 == true ? 1 : 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR4);
                    function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY2, mY3jR3.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
                    function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E5, mY3jR3.osx7Pl0E());
                    strELbhX59K2 = yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_upi_id, new Object[]{lNd998wAXYSYCVY}, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = r15.eszJ2B0a(mY3jR4, 1.0f, false);
                    sFMiYaMK94T.rJCQt16(455603229);
                    zMTWLV3 = sFMiYaMK94T.mTWLV(strELbhX59K2);
                    objSgXstV11 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV3 || objSgXstV11 == mY3jR.eszJ2B0a()) {
                        objSgXstV11 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.X7A0Z9c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return VAi7Yi.bsO5Vo(strELbhX59K2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV11);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYaMK94T;
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(lNd998wAXYSYCVY.aXYSYCVY(), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a4, false, (Function1) objSgXstV11, 1, null), C7hy1o.uYRSwDm(i14, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(mY3jR6.eszJ2B0a()), 0L, mY3jR5.aXYSYCVY(), false, 1, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYa4, 0, 3120, 54776);
                    sFMiYaMK94T = sFMiYa4;
                    lNd998wAXYSYCVY2 = w7Cnq5.aXYSYCVY();
                    if (lNd998wAXYSYCVY2 != null || (listEszJ2B0a2 = lNd998wAXYSYCVY2.eszJ2B0a()) == null || listEszJ2B0a2.isEmpty()) {
                        listEszJ2B0a2 = null;
                    }
                    sFMiYaMK94T.rJCQt16(455621813);
                    if (listEszJ2B0a2 != null) {
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f13)), sFMiYaMK94T, 6);
                        androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f12));
                        sFMiYaMK94T.rJCQt16(-2007784548);
                        objSgXstV12 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                            objSgXstV12 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RImouE
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return VAi7Yi.sMxPLer((androidx.compose.ui.semantics.XR9Xco) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV12);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        BUkEd.aXYSYCVY(listEszJ2B0a2, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhJAM6dcNA2, false, (Function1) objSgXstV12, 1, null), androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), null, null, null, null, null, sFMiYaMK94T, 1797504, 128);
                        sFMiYaMK94T = sFMiYaMK94T;
                        Unit unit3 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    Unit unit4 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                lNd998wELbhX59K = w7Cnq5.eLbhX59K();
                sFMiYaMK94T.rJCQt16(-1600310215);
                if (lNd998wELbhX59K != null) {
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
                    iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR4);
                    function0EszJ2B0a5 = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a5);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a5 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdAXYSYCVY3, mY3jR3.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp5, mY3jR3.dUI84());
                    function2AXYSYCVY5 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                        sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                        sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E6, mY3jR3.osx7Pl0E());
                    listEszJ2B0a3 = lNd998wELbhX59K.eszJ2B0a();
                    sFMiYaMK94T.rJCQt16(455650282);
                    if (listEszJ2B0a3 != null) {
                        androidx.compose.ui.JQAVH jqavhJAM6dcNA3 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f12));
                        sFMiYaMK94T.rJCQt16(-2007758591);
                        objSgXstV14 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                            objSgXstV14 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.KvB4f
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return VAi7Yi.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV14);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYaMK94T;
                        BUkEd.aXYSYCVY(listEszJ2B0a3, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhJAM6dcNA3, false, (Function1) objSgXstV14, 1, null), androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), null, null, null, null, androidx.compose.ui.graphics.ANa7XE.rjljd6i(C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0)), sFMiYa5, 1797504, 0);
                        sFMiYaMK94T = sFMiYa5;
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYaMK94T, 6);
                        Unit unit5 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = r15.eszJ2B0a(mY3jR4, 1.0f, false);
                    sFMiYaMK94T.rJCQt16(455682990);
                    zANB31q3 = sFMiYaMK94T.aNB31q(lNd998wELbhX59K);
                    objSgXstV13 = sFMiYaMK94T.sgXstV();
                    if (zANB31q3 || objSgXstV13 == mY3jR.eszJ2B0a()) {
                        objSgXstV13 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.B7bW3g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return VAi7Yi.eImdmIyv(lNd998wELbhX59K, (androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV13);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.SFMiYa sFMiYa6 = sFMiYaMK94T;
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(lNd998wELbhX59K.aXYSYCVY(), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a5, false, (Function1) objSgXstV13, 1, null), C7hy1o.uYRSwDm(i14, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(mY3jR6.eszJ2B0a()), 0L, mY3jR5.aXYSYCVY(), false, 1, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).oyaOvpOs(), sFMiYa6, 0, 3120, 54776);
                    sFMiYaMK94T = sFMiYa6;
                    sFMiYaMK94T.dUI84();
                    Unit unit6 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
            }
            function3 = function2;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FkAZ9SA
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return VAi7Yi.mK94T(jqavh4, w7Cnq5, onProfileDisplayStateChanged, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        function2 = function1;
        if ((i12 & 1171) == 1170) {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i16 != 0) {
                sFMiYaMK94T.rJCQt16(-1817318418);
                objSgXstV16 = sFMiYaMK94T.sgXstV();
                if (objSgXstV16 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV16 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Eu8HaRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VAi7Yi.uTIfLNK0(((Integer) obj2).intValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV16);
                }
                sFMiYaMK94T.uYRSwDm();
                function2 = (Function1) objSgXstV16;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(486947392, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.ProfileSectionNew (ProfileSectionNew.kt:56)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            sFMiYaMK94T.rJCQt16(-1817315896);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1817313902);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1817311792);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            pairELbhX59K = Yc.W7Cnq5.eLbhX59K(profileModel.eszJ2B0a().aXYSYCVY());
            listIvfTYNl = profileModel.ivfTYNl();
            sFMiYaMK94T.rJCQt16(-1817299026);
            zANB31q = sFMiYaMK94T.aNB31q(listIvfTYNl) | sFMiYaMK94T.aNB31q(context);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                context2 = context;
                objSgXstV4 = new MY3jR(listIvfTYNl, context2, fjjWA4N2, fjjWA4N3, fjjWA4N, null);
                list = listIvfTYNl;
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                context2 = context;
                objSgXstV4 = new MY3jR(listIvfTYNl, context2, fjjWA4N2, fjjWA4N3, fjjWA4N, null);
                list = listIvfTYNl;
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(list, (Function2) objSgXstV4, sFMiYaMK94T, 0);
            Boolean boolValueOf2 = Boolean.valueOf(yxejkub(fjjWA4N));
            String strWtGiK9b2 = wtGiK9b(fjjWA4N3);
            sFMiYaMK94T.rJCQt16(-1817276081);
            if ((i12 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean zANB31q5 = z10 | sFMiYaMK94T.aNB31q(list);
            i13 = i12 & 112;
            if (i13 != 32) {
                z11 = true;
            } else {
                z11 = true;
            }
            zMTWLV = zANB31q5 | z11 | sFMiYaMK94T.mTWLV(pairELbhX59K);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                r14 = 0;
                pair = pairELbhX59K;
                fjjWA4N4 = fjjWA4N;
                objSgXstV5 = new AAnYcst(fjjWA4N3, onProfileDisplayStateChanged, list, fjjWA4N4, profileModel, pair, null);
                profileModel = profileModel;
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                r14 = 0;
                pair = pairELbhX59K;
                fjjWA4N4 = fjjWA4N;
                objSgXstV5 = new AAnYcst(fjjWA4N3, onProfileDisplayStateChanged, list, fjjWA4N4, profileModel, pair, null);
                profileModel = profileModel;
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.osx7Pl0E(boolValueOf2, strWtGiK9b2, (Function2) objSgXstV5, sFMiYaMK94T, r14);
            List listEszJ2B0a5 = profileModel.eszJ2B0a().eszJ2B0a();
            sFMiYaMK94T.rJCQt16(-1817253102);
            if (i13 != 32) {
                r10 = 1;
            } else {
                r10 = 1;
            }
            if ((i12 & 7168) == 2048) {
                r11 = 1;
            } else {
                r11 = r14;
            }
            r12 = r10 | r11;
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (r12 == 0) {
                obj = null;
                objSgXstV6 = new RFQ3AA8(profileModel, function2, null);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            } else {
                obj = null;
                objSgXstV6 = new RFQ3AA8(profileModel, function2, null);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(listEszJ2B0a5, (Function2) objSgXstV6, sFMiYaMK94T, r14);
            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, obj);
            mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI85 = mY3jR2.dUI84();
            n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), aAnYcstDUI85, sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r14);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
            mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(48)), r11p5ikb.GU39Hcg.oZ7qYn());
            sFMiYaMK94T.rJCQt16(-1600469904);
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                objSgXstV7 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.S2Bdu
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return VAi7Yi.rJCQt16((androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a6, r14, (Function1) objSgXstV7, 1, null), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor((String) pair.getFirst())), null, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), r14);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r14);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp3);
            function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp7, mY3jR3.dUI84());
            function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E8, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            String strZDWsfFRp2 = profileModel.zDWsfFRp();
            androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY2 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
            long jAXYSYCVY2 = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor((String) pair.getSecond()));
            sFMiYaMK94T.rJCQt16(90575320);
            context3 = context2;
            zANB31q2 = sFMiYaMK94T.aNB31q(context3);
            objSgXstV8 = sFMiYaMK94T.sgXstV();
            if (zANB31q2) {
                objSgXstV8 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.WLWkA
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return VAi7Yi.jAM6dcNA(context3, (androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV8);
            } else {
                objSgXstV8 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.WLWkA
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return VAi7Yi.jAM6dcNA(context3, (androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV8);
            }
            sFMiYaMK94T.uYRSwDm();
            r13 = r14;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strZDWsfFRp2, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR4, r14, (Function1) objSgXstV8, 1, null), jAXYSYCVY2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3AXYSYCVY2, sFMiYaMK94T, 0, 0, 65528);
            sFMiYa2 = sFMiYaMK94T;
            drawableETQUrp = eTQUrp(fjjWA4N2);
            sFMiYa2.rJCQt16(90586170);
            if (drawableETQUrp == null) {
                f11 = 1.0f;
            } else {
                androidx.compose.ui.graphics.painter.LNd998w lNd998wDUI85 = p677w7.LNd998w.dUI84(drawableETQUrp, sFMiYa2, r13 == true ? 1 : 0);
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null);
                sFMiYa2.rJCQt16(455518500);
                objSgXstV9 = sFMiYa2.sgXstV();
                if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                    objSgXstV9 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.WGMCB1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VAi7Yi.rtsRj((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV9);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a7 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhOsx7Pl0E9, r13, (Function1) objSgXstV9, 1, null), r11p5ikb.GU39Hcg.oZ7qYn());
                if (yxejkub(fjjWA4N4)) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.0f;
                }
                f11 = 1.0f;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wDUI85, null, androidx.compose.ui.draw.MY3jR.eszJ2B0a(jqavhEszJ2B0a7, f10), null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, sFMiYa2, 24624, 104);
                sFMiYa2 = sFMiYa2;
                Unit unit7 = Unit.INSTANCE;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            f12 = 16;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa2, 6);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY4 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYa2, 48);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, r13 == true ? 1 : 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, mY3jR4);
            function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYa2.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY4, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp8, mY3jR3.dUI84());
            function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E10, mY3jR3.osx7Pl0E());
            r15 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            strELbhX59K = yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_payee_name, new Object[]{profileModel.eszJ2B0a().aXYSYCVY()}, sFMiYa2, r13 == true ? 1 : 0);
            androidx.compose.ui.JQAVH jqavhEszJ2B0a8 = r15.eszJ2B0a(mY3jR4, f11, r13);
            sFMiYa2.rJCQt16(90621234);
            zMTWLV2 = sFMiYa2.mTWLV(strELbhX59K);
            objSgXstV10 = sFMiYa2.sgXstV();
            if (zMTWLV2) {
                objSgXstV10 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.XxnYoM8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return VAi7Yi.oyaOvpOs(strELbhX59K, (androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV10);
            } else {
                objSgXstV10 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.XxnYoM8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return VAi7Yi.oyaOvpOs(strELbhX59K, (androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV10);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a8, r13, (Function1) objSgXstV10, 1, null);
            String strAXYSYCVY2 = profileModel.eszJ2B0a().aXYSYCVY();
            mY3jR5 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a;
            int iAXYSYCVY2 = mY3jR5.aXYSYCVY();
            androidx.compose.ui.text.ZTkvew3 zTkvew3WtGiK9b2 = ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).wtGiK9b();
            mY3jR6 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
            int iEszJ2B0a7 = mY3jR6.eszJ2B0a();
            i14 = Kc.AAnYcst.textNeutralStrong;
            androidx.compose.runtime.SFMiYa sFMiYa7 = sFMiYa2;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY2, jqavhZDWsfFRp4, C7hy1o.uYRSwDm(i14, sFMiYa2, r13 == true ? 1 : 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a7), 0L, iAXYSYCVY2, false, 1, 0, null, zTkvew3WtGiK9b2, sFMiYa7, 0, 3120, 54776);
            sFMiYaMK94T = sFMiYa7;
            listEszJ2B0a = profileModel.eszJ2B0a().eszJ2B0a();
            sFMiYaMK94T.rJCQt16(90638437);
            if (listEszJ2B0a != null) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYaMK94T, 6);
                androidx.compose.ui.JQAVH jqavhJAM6dcNA4 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(18));
                sFMiYaMK94T.rJCQt16(455570340);
                objSgXstV15 = sFMiYaMK94T.sgXstV();
                if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                    objSgXstV15 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZUn3V
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VAi7Yi.n84TFkA9((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV15);
                }
                sFMiYaMK94T.uYRSwDm();
                BUkEd.aXYSYCVY(listEszJ2B0a, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhJAM6dcNA4, r13, (Function1) objSgXstV15, 1, null), androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), null, null, null, "Verified", null, sFMiYaMK94T, 14380416, 0);
                sFMiYaMK94T = sFMiYaMK94T;
                Unit unit8 = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            lNd998wAXYSYCVY = profileModel.aXYSYCVY();
            sFMiYaMK94T.rJCQt16(-1600368696);
            if (lNd998wAXYSYCVY != null) {
                f13 = 4;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f13)), sFMiYaMK94T, 6);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY5 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r13 == true ? 1 : 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR4);
                function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY5, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp9, mY3jR3.dUI84());
                function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                } else {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E11, mY3jR3.osx7Pl0E());
                strELbhX59K2 = yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_upi_id, new Object[]{lNd998wAXYSYCVY}, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhEszJ2B0a9 = r15.eszJ2B0a(mY3jR4, 1.0f, false);
                sFMiYaMK94T.rJCQt16(455603229);
                zMTWLV3 = sFMiYaMK94T.mTWLV(strELbhX59K2);
                objSgXstV11 = sFMiYaMK94T.sgXstV();
                if (zMTWLV3) {
                    objSgXstV11 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.X7A0Z9c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VAi7Yi.bsO5Vo(strELbhX59K2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV11);
                } else {
                    objSgXstV11 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.X7A0Z9c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VAi7Yi.bsO5Vo(strELbhX59K2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV11);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa8 = sFMiYaMK94T;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(lNd998wAXYSYCVY.aXYSYCVY(), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a9, false, (Function1) objSgXstV11, 1, null), C7hy1o.uYRSwDm(i14, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(mY3jR6.eszJ2B0a()), 0L, mY3jR5.aXYSYCVY(), false, 1, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYa8, 0, 3120, 54776);
                sFMiYaMK94T = sFMiYa8;
                lNd998wAXYSYCVY2 = w7Cnq5.aXYSYCVY();
                if (lNd998wAXYSYCVY2 != null) {
                    listEszJ2B0a2 = null;
                } else {
                    listEszJ2B0a2 = null;
                }
                sFMiYaMK94T.rJCQt16(455621813);
                if (listEszJ2B0a2 != null) {
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f13)), sFMiYaMK94T, 6);
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA5 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f12));
                    sFMiYaMK94T.rJCQt16(-2007784548);
                    objSgXstV12 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                        objSgXstV12 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RImouE
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return VAi7Yi.sMxPLer((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV12);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    BUkEd.aXYSYCVY(listEszJ2B0a2, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhJAM6dcNA5, false, (Function1) objSgXstV12, 1, null), androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), null, null, null, null, null, sFMiYaMK94T, 1797504, 128);
                    sFMiYaMK94T = sFMiYaMK94T;
                    Unit unit9 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                Unit unit10 = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            lNd998wELbhX59K = w7Cnq5.eLbhX59K();
            sFMiYaMK94T.rJCQt16(-1600310215);
            if (lNd998wELbhX59K != null) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY6 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR4);
                function0EszJ2B0a5 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a5);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a5 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdAXYSYCVY6, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp10, mY3jR3.dUI84());
                function2AXYSYCVY5 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a5.eImdmIyv()) {
                    sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                    sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                } else {
                    sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                    sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E12, mY3jR3.osx7Pl0E());
                listEszJ2B0a3 = lNd998wELbhX59K.eszJ2B0a();
                sFMiYaMK94T.rJCQt16(455650282);
                if (listEszJ2B0a3 != null) {
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA6 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f12));
                    sFMiYaMK94T.rJCQt16(-2007758591);
                    objSgXstV14 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                        objSgXstV14 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.KvB4f
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return VAi7Yi.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV14);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.SFMiYa sFMiYa9 = sFMiYaMK94T;
                    BUkEd.aXYSYCVY(listEszJ2B0a3, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhJAM6dcNA6, false, (Function1) objSgXstV14, 1, null), androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), null, null, null, null, androidx.compose.ui.graphics.ANa7XE.rjljd6i(C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0)), sFMiYa9, 1797504, 0);
                    sFMiYaMK94T = sFMiYa9;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYaMK94T, 6);
                    Unit unit11 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a10 = r15.eszJ2B0a(mY3jR4, 1.0f, false);
                sFMiYaMK94T.rJCQt16(455682990);
                zANB31q3 = sFMiYaMK94T.aNB31q(lNd998wELbhX59K);
                objSgXstV13 = sFMiYaMK94T.sgXstV();
                if (zANB31q3) {
                    objSgXstV13 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.B7bW3g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VAi7Yi.eImdmIyv(lNd998wELbhX59K, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                } else {
                    objSgXstV13 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.B7bW3g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VAi7Yi.eImdmIyv(lNd998wELbhX59K, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa10 = sFMiYaMK94T;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(lNd998wELbhX59K.aXYSYCVY(), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a10, false, (Function1) objSgXstV13, 1, null), C7hy1o.uYRSwDm(i14, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(mY3jR6.eszJ2B0a()), 0L, mY3jR5.aXYSYCVY(), false, 1, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).oyaOvpOs(), sFMiYa10, 0, 3120, 54776);
                sFMiYaMK94T = sFMiYa10;
                sFMiYaMK94T.dUI84();
                Unit unit12 = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        } else {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i16 != 0) {
                sFMiYaMK94T.rJCQt16(-1817318418);
                objSgXstV16 = sFMiYaMK94T.sgXstV();
                if (objSgXstV16 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV16 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Eu8HaRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VAi7Yi.uTIfLNK0(((Integer) obj2).intValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV16);
                }
                sFMiYaMK94T.uYRSwDm();
                function2 = (Function1) objSgXstV16;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(486947392, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.ProfileSectionNew (ProfileSectionNew.kt:56)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            sFMiYaMK94T.rJCQt16(-1817315896);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1817313902);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1817311792);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            pairELbhX59K = Yc.W7Cnq5.eLbhX59K(profileModel.eszJ2B0a().aXYSYCVY());
            listIvfTYNl = profileModel.ivfTYNl();
            sFMiYaMK94T.rJCQt16(-1817299026);
            zANB31q = sFMiYaMK94T.aNB31q(listIvfTYNl) | sFMiYaMK94T.aNB31q(context);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                context2 = context;
                objSgXstV4 = new MY3jR(listIvfTYNl, context2, fjjWA4N2, fjjWA4N3, fjjWA4N, null);
                list = listIvfTYNl;
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                context2 = context;
                objSgXstV4 = new MY3jR(listIvfTYNl, context2, fjjWA4N2, fjjWA4N3, fjjWA4N, null);
                list = listIvfTYNl;
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(list, (Function2) objSgXstV4, sFMiYaMK94T, 0);
            Boolean boolValueOf3 = Boolean.valueOf(yxejkub(fjjWA4N));
            String strWtGiK9b3 = wtGiK9b(fjjWA4N3);
            sFMiYaMK94T.rJCQt16(-1817276081);
            if ((i12 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean zANB31q6 = z10 | sFMiYaMK94T.aNB31q(list);
            i13 = i12 & 112;
            if (i13 != 32) {
                z11 = true;
            } else {
                z11 = true;
            }
            zMTWLV = zANB31q6 | z11 | sFMiYaMK94T.mTWLV(pairELbhX59K);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                r14 = 0;
                pair = pairELbhX59K;
                fjjWA4N4 = fjjWA4N;
                objSgXstV5 = new AAnYcst(fjjWA4N3, onProfileDisplayStateChanged, list, fjjWA4N4, profileModel, pair, null);
                profileModel = profileModel;
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                r14 = 0;
                pair = pairELbhX59K;
                fjjWA4N4 = fjjWA4N;
                objSgXstV5 = new AAnYcst(fjjWA4N3, onProfileDisplayStateChanged, list, fjjWA4N4, profileModel, pair, null);
                profileModel = profileModel;
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.osx7Pl0E(boolValueOf3, strWtGiK9b3, (Function2) objSgXstV5, sFMiYaMK94T, r14);
            List listEszJ2B0a6 = profileModel.eszJ2B0a().eszJ2B0a();
            sFMiYaMK94T.rJCQt16(-1817253102);
            if (i13 != 32) {
                r10 = 1;
            } else {
                r10 = 1;
            }
            if ((i12 & 7168) == 2048) {
                r11 = 1;
            } else {
                r11 = r14;
            }
            r12 = r10 | r11;
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (r12 == 0) {
                obj = null;
                objSgXstV6 = new RFQ3AA8(profileModel, function2, null);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            } else {
                obj = null;
                objSgXstV6 = new RFQ3AA8(profileModel, function2, null);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(listEszJ2B0a6, (Function2) objSgXstV6, sFMiYaMK94T, r14);
            androidx.compose.ui.JQAVH jqavhOZ7qYn3 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, obj);
            mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI86 = mY3jR2.dUI84();
            n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), aAnYcstDUI86, sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r14);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn3);
            mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a11 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(48)), r11p5ikb.GU39Hcg.oZ7qYn());
            sFMiYaMK94T.rJCQt16(-1600469904);
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                objSgXstV7 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.S2Bdu
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return VAi7Yi.rJCQt16((androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a11, r14, (Function1) objSgXstV7, 1, null), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor((String) pair.getFirst())), null, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), r14);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r14);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp5);
            function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn3, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp12, mY3jR3.dUI84());
            function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E14, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            String strZDWsfFRp3 = profileModel.zDWsfFRp();
            androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY3 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
            long jAXYSYCVY3 = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(Color.parseColor((String) pair.getSecond()));
            sFMiYaMK94T.rJCQt16(90575320);
            context3 = context2;
            zANB31q2 = sFMiYaMK94T.aNB31q(context3);
            objSgXstV8 = sFMiYaMK94T.sgXstV();
            if (zANB31q2) {
                objSgXstV8 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.WLWkA
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return VAi7Yi.jAM6dcNA(context3, (androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV8);
            } else {
                objSgXstV8 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.WLWkA
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return VAi7Yi.jAM6dcNA(context3, (androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV8);
            }
            sFMiYaMK94T.uYRSwDm();
            r13 = r14;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strZDWsfFRp3, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR4, r14, (Function1) objSgXstV8, 1, null), jAXYSYCVY3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3AXYSYCVY3, sFMiYaMK94T, 0, 0, 65528);
            sFMiYa2 = sFMiYaMK94T;
            drawableETQUrp = eTQUrp(fjjWA4N2);
            sFMiYa2.rJCQt16(90586170);
            if (drawableETQUrp == null) {
                f11 = 1.0f;
            } else {
                androidx.compose.ui.graphics.painter.LNd998w lNd998wDUI86 = p677w7.LNd998w.dUI84(drawableETQUrp, sFMiYa2, r13 == true ? 1 : 0);
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null);
                sFMiYa2.rJCQt16(455518500);
                objSgXstV9 = sFMiYa2.sgXstV();
                if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                    objSgXstV9 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.WGMCB1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VAi7Yi.rtsRj((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV9);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a12 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhOsx7Pl0E15, r13, (Function1) objSgXstV9, 1, null), r11p5ikb.GU39Hcg.oZ7qYn());
                if (yxejkub(fjjWA4N4)) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.0f;
                }
                f11 = 1.0f;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wDUI86, null, androidx.compose.ui.draw.MY3jR.eszJ2B0a(jqavhEszJ2B0a12, f10), null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, sFMiYa2, 24624, 104);
                sFMiYa2 = sFMiYa2;
                Unit unit13 = Unit.INSTANCE;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            f12 = 16;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa2, 6);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY7 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYa2, 48);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, r13 == true ? 1 : 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E16 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, mY3jR4);
            function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYa2.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY7, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp13, mY3jR3.dUI84());
            function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E16, mY3jR3.osx7Pl0E());
            r15 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            strELbhX59K = yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_payee_name, new Object[]{profileModel.eszJ2B0a().aXYSYCVY()}, sFMiYa2, r13 == true ? 1 : 0);
            androidx.compose.ui.JQAVH jqavhEszJ2B0a13 = r15.eszJ2B0a(mY3jR4, f11, r13);
            sFMiYa2.rJCQt16(90621234);
            zMTWLV2 = sFMiYa2.mTWLV(strELbhX59K);
            objSgXstV10 = sFMiYa2.sgXstV();
            if (zMTWLV2) {
                objSgXstV10 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.XxnYoM8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return VAi7Yi.oyaOvpOs(strELbhX59K, (androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV10);
            } else {
                objSgXstV10 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.XxnYoM8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return VAi7Yi.oyaOvpOs(strELbhX59K, (androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV10);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a13, r13, (Function1) objSgXstV10, 1, null);
            String strAXYSYCVY3 = profileModel.eszJ2B0a().aXYSYCVY();
            mY3jR5 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a;
            int iAXYSYCVY3 = mY3jR5.aXYSYCVY();
            androidx.compose.ui.text.ZTkvew3 zTkvew3WtGiK9b3 = ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).wtGiK9b();
            mY3jR6 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
            int iEszJ2B0a8 = mY3jR6.eszJ2B0a();
            i14 = Kc.AAnYcst.textNeutralStrong;
            androidx.compose.runtime.SFMiYa sFMiYa11 = sFMiYa2;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY3, jqavhZDWsfFRp6, C7hy1o.uYRSwDm(i14, sFMiYa2, r13 == true ? 1 : 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a8), 0L, iAXYSYCVY3, false, 1, 0, null, zTkvew3WtGiK9b3, sFMiYa11, 0, 3120, 54776);
            sFMiYaMK94T = sFMiYa11;
            listEszJ2B0a = profileModel.eszJ2B0a().eszJ2B0a();
            sFMiYaMK94T.rJCQt16(90638437);
            if (listEszJ2B0a != null) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYaMK94T, 6);
                androidx.compose.ui.JQAVH jqavhJAM6dcNA7 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(18));
                sFMiYaMK94T.rJCQt16(455570340);
                objSgXstV15 = sFMiYaMK94T.sgXstV();
                if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                    objSgXstV15 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZUn3V
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VAi7Yi.n84TFkA9((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV15);
                }
                sFMiYaMK94T.uYRSwDm();
                BUkEd.aXYSYCVY(listEszJ2B0a, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhJAM6dcNA7, r13, (Function1) objSgXstV15, 1, null), androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), null, null, null, "Verified", null, sFMiYaMK94T, 14380416, 0);
                sFMiYaMK94T = sFMiYaMK94T;
                Unit unit14 = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            lNd998wAXYSYCVY = profileModel.aXYSYCVY();
            sFMiYaMK94T.rJCQt16(-1600368696);
            if (lNd998wAXYSYCVY != null) {
                f13 = 4;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f13)), sFMiYaMK94T, 6);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY8 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r13 == true ? 1 : 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E17 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR4);
                function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY8, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp14, mY3jR3.dUI84());
                function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                } else {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E17, mY3jR3.osx7Pl0E());
                strELbhX59K2 = yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_upi_id, new Object[]{lNd998wAXYSYCVY}, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhEszJ2B0a14 = r15.eszJ2B0a(mY3jR4, 1.0f, false);
                sFMiYaMK94T.rJCQt16(455603229);
                zMTWLV3 = sFMiYaMK94T.mTWLV(strELbhX59K2);
                objSgXstV11 = sFMiYaMK94T.sgXstV();
                if (zMTWLV3) {
                    objSgXstV11 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.X7A0Z9c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VAi7Yi.bsO5Vo(strELbhX59K2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV11);
                } else {
                    objSgXstV11 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.X7A0Z9c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VAi7Yi.bsO5Vo(strELbhX59K2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV11);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa12 = sFMiYaMK94T;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(lNd998wAXYSYCVY.aXYSYCVY(), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a14, false, (Function1) objSgXstV11, 1, null), C7hy1o.uYRSwDm(i14, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(mY3jR6.eszJ2B0a()), 0L, mY3jR5.aXYSYCVY(), false, 1, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYa12, 0, 3120, 54776);
                sFMiYaMK94T = sFMiYa12;
                lNd998wAXYSYCVY2 = w7Cnq5.aXYSYCVY();
                if (lNd998wAXYSYCVY2 != null) {
                    listEszJ2B0a2 = null;
                } else {
                    listEszJ2B0a2 = null;
                }
                sFMiYaMK94T.rJCQt16(455621813);
                if (listEszJ2B0a2 != null) {
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f13)), sFMiYaMK94T, 6);
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA8 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f12));
                    sFMiYaMK94T.rJCQt16(-2007784548);
                    objSgXstV12 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                        objSgXstV12 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.RImouE
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return VAi7Yi.sMxPLer((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV12);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    BUkEd.aXYSYCVY(listEszJ2B0a2, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhJAM6dcNA8, false, (Function1) objSgXstV12, 1, null), androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), null, null, null, null, null, sFMiYaMK94T, 1797504, 128);
                    sFMiYaMK94T = sFMiYaMK94T;
                    Unit unit15 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                Unit unit16 = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            lNd998wELbhX59K = w7Cnq5.eLbhX59K();
            sFMiYaMK94T.rJCQt16(-1600310215);
            if (lNd998wELbhX59K != null) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY9 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp15 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E18 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR4);
                function0EszJ2B0a5 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a5);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a5 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdAXYSYCVY9, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp15, mY3jR3.dUI84());
                function2AXYSYCVY5 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a5.eImdmIyv()) {
                    sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                    sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                } else {
                    sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                    sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E18, mY3jR3.osx7Pl0E());
                listEszJ2B0a3 = lNd998wELbhX59K.eszJ2B0a();
                sFMiYaMK94T.rJCQt16(455650282);
                if (listEszJ2B0a3 != null) {
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA9 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f12));
                    sFMiYaMK94T.rJCQt16(-2007758591);
                    objSgXstV14 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                        objSgXstV14 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.KvB4f
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return VAi7Yi.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV14);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.SFMiYa sFMiYa13 = sFMiYaMK94T;
                    BUkEd.aXYSYCVY(listEszJ2B0a3, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhJAM6dcNA9, false, (Function1) objSgXstV14, 1, null), androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), null, null, null, null, androidx.compose.ui.graphics.ANa7XE.rjljd6i(C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0)), sFMiYa13, 1797504, 0);
                    sFMiYaMK94T = sFMiYa13;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYaMK94T, 6);
                    Unit unit17 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a15 = r15.eszJ2B0a(mY3jR4, 1.0f, false);
                sFMiYaMK94T.rJCQt16(455682990);
                zANB31q3 = sFMiYaMK94T.aNB31q(lNd998wELbhX59K);
                objSgXstV13 = sFMiYaMK94T.sgXstV();
                if (zANB31q3) {
                    objSgXstV13 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.B7bW3g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VAi7Yi.eImdmIyv(lNd998wELbhX59K, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                } else {
                    objSgXstV13 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.B7bW3g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VAi7Yi.eImdmIyv(lNd998wELbhX59K, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa14 = sFMiYaMK94T;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(lNd998wELbhX59K.aXYSYCVY(), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a15, false, (Function1) objSgXstV13, 1, null), C7hy1o.uYRSwDm(i14, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(mY3jR6.eszJ2B0a()), 0L, mY3jR5.aXYSYCVY(), false, 1, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).oyaOvpOs(), sFMiYa14, 0, 3120, 54776);
                sFMiYaMK94T = sFMiYa14;
                sFMiYaMK94T.dUI84();
                Unit unit18 = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        }
        function3 = function2;
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FkAZ9SA
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return VAi7Yi.mK94T(jqavh4, w7Cnq5, onProfileDisplayStateChanged, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final Unit rJCQt16(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "profile-pic-initials-parent");
        return Unit.INSTANCE;
    }

    public static final Unit rtsRj(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "profile-pic-image");
        return Unit.INSTANCE;
    }

    public static final Unit sMxPLer(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "bank-image");
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(int i10) {
        return Unit.INSTANCE;
    }

    public static final void uYRSwDm(androidx.compose.runtime.FjjWA4N fjjWA4N, String str) {
        fjjWA4N.setValue(str);
    }

    public static final String wtGiK9b(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (String) fjjWA4N.getValue();
    }

    public static final boolean yxejkub(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }
}
