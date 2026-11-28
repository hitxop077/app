package androidx.datastore.preferences.core;

import androidx.datastore.core.IMpOqqn;
import androidx.datastore.preferences.protobuf.H8UuVVi;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg implements IMpOqqn {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[androidx.datastore.preferences.GU39Hcg.AAnYcst.values().length];
            try {
                iArr[androidx.datastore.preferences.GU39Hcg.AAnYcst.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.datastore.preferences.GU39Hcg.AAnYcst.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.datastore.preferences.GU39Hcg.AAnYcst.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[androidx.datastore.preferences.GU39Hcg.AAnYcst.INTEGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[androidx.datastore.preferences.GU39Hcg.AAnYcst.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[androidx.datastore.preferences.GU39Hcg.AAnYcst.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[androidx.datastore.preferences.GU39Hcg.AAnYcst.STRING_SET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[androidx.datastore.preferences.GU39Hcg.AAnYcst.BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[androidx.datastore.preferences.GU39Hcg.AAnYcst.VALUE_NOT_SET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            eszJ2B0a = iArr;
        }
    }

    @Override // androidx.datastore.core.IMpOqqn
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public Object aXYSYCVY(XbU7b xbU7b, OutputStream outputStream, Continuation continuation) {
        Map mapEszJ2B0a = xbU7b.eszJ2B0a();
        androidx.datastore.preferences.XbU7b.MY3jR mY3jRYiLiUsMh = androidx.datastore.preferences.XbU7b.yiLiUsMh();
        for (Map.Entry entry : mapEszJ2B0a.entrySet()) {
            mY3jRYiLiUsMh.oyaOvpOs(((XbU7b.MY3jR) entry.getKey()).eszJ2B0a(), osx7Pl0E(entry.getValue()));
        }
        ((androidx.datastore.preferences.XbU7b) mY3jRYiLiUsMh.rjljd6i()).oZ7qYn(outputStream);
        return Unit.INSTANCE;
    }

    @Override // androidx.datastore.core.IMpOqqn
    public Object eLbhX59K(InputStream inputStream, Continuation continuation) throws androidx.datastore.core.LNd998w {
        androidx.datastore.preferences.XbU7b xbU7bEszJ2B0a = androidx.datastore.preferences.LNd998w.eszJ2B0a.eszJ2B0a(inputStream);
        RFQ3AA8 rfq3aa8AXYSYCVY = W7Cnq5.aXYSYCVY(new XbU7b.AAnYcst[0]);
        Map mapM7KrVcu = xbU7bEszJ2B0a.m7KrVcu();
        Intrinsics.checkNotNullExpressionValue(mapM7KrVcu, "preferencesProto.preferencesMap");
        for (Map.Entry entry : mapM7KrVcu.entrySet()) {
            String name = (String) entry.getKey();
            androidx.datastore.preferences.GU39Hcg value = (androidx.datastore.preferences.GU39Hcg) entry.getValue();
            GU39Hcg gU39Hcg = eszJ2B0a;
            Intrinsics.checkNotNullExpressionValue(name, "name");
            Intrinsics.checkNotNullExpressionValue(value, "value");
            gU39Hcg.zDWsfFRp(name, value, rfq3aa8AXYSYCVY);
        }
        return rfq3aa8AXYSYCVY.zDWsfFRp();
    }

    @Override // androidx.datastore.core.IMpOqqn
    /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
    public XbU7b eszJ2B0a() {
        return W7Cnq5.eszJ2B0a();
    }

    public final androidx.datastore.preferences.GU39Hcg osx7Pl0E(Object obj) {
        if (obj instanceof Boolean) {
            H8UuVVi h8UuVViRjljd6i = androidx.datastore.preferences.GU39Hcg.oFBLnx7().oyaOvpOs(((Boolean) obj).booleanValue()).rjljd6i();
            Intrinsics.checkNotNullExpressionValue(h8UuVViRjljd6i, "newBuilder().setBoolean(value).build()");
            return (androidx.datastore.preferences.GU39Hcg) h8UuVViRjljd6i;
        }
        if (obj instanceof Float) {
            H8UuVVi h8UuVViRjljd6i2 = androidx.datastore.preferences.GU39Hcg.oFBLnx7().sMxPLer(((Number) obj).floatValue()).rjljd6i();
            Intrinsics.checkNotNullExpressionValue(h8UuVViRjljd6i2, "newBuilder().setFloat(value).build()");
            return (androidx.datastore.preferences.GU39Hcg) h8UuVViRjljd6i2;
        }
        if (obj instanceof Double) {
            H8UuVVi h8UuVViRjljd6i3 = androidx.datastore.preferences.GU39Hcg.oFBLnx7().bsO5Vo(((Number) obj).doubleValue()).rjljd6i();
            Intrinsics.checkNotNullExpressionValue(h8UuVViRjljd6i3, "newBuilder().setDouble(value).build()");
            return (androidx.datastore.preferences.GU39Hcg) h8UuVViRjljd6i3;
        }
        if (obj instanceof Integer) {
            H8UuVVi h8UuVViRjljd6i4 = androidx.datastore.preferences.GU39Hcg.oFBLnx7().c1pvtY(((Number) obj).intValue()).rjljd6i();
            Intrinsics.checkNotNullExpressionValue(h8UuVViRjljd6i4, "newBuilder().setInteger(value).build()");
            return (androidx.datastore.preferences.GU39Hcg) h8UuVViRjljd6i4;
        }
        if (obj instanceof Long) {
            H8UuVVi h8UuVViRjljd6i5 = androidx.datastore.preferences.GU39Hcg.oFBLnx7().eImdmIyv(((Number) obj).longValue()).rjljd6i();
            Intrinsics.checkNotNullExpressionValue(h8UuVViRjljd6i5, "newBuilder().setLong(value).build()");
            return (androidx.datastore.preferences.GU39Hcg) h8UuVViRjljd6i5;
        }
        if (obj instanceof String) {
            H8UuVVi h8UuVViRjljd6i6 = androidx.datastore.preferences.GU39Hcg.oFBLnx7().mK94T((String) obj).rjljd6i();
            Intrinsics.checkNotNullExpressionValue(h8UuVViRjljd6i6, "newBuilder().setString(value).build()");
            return (androidx.datastore.preferences.GU39Hcg) h8UuVViRjljd6i6;
        }
        if (obj instanceof Set) {
            androidx.datastore.preferences.GU39Hcg.MY3jR mY3jROFBLnx7 = androidx.datastore.preferences.GU39Hcg.oFBLnx7();
            androidx.datastore.preferences.W7Cnq5.MY3jR mY3jRYiLiUsMh = androidx.datastore.preferences.W7Cnq5.yiLiUsMh();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            H8UuVVi h8UuVViRjljd6i7 = mY3jROFBLnx7.eTQUrp(mY3jRYiLiUsMh.oyaOvpOs((Set) obj)).rjljd6i();
            Intrinsics.checkNotNullExpressionValue(h8UuVViRjljd6i7, "newBuilder()\n           …                 .build()");
            return (androidx.datastore.preferences.GU39Hcg) h8UuVViRjljd6i7;
        }
        if (obj instanceof byte[]) {
            H8UuVVi h8UuVViRjljd6i8 = androidx.datastore.preferences.GU39Hcg.oFBLnx7().n84TFkA9(androidx.datastore.preferences.protobuf.GU39Hcg.copyFrom((byte[]) obj)).rjljd6i();
            Intrinsics.checkNotNullExpressionValue(h8UuVViRjljd6i8, "newBuilder().setBytes(By….copyFrom(value)).build()");
            return (androidx.datastore.preferences.GU39Hcg) h8UuVViRjljd6i8;
        }
        throw new IllegalStateException("PreferencesSerializer does not support type: " + obj.getClass().getName());
    }

    public final void zDWsfFRp(String str, androidx.datastore.preferences.GU39Hcg gU39Hcg, RFQ3AA8 rfq3aa8) throws androidx.datastore.core.LNd998w {
        androidx.datastore.preferences.GU39Hcg.AAnYcst aAnYcstZlPyDfl = gU39Hcg.zlPyDfl();
        switch (aAnYcstZlPyDfl == null ? -1 : MY3jR.eszJ2B0a[aAnYcstZlPyDfl.ordinal()]) {
            case -1:
                throw new androidx.datastore.core.LNd998w("Value case is null.", null, 2, null);
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                rfq3aa8.zPJpxWz(HicDZW.eszJ2B0a(str), Boolean.valueOf(gU39Hcg.jNLC3lHE()));
                return;
            case 2:
                rfq3aa8.zPJpxWz(HicDZW.zDWsfFRp(str), Float.valueOf(gU39Hcg.oqgjooY()));
                return;
            case 3:
                rfq3aa8.zPJpxWz(HicDZW.eLbhX59K(str), Double.valueOf(gU39Hcg.akPTh9t()));
                return;
            case 4:
                rfq3aa8.zPJpxWz(HicDZW.ivfTYNl(str), Integer.valueOf(gU39Hcg.htsFy()));
                return;
            case 5:
                rfq3aa8.zPJpxWz(HicDZW.osx7Pl0E(str), Long.valueOf(gU39Hcg.dhljW()));
                return;
            case 6:
                XbU7b.MY3jR mY3jRDUI84 = HicDZW.dUI84(str);
                String strPXVfQS = gU39Hcg.pXVfQS();
                Intrinsics.checkNotNullExpressionValue(strPXVfQS, "value.string");
                rfq3aa8.zPJpxWz(mY3jRDUI84, strPXVfQS);
                return;
            case 7:
                XbU7b.MY3jR mY3jROZ7qYn = HicDZW.oZ7qYn(str);
                List listHOK23P5 = gU39Hcg.baBvqf().hOK23P5();
                Intrinsics.checkNotNullExpressionValue(listHOK23P5, "value.stringSet.stringsList");
                rfq3aa8.zPJpxWz(mY3jROZ7qYn, CollectionsKt.toSet(listHOK23P5));
                return;
            case 8:
                XbU7b.MY3jR mY3jRAXYSYCVY = HicDZW.aXYSYCVY(str);
                byte[] byteArray = gU39Hcg.kOOHmYh().toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "value.bytes.toByteArray()");
                rfq3aa8.zPJpxWz(mY3jRAXYSYCVY, byteArray);
                return;
            case 9:
                throw new androidx.datastore.core.LNd998w("Value not set.", null, 2, null);
        }
    }
}
