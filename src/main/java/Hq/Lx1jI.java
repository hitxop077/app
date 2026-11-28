package Hq;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Field;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import okhttp3.Call;
import okhttp3.Dispatcher;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import p090cr.Kuh1mAB7;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class Lx1jI {
    public static final boolean aXYSYCVY;
    public static final String eLbhX59K;
    public static final TimeZone eszJ2B0a;

    static {
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        Intrinsics.checkNotNull(timeZone);
        eszJ2B0a = timeZone;
        aXYSYCVY = false;
        String name = OkHttpClient.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        eLbhX59K = StringsKt.removeSuffix(StringsKt.removePrefix(name, (CharSequence) "okhttp3."), (CharSequence) "Client");
    }

    public static final Headers bsO5Vo(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Headers.Builder builder = new Headers.Builder();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Oq.LNd998w lNd998w = (Oq.LNd998w) it2.next();
            builder.addLenient$okhttp(lNd998w.eszJ2B0a().utf8(), lNd998w.aXYSYCVY().utf8());
        }
        return builder.build();
    }

    public static final String c1pvtY(long j10) {
        String hexString = Long.toHexString(j10);
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        return hexString;
    }

    public static final int dUI84(String name, long j10, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j10 < 0) {
            throw new IllegalStateException((name + " < 0").toString());
        }
        long millis = unit.toMillis(j10);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException((name + " too large").toString());
        }
        if (millis != 0 || j10 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException((name + " too small").toString());
    }

    public static final String eImdmIyv(HttpUrl httpUrl, boolean z10) {
        String strHost;
        Intrinsics.checkNotNullParameter(httpUrl, "<this>");
        if (StringsKt.contains$default((CharSequence) httpUrl.host(), (CharSequence) SFMiYa.COLON, false, 2, (Object) null)) {
            strHost = '[' + httpUrl.host() + ']';
        } else {
            strHost = httpUrl.host();
        }
        if (!z10 && httpUrl.port() == HttpUrl.INSTANCE.defaultPort(httpUrl.scheme())) {
            return strHost;
        }
        return strHost + ':' + httpUrl.port();
    }

    public static final EventListener.Factory eLbhX59K(final EventListener eventListener) {
        Intrinsics.checkNotNullParameter(eventListener, "<this>");
        return new EventListener.Factory() { // from class: Hq.HicDZW
            @Override // okhttp3.EventListener.Factory
            public final EventListener create(Call call) {
                return Lx1jI.zDWsfFRp(eventListener, call);
            }
        };
    }

    public static final List eTQUrp(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        if (list.size() == 1) {
            List listSingletonList = Collections.singletonList(list.get(0));
            Intrinsics.checkNotNullExpressionValue(listSingletonList, "singletonList(...)");
            return listSingletonList;
        }
        Object[] array = list.toArray();
        Intrinsics.checkNotNullExpressionValue(array, "toArray(...)");
        List listUnmodifiableList = Collections.unmodifiableList(ArraysKt.asList(array));
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(...)");
        Intrinsics.checkNotNull(listUnmodifiableList, "null cannot be cast to non-null type kotlin.collections.List<T of okhttp3.internal._UtilJvmKt.toImmutableList>");
        return listUnmodifiableList;
    }

    public static final void ivfTYNl(Dispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "<this>");
        if (aXYSYCVY && Thread.holdsLock(dispatcher)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + dispatcher);
        }
    }

    public static final boolean jAM6dcNA(Kuh1mAB7 kuh1mAB7, int i10, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(kuh1mAB7, "<this>");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jZDWsfFRp = kuh1mAB7.timeout().osx7Pl0E() ? kuh1mAB7.timeout().zDWsfFRp() - jNanoTime : Long.MAX_VALUE;
        kuh1mAB7.timeout().ivfTYNl(Math.min(jZDWsfFRp, timeUnit.toNanos(i10)) + jNanoTime);
        try {
            p090cr.N1vNRFSd n1vNRFSd = new p090cr.N1vNRFSd();
            while (kuh1mAB7.read(n1vNRFSd, 8192L) != -1) {
                n1vNRFSd.eszJ2B0a();
            }
            if (jZDWsfFRp == LongCompanionObject.MAX_VALUE) {
                kuh1mAB7.timeout().aXYSYCVY();
                return true;
            }
            kuh1mAB7.timeout().ivfTYNl(jNanoTime + jZDWsfFRp);
            return true;
        } catch (InterruptedIOException unused) {
            if (jZDWsfFRp == LongCompanionObject.MAX_VALUE) {
                kuh1mAB7.timeout().aXYSYCVY();
                return false;
            }
            kuh1mAB7.timeout().ivfTYNl(jNanoTime + jZDWsfFRp);
            return false;
        } catch (Throwable th2) {
            if (jZDWsfFRp == LongCompanionObject.MAX_VALUE) {
                kuh1mAB7.timeout().aXYSYCVY();
            } else {
                kuh1mAB7.timeout().ivfTYNl(jNanoTime + jZDWsfFRp);
            }
            throw th2;
        }
    }

    public static /* synthetic */ String mK94T(HttpUrl httpUrl, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return eImdmIyv(httpUrl, z10);
    }

    public static final Object mTWLV(Object instance, Class fieldType, String fieldName) throws IllegalAccessException {
        Object objMTWLV;
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(fieldType, "fieldType");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Class<?> superclass = instance.getClass();
        while (true) {
            Object objCast = null;
            if (Intrinsics.areEqual(superclass, Object.class)) {
                if (Intrinsics.areEqual(fieldName, "delegate") || (objMTWLV = mTWLV(instance, Object.class, "delegate")) == null) {
                    return null;
                }
                return mTWLV(objMTWLV, fieldType, fieldName);
            }
            try {
                Field declaredField = superclass.getDeclaredField(fieldName);
                declaredField.setAccessible(true);
                Object obj = declaredField.get(instance);
                if (fieldType.isInstance(obj)) {
                    objCast = fieldType.cast(obj);
                }
                return objCast;
            } catch (NoSuchFieldException unused) {
                superclass = superclass.getSuperclass();
                Intrinsics.checkNotNullExpressionValue(superclass, "getSuperclass(...)");
            }
        }
    }

    public static final List n84TFkA9(Headers headers) {
        Intrinsics.checkNotNullParameter(headers, "<this>");
        IntRange intRangeUntil = RangesKt.until(0, headers.size());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it2 = intRangeUntil.iterator();
        while (it2.hasNext()) {
            int iNextInt = ((IntIterator) it2).nextInt();
            arrayList.add(new Oq.LNd998w(headers.name(iNextInt), headers.value(iNextInt)));
        }
        return arrayList;
    }

    public static final List nyeBEo(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return CollectionsKt.emptyList();
        }
        if (objArr.length == 1) {
            List listSingletonList = Collections.singletonList(objArr[0]);
            Intrinsics.checkNotNullExpressionValue(listSingletonList, "singletonList(...)");
            return listSingletonList;
        }
        List listUnmodifiableList = Collections.unmodifiableList(ArraysKt.asList((Object[]) objArr.clone()));
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(...)");
        return listUnmodifiableList;
    }

    public static final int oZ7qYn(String name, long j10) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (Duration.m1835isNegativeimpl(j10)) {
            throw new IllegalStateException((name + " < 0").toString());
        }
        long jM1820getInWholeMillisecondsimpl = Duration.m1820getInWholeMillisecondsimpl(j10);
        if (jM1820getInWholeMillisecondsimpl > 2147483647L) {
            throw new IllegalArgumentException((name + " too large").toString());
        }
        if (jM1820getInWholeMillisecondsimpl != 0 || !Duration.m1836isPositiveimpl(j10)) {
            return (int) jM1820getInWholeMillisecondsimpl;
        }
        throw new IllegalArgumentException((name + " too small").toString());
    }

    public static final boolean osx7Pl0E(HttpUrl httpUrl, HttpUrl other) {
        Intrinsics.checkNotNullParameter(httpUrl, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.areEqual(httpUrl.host(), other.host()) && httpUrl.port() == other.port() && Intrinsics.areEqual(httpUrl.scheme(), other.scheme());
    }

    public static final Thread oyaOvpOs(String str, boolean z10, Runnable runnable) {
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(z10);
        return thread;
    }

    public static final long q1ORKN(Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        String str = response.headers().get("Content-Length");
        if (str != null) {
            return GU39Hcg.wtGiK9b(str, -1L);
        }
        return -1L;
    }

    public static final String qLLw0g(String format, Object... args) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
        String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final void rJCQt16(p090cr.W7Cnq5 w7Cnq5) {
        Intrinsics.checkNotNullParameter(w7Cnq5, "<this>");
        while (!w7Cnq5.d3penA()) {
            w7Cnq5.skip(w7Cnq5.zDWsfFRp().size());
        }
    }

    public static final void rjljd6i(Socket socket) {
        Intrinsics.checkNotNullParameter(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e10) {
            throw e10;
        } catch (RuntimeException e11) {
            if (!Intrinsics.areEqual(e11.getMessage(), "bio == null")) {
                throw e11;
            }
        } catch (Exception unused) {
        }
    }

    public static final ThreadFactory rtsRj(final String name, final boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new ThreadFactory() { // from class: Hq.JQAVH
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return Lx1jI.oyaOvpOs(name, z10, runnable);
            }
        };
    }

    public static final String sMxPLer(int i10) {
        String hexString = Integer.toHexString(i10);
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        return hexString;
    }

    public static final List uTIfLNK0(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return nyeBEo(elements);
    }

    public static final boolean uYRSwDm(Socket socket, p090cr.W7Cnq5 source) {
        Intrinsics.checkNotNullParameter(socket, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !source.d3penA();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public static final Charset yxejkub(p090cr.W7Cnq5 w7Cnq5, Charset charset) {
        Intrinsics.checkNotNullParameter(w7Cnq5, "<this>");
        Intrinsics.checkNotNullParameter(charset, "default");
        int iMpAwBV = w7Cnq5.mpAwBV(GU39Hcg.uTIfLNK0());
        if (iMpAwBV == -1) {
            return charset;
        }
        if (iMpAwBV == 0) {
            return Charsets.UTF_8;
        }
        if (iMpAwBV == 1) {
            return Charsets.UTF_16BE;
        }
        if (iMpAwBV == 2) {
            return Charsets.INSTANCE.UTF32_LE();
        }
        if (iMpAwBV == 3) {
            return Charsets.UTF_16LE;
        }
        if (iMpAwBV == 4) {
            return Charsets.INSTANCE.UTF32_BE();
        }
        throw new AssertionError();
    }

    public static final EventListener zDWsfFRp(EventListener eventListener, Call it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return eventListener;
    }

    public static final boolean zPJpxWz(Kuh1mAB7 kuh1mAB7, int i10, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(kuh1mAB7, "<this>");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        try {
            return jAM6dcNA(kuh1mAB7, i10, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }
}
