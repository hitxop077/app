package kotlinx.serialization.json.internal;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.DeepRecursiveFunction;
import kotlin.DeepRecursiveKt;
import kotlin.DeepRecursiveScope;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class CWlPQz9u {
    public final boolean aXYSYCVY;
    public final boolean eLbhX59K;
    public final kotlinx.serialization.json.internal.MY3jR eszJ2B0a;
    public int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CWlPQz9u.this.oZ7qYn(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RestrictedSuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                DeepRecursiveScope deepRecursiveScope = (DeepRecursiveScope) this.L$0;
                byte bFk0tr = CWlPQz9u.this.eszJ2B0a.fk0tr();
                if (bFk0tr == 1) {
                    return CWlPQz9u.this.zPJpxWz(true);
                }
                if (bFk0tr == 0) {
                    return CWlPQz9u.this.zPJpxWz(false);
                }
                if (bFk0tr != 6) {
                    if (bFk0tr == 8) {
                        return CWlPQz9u.this.osx7Pl0E();
                    }
                    kotlinx.serialization.json.internal.MY3jR.mK94T(CWlPQz9u.this.eszJ2B0a, "Can't begin reading element, unexpected token", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                CWlPQz9u cWlPQz9u = CWlPQz9u.this;
                this.label = 1;
                obj = cWlPQz9u.oZ7qYn(deepRecursiveScope, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (JsonElement) obj;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(DeepRecursiveScope<Unit, JsonElement> deepRecursiveScope, Unit unit, Continuation<? super JsonElement> continuation) {
            MY3jR mY3jR = CWlPQz9u.this.new MY3jR(continuation);
            mY3jR.L$0 = deepRecursiveScope;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }
    }

    public CWlPQz9u(Db.W7Cnq5 configuration, kotlinx.serialization.json.internal.MY3jR lexer) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        this.eszJ2B0a = lexer;
        this.aXYSYCVY = configuration.rJCQt16();
        this.eLbhX59K = configuration.zDWsfFRp();
    }

    public final JsonElement dUI84() {
        return (JsonElement) DeepRecursiveKt.invoke(new DeepRecursiveFunction(new MY3jR(null)), Unit.INSTANCE);
    }

    public final JsonElement ivfTYNl() {
        byte bFk0tr = this.eszJ2B0a.fk0tr();
        if (bFk0tr == 1) {
            return zPJpxWz(true);
        }
        if (bFk0tr == 0) {
            return zPJpxWz(false);
        }
        if (bFk0tr == 6) {
            int i10 = this.zDWsfFRp + 1;
            this.zDWsfFRp = i10;
            JsonElement jsonElementDUI84 = i10 == 200 ? dUI84() : rjljd6i();
            this.zDWsfFRp--;
            return jsonElementDUI84;
        }
        if (bFk0tr == 8) {
            return osx7Pl0E();
        }
        kotlinx.serialization.json.internal.MY3jR.mK94T(this.eszJ2B0a, "Cannot read Json element because of unexpected " + kotlinx.serialization.json.internal.AAnYcst.eLbhX59K(bFk0tr), 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0070  */
    /* JADX WARN: Code duplicated, block: B:22:0x0077  */
    /* JADX WARN: Code duplicated, block: B:25:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00af  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0096 -> B:27:0x00a0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object oZ7qYn(kotlin.DeepRecursiveScope r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.CWlPQz9u.oZ7qYn(kotlin.DeepRecursiveScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final JsonElement osx7Pl0E() {
        byte bQLLw0g = this.eszJ2B0a.qLLw0g();
        if (this.eszJ2B0a.fk0tr() == 4) {
            kotlinx.serialization.json.internal.MY3jR.mK94T(this.eszJ2B0a, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        ArrayList arrayList = new ArrayList();
        while (this.eszJ2B0a.osx7Pl0E()) {
            arrayList.add(ivfTYNl());
            bQLLw0g = this.eszJ2B0a.qLLw0g();
            if (bQLLw0g != 4) {
                kotlinx.serialization.json.internal.MY3jR mY3jR = this.eszJ2B0a;
                boolean z10 = bQLLw0g == 9;
                int i10 = mY3jR.eszJ2B0a;
                if (!z10) {
                    kotlinx.serialization.json.internal.MY3jR.mK94T(mY3jR, "Expected end of the array or comma", i10, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        if (bQLLw0g == 8) {
            this.eszJ2B0a.q1ORKN((byte) 9);
        } else if (bQLLw0g == 4) {
            if (!this.eLbhX59K) {
                AliKj1I.dUI84(this.eszJ2B0a, "array");
                throw new KotlinNothingValueException();
            }
            this.eszJ2B0a.q1ORKN((byte) 9);
        }
        return new JsonArray(arrayList);
    }

    public final JsonElement rjljd6i() {
        byte bQ1ORKN = this.eszJ2B0a.q1ORKN((byte) 6);
        if (this.eszJ2B0a.fk0tr() == 4) {
            kotlinx.serialization.json.internal.MY3jR.mK94T(this.eszJ2B0a, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (this.eszJ2B0a.osx7Pl0E()) {
            String strRtsRj = this.aXYSYCVY ? this.eszJ2B0a.rtsRj() : this.eszJ2B0a.rJCQt16();
            this.eszJ2B0a.q1ORKN((byte) 5);
            linkedHashMap.put(strRtsRj, ivfTYNl());
            bQ1ORKN = this.eszJ2B0a.qLLw0g();
            if (bQ1ORKN != 4) {
                if (bQ1ORKN == 7) {
                    break;
                }
                kotlinx.serialization.json.internal.MY3jR.mK94T(this.eszJ2B0a, "Expected end of the object or comma", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
        }
        if (bQ1ORKN == 6) {
            this.eszJ2B0a.q1ORKN((byte) 7);
        } else if (bQ1ORKN == 4) {
            if (!this.eLbhX59K) {
                AliKj1I.oZ7qYn(this.eszJ2B0a, null, 1, null);
                throw new KotlinNothingValueException();
            }
            this.eszJ2B0a.q1ORKN((byte) 7);
        }
        return new JsonObject(linkedHashMap);
    }

    public final JsonPrimitive zPJpxWz(boolean z10) {
        String strRtsRj = (this.aXYSYCVY || !z10) ? this.eszJ2B0a.rtsRj() : this.eszJ2B0a.rJCQt16();
        return (z10 || !Intrinsics.areEqual(strRtsRj, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) ? new Db.XR9Xco(strRtsRj, z10, null, 4, null) : JsonNull.INSTANCE;
    }
}
