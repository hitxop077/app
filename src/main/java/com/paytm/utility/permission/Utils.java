package com.paytm.utility.permission;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class Utils {
    public static final Type eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final Gson aXYSYCVY = new Gson();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            final /* synthetic */ String $permission;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(Context context, String str, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$permission = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.$context, this.$permission, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    MY3jR mY3jR = Utils.eszJ2B0a;
                    Context context = this.$context;
                    this.label = 1;
                    obj = mY3jR.eLbhX59K(context, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                HashMap map = (HashMap) obj;
                if (map != null && map.containsKey(this.$permission)) {
                    map.remove(this.$permission);
                }
                if (map != null) {
                    p497q7.Lx1jI.aVvcBYIN(this.$context, "permissionsRequirement", Utils.aXYSYCVY.toJson(map));
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.paytm.utility.permission.Utils$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1246MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1246MY3jR(Context context, Continuation<? super C1246MY3jR> continuation) {
                super(2, continuation);
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1246MY3jR(this.$context, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Utils.eszJ2B0a.zDWsfFRp(this.$context);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super HashMap<String, Boolean>> continuation) {
                return ((C1246MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY(Context context, String permission) {
            Object objM429constructorimpl;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(permission, "permission");
            try {
                Result.Companion companion = Result.INSTANCE;
                HashMap mapIvfTYNl = ivfTYNl(context);
                boolean z10 = false;
                if (mapIvfTYNl != null && mapIvfTYNl.containsKey(permission)) {
                    z10 = true;
                }
                objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(z10));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl != null) {
                Ac.HicDZW.zDWsfFRp(thM432exceptionOrNullimpl);
                objM429constructorimpl = Boolean.TRUE;
            }
            return ((Boolean) objM429constructorimpl).booleanValue();
        }

        public final Object eLbhX59K(Context context, Continuation continuation) {
            return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C1246MY3jR(context, null), continuation);
        }

        public final HashMap ivfTYNl(Context context) {
            String strPCNha = p497q7.Lx1jI.pCNha(context, "permissionsRequirement");
            if (strPCNha == null || strPCNha.length() == 0) {
                return null;
            }
            return (HashMap) Utils.aXYSYCVY.fromJson(strPCNha, Utils.eLbhX59K);
        }

        public final void osx7Pl0E(Context context, String permission) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(permission, "permission");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new AAnYcst(context, permission, null), 2, null);
        }

        public final HashMap zDWsfFRp(Context context) {
            Object objM429constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ivfTYNl(context));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl != null) {
                Ac.HicDZW.zDWsfFRp(thM432exceptionOrNullimpl);
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            return (HashMap) objM429constructorimpl;
        }

        public MY3jR() {
        }
    }

    static {
        Type type = new TypeToken<HashMap<String, Boolean>>() { // from class: com.paytm.utility.permission.Utils$Companion$permissionMapType$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        eLbhX59K = type;
    }
}
