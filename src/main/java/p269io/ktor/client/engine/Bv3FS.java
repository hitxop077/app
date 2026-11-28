package p269io.ktor.client.engine;

import java.util.ArrayList;
import java.util.Set;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.IMpOqqn;
import kotlinx.coroutines.O0DWnU;
import p269io.ktor.client.HicDZW;
import p317ka.N1vNRFSd;
import p409na.JmXmcSi;
import p409na.ZTkvew3;
import p499qa.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Bv3FS {
    public static final MY3jR aXYSYCVY;
    public static final O0DWnU eszJ2B0a = new O0DWnU("call-context");

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(HicDZW.class);
        try {
            kTypeTypeOf = Reflection.typeOf(HicDZW.class, KTypeProjection.INSTANCE.getSTAR());
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        aXYSYCVY = new MY3jR("client-config", new p651va.MY3jR(orCreateKotlinClass, kTypeTypeOf));
    }

    public static final Object aXYSYCVY(AAnYcst aAnYcst, IDClkQ0 iDClkQ0, Continuation continuation) {
        IMpOqqn iMpOqqnEszJ2B0a = FtzTzIH2.eszJ2B0a(iDClkQ0);
        CoroutineContext coroutineContextPlus = aAnYcst.getCoroutineContext().plus(iMpOqqnEszJ2B0a).plus(eszJ2B0a);
        IDClkQ0 iDClkQ1 = (IDClkQ0) continuation.get$context().get(IDClkQ0.eTQUrp);
        if (iDClkQ1 == null) {
            return coroutineContextPlus;
        }
        iMpOqqnEszJ2B0a.q1ORKN(new VI3TfJlk(IDClkQ0.MY3jR.zDWsfFRp(iDClkQ1, true, false, new Gyx10a(iMpOqqnEszJ2B0a), 2, null)));
        return coroutineContextPlus;
    }

    public static final MY3jR eLbhX59K() {
        return aXYSYCVY;
    }

    public static final void zDWsfFRp(N1vNRFSd n1vNRFSd) {
        Set setNames = n1vNRFSd.ivfTYNl().names();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setNames) {
            if (JmXmcSi.eszJ2B0a.rJCQt16().contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            throw new ZTkvew3(arrayList.toString());
        }
    }
}
