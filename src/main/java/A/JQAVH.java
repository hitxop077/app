package A;

import android.util.Base64;
import android.util.JsonReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p756z.ZKBAd;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class JQAVH {
    public static final I.MY3jR eszJ2B0a = new K.LNd998w().zPJpxWz(p756z.MY3jR.eszJ2B0a).qLLw0g(true).rjljd6i();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public interface MY3jR {
        Object eszJ2B0a(JsonReader jsonReader);
    }

    public static ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst bsO5Vo(JsonReader jsonReader) throws IOException {
        ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2375AAnYcst abstractC2375AAnYcstEszJ2B0a = ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "appExitInfo":
                    abstractC2375AAnYcstEszJ2B0a.aXYSYCVY(uTIfLNK0(jsonReader));
                    break;
                case "threads":
                    abstractC2375AAnYcstEszJ2B0a.osx7Pl0E(uYRSwDm(jsonReader, new MY3jR() { // from class: A.W7Cnq5
                        @Override // A.JQAVH.MY3jR
                        public final Object eszJ2B0a(JsonReader jsonReader2) {
                            return JQAVH.wtGiK9b(jsonReader2);
                        }
                    }));
                    break;
                case "signal":
                    abstractC2375AAnYcstEszJ2B0a.ivfTYNl(nyeBEo(jsonReader));
                    break;
                case "binaries":
                    abstractC2375AAnYcstEszJ2B0a.eLbhX59K(uYRSwDm(jsonReader, new MY3jR() { // from class: A.GU39Hcg
                        @Override // A.JQAVH.MY3jR
                        public final Object eszJ2B0a(JsonReader jsonReader2) {
                            return JQAVH.oyaOvpOs(jsonReader2);
                        }
                    }));
                    break;
                case "exception":
                    abstractC2375AAnYcstEszJ2B0a.zDWsfFRp(sMxPLer(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC2375AAnYcstEszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst c1pvtY(JsonReader jsonReader) throws IOException {
        ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst.AbstractC2382MY3jR abstractC2382MY3jREszJ2B0a = ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    abstractC2382MY3jREszJ2B0a.zDWsfFRp(jsonReader.nextLong());
                    break;
                case "symbol":
                    abstractC2382MY3jREszJ2B0a.osx7Pl0E(jsonReader.nextString());
                    break;
                case "pc":
                    abstractC2382MY3jREszJ2B0a.ivfTYNl(jsonReader.nextLong());
                    break;
                case "file":
                    abstractC2382MY3jREszJ2B0a.aXYSYCVY(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC2382MY3jREszJ2B0a.eLbhX59K(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC2382MY3jREszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.N1vNRFSd d3penA(JsonReader jsonReader) throws IOException {
        ZKBAd.N1vNRFSd.AAnYcst aAnYcstEszJ2B0a = ZKBAd.N1vNRFSd.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "startedAt":
                    aAnYcstEszJ2B0a.uTIfLNK0(jsonReader.nextLong());
                    break;
                case "appQualitySessionId":
                    aAnYcstEszJ2B0a.eLbhX59K(jsonReader.nextString());
                    break;
                case "identifier":
                    aAnYcstEszJ2B0a.qLLw0g(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "endedAt":
                    aAnYcstEszJ2B0a.osx7Pl0E(Long.valueOf(jsonReader.nextLong()));
                    break;
                case "device":
                    aAnYcstEszJ2B0a.ivfTYNl(rJCQt16(jsonReader));
                    break;
                case "events":
                    aAnYcstEszJ2B0a.dUI84(uYRSwDm(jsonReader, new MY3jR() { // from class: A.LNd998w
                        @Override // A.JQAVH.MY3jR
                        public final Object eszJ2B0a(JsonReader jsonReader2) {
                            return JQAVH.jAM6dcNA(jsonReader2);
                        }
                    }));
                    break;
                case "os":
                    aAnYcstEszJ2B0a.q1ORKN(fk0tr(jsonReader));
                    break;
                case "app":
                    aAnYcstEszJ2B0a.aXYSYCVY(q1ORKN(jsonReader));
                    break;
                case "user":
                    aAnYcstEszJ2B0a.uYRSwDm(f4bPf(jsonReader));
                    break;
                case "generator":
                    aAnYcstEszJ2B0a.oZ7qYn(jsonReader.nextString());
                    break;
                case "crashed":
                    aAnYcstEszJ2B0a.zDWsfFRp(jsonReader.nextBoolean());
                    break;
                case "generatorType":
                    aAnYcstEszJ2B0a.rjljd6i(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aAnYcstEszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w eImdmIyv(JsonReader jsonReader) throws IOException {
        ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w.MY3jR mY3jREszJ2B0a = ZKBAd.N1vNRFSd.LNd998w.AbstractC2374LNd998w.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals("content")) {
                mY3jREszJ2B0a.aXYSYCVY(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return mY3jREszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.N1vNRFSd.LNd998w.XbU7b eTQUrp(JsonReader jsonReader) throws IOException {
        ZKBAd.N1vNRFSd.LNd998w.XbU7b.MY3jR mY3jREszJ2B0a = ZKBAd.N1vNRFSd.LNd998w.XbU7b.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("assignments")) {
                mY3jREszJ2B0a.aXYSYCVY(uYRSwDm(jsonReader, new MY3jR() { // from class: A.XbU7b
                    @Override // A.JQAVH.MY3jR
                    public final Object eszJ2B0a(JsonReader jsonReader2) {
                        return JQAVH.mK94T(jsonReader2);
                    }
                }));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return mY3jREszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd egsKh(JsonReader jsonReader) throws IOException {
        ZKBAd.AAnYcst aAnYcstAXYSYCVY = ZKBAd.aXYSYCVY();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "ndkPayload":
                    aAnYcstAXYSYCVY.zPJpxWz(gA0EO(jsonReader));
                    break;
                case "sdkVersion":
                    aAnYcstAXYSYCVY.q1ORKN(jsonReader.nextString());
                    break;
                case "appQualitySessionId":
                    aAnYcstAXYSYCVY.eLbhX59K(jsonReader.nextString());
                    break;
                case "appExitInfo":
                    aAnYcstAXYSYCVY.aXYSYCVY(uTIfLNK0(jsonReader));
                    break;
                case "buildVersion":
                    aAnYcstAXYSYCVY.zDWsfFRp(jsonReader.nextString());
                    break;
                case "firebaseAuthenticationToken":
                    aAnYcstAXYSYCVY.osx7Pl0E(jsonReader.nextString());
                    break;
                case "gmpAppId":
                    aAnYcstAXYSYCVY.oZ7qYn(jsonReader.nextString());
                    break;
                case "installationUuid":
                    aAnYcstAXYSYCVY.rjljd6i(jsonReader.nextString());
                    break;
                case "firebaseInstallationId":
                    aAnYcstAXYSYCVY.dUI84(jsonReader.nextString());
                    break;
                case "platform":
                    aAnYcstAXYSYCVY.qLLw0g(jsonReader.nextInt());
                    break;
                case "displayVersion":
                    aAnYcstAXYSYCVY.ivfTYNl(jsonReader.nextString());
                    break;
                case "session":
                    aAnYcstAXYSYCVY.uTIfLNK0(d3penA(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aAnYcstAXYSYCVY.eszJ2B0a();
    }

    public static ZKBAd.N1vNRFSd.XbU7b f4bPf(JsonReader jsonReader) throws IOException {
        ZKBAd.N1vNRFSd.XbU7b.MY3jR mY3jREszJ2B0a = ZKBAd.N1vNRFSd.XbU7b.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals("identifier")) {
                mY3jREszJ2B0a.aXYSYCVY(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return mY3jREszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd fk0tr(JsonReader jsonReader) throws IOException {
        ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd.MY3jR mY3jREszJ2B0a = ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildVersion":
                    mY3jREszJ2B0a.aXYSYCVY(jsonReader.nextString());
                    break;
                case "jailbroken":
                    mY3jREszJ2B0a.eLbhX59K(jsonReader.nextBoolean());
                    break;
                case "version":
                    mY3jREszJ2B0a.ivfTYNl(jsonReader.nextString());
                    break;
                case "platform":
                    mY3jREszJ2B0a.zDWsfFRp(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return mY3jREszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.LNd998w gA0EO(JsonReader jsonReader) throws IOException {
        ZKBAd.LNd998w.MY3jR mY3jREszJ2B0a = ZKBAd.LNd998w.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("files")) {
                mY3jREszJ2B0a.aXYSYCVY(uYRSwDm(jsonReader, new MY3jR() { // from class: A.N1vNRFSd
                    @Override // A.JQAVH.MY3jR
                    public final Object eszJ2B0a(JsonReader jsonReader2) {
                        return JQAVH.jdF33N(jsonReader2);
                    }
                }));
            } else if (strNextName.equals("orgId")) {
                mY3jREszJ2B0a.eLbhX59K(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return mY3jREszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.N1vNRFSd.LNd998w jAM6dcNA(JsonReader jsonReader) throws IOException {
        ZKBAd.N1vNRFSd.LNd998w.AAnYcst aAnYcstEszJ2B0a = ZKBAd.N1vNRFSd.LNd998w.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "device":
                    aAnYcstEszJ2B0a.eLbhX59K(n84TFkA9(jsonReader));
                    break;
                case "rollouts":
                    aAnYcstEszJ2B0a.ivfTYNl(eTQUrp(jsonReader));
                    break;
                case "app":
                    aAnYcstEszJ2B0a.aXYSYCVY(rtsRj(jsonReader));
                    break;
                case "log":
                    aAnYcstEszJ2B0a.zDWsfFRp(eImdmIyv(jsonReader));
                    break;
                case "type":
                    aAnYcstEszJ2B0a.dUI84(jsonReader.nextString());
                    break;
                case "timestamp":
                    aAnYcstEszJ2B0a.osx7Pl0E(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aAnYcstEszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.LNd998w.AAnYcst jdF33N(JsonReader jsonReader) throws IOException {
        ZKBAd.LNd998w.AAnYcst.MY3jR mY3jREszJ2B0a = ZKBAd.LNd998w.AAnYcst.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("filename")) {
                mY3jREszJ2B0a.eLbhX59K(jsonReader.nextString());
            } else if (strNextName.equals("contents")) {
                mY3jREszJ2B0a.aXYSYCVY(Base64.decode(jsonReader.nextString(), 2));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return mY3jREszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd mK94T(JsonReader jsonReader) throws IOException {
        ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.MY3jR mY3jREszJ2B0a = ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "parameterKey":
                    mY3jREszJ2B0a.aXYSYCVY(jsonReader.nextString());
                    break;
                case "templateVersion":
                    mY3jREszJ2B0a.ivfTYNl(jsonReader.nextLong());
                    break;
                case "rolloutVariant":
                    mY3jREszJ2B0a.zDWsfFRp(ceTXybVl(jsonReader));
                    break;
                case "parameterValue":
                    mY3jREszJ2B0a.eLbhX59K(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return mY3jREszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.RFQ3AA8 mTWLV(JsonReader jsonReader) throws IOException {
        ZKBAd.RFQ3AA8.MY3jR mY3jREszJ2B0a = ZKBAd.RFQ3AA8.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("key")) {
                mY3jREszJ2B0a.aXYSYCVY(jsonReader.nextString());
            } else if (strNextName.equals("value")) {
                mY3jREszJ2B0a.eLbhX59K(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return mY3jREszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8 n84TFkA9(JsonReader jsonReader) throws IOException {
        ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8.MY3jR mY3jREszJ2B0a = ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "batteryLevel":
                    mY3jREszJ2B0a.aXYSYCVY(Double.valueOf(jsonReader.nextDouble()));
                    break;
                case "batteryVelocity":
                    mY3jREszJ2B0a.eLbhX59K(jsonReader.nextInt());
                    break;
                case "orientation":
                    mY3jREszJ2B0a.ivfTYNl(jsonReader.nextInt());
                    break;
                case "diskUsed":
                    mY3jREszJ2B0a.zDWsfFRp(jsonReader.nextLong());
                    break;
                case "ramUsed":
                    mY3jREszJ2B0a.dUI84(jsonReader.nextLong());
                    break;
                case "proximityOn":
                    mY3jREszJ2B0a.osx7Pl0E(jsonReader.nextBoolean());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return mY3jREszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w nyeBEo(JsonReader jsonReader) throws IOException {
        ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w.AbstractC2377MY3jR abstractC2377MY3jREszJ2B0a = ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "address":
                    abstractC2377MY3jREszJ2B0a.aXYSYCVY(jsonReader.nextLong());
                    break;
                case "code":
                    abstractC2377MY3jREszJ2B0a.eLbhX59K(jsonReader.nextString());
                    break;
                case "name":
                    abstractC2377MY3jREszJ2B0a.zDWsfFRp(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC2377MY3jREszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR oyaOvpOs(JsonReader jsonReader) throws IOException {
        ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR.AbstractC2379MY3jR abstractC2379MY3jREszJ2B0a = ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "name":
                    abstractC2379MY3jREszJ2B0a.eLbhX59K(jsonReader.nextString());
                    break;
                case "size":
                    abstractC2379MY3jREszJ2B0a.zDWsfFRp(jsonReader.nextLong());
                    break;
                case "uuid":
                    abstractC2379MY3jREszJ2B0a.osx7Pl0E(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "baseAddress":
                    abstractC2379MY3jREszJ2B0a.aXYSYCVY(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC2379MY3jREszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.N1vNRFSd.MY3jR q1ORKN(JsonReader jsonReader) throws IOException {
        ZKBAd.N1vNRFSd.MY3jR.AbstractC2388MY3jR abstractC2388MY3jREszJ2B0a = ZKBAd.N1vNRFSd.MY3jR.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "identifier":
                    abstractC2388MY3jREszJ2B0a.ivfTYNl(jsonReader.nextString());
                    break;
                case "developmentPlatform":
                    abstractC2388MY3jREszJ2B0a.aXYSYCVY(jsonReader.nextString());
                    break;
                case "developmentPlatformVersion":
                    abstractC2388MY3jREszJ2B0a.eLbhX59K(jsonReader.nextString());
                    break;
                case "version":
                    abstractC2388MY3jREszJ2B0a.dUI84(jsonReader.nextString());
                    break;
                case "installationUuid":
                    abstractC2388MY3jREszJ2B0a.osx7Pl0E(jsonReader.nextString());
                    break;
                case "displayVersion":
                    abstractC2388MY3jREszJ2B0a.zDWsfFRp(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC2388MY3jREszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.N1vNRFSd.RFQ3AA8 rJCQt16(JsonReader jsonReader) throws IOException {
        ZKBAd.N1vNRFSd.RFQ3AA8.MY3jR mY3jREszJ2B0a = ZKBAd.N1vNRFSd.RFQ3AA8.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "simulator":
                    mY3jREszJ2B0a.rjljd6i(jsonReader.nextBoolean());
                    break;
                case "manufacturer":
                    mY3jREszJ2B0a.ivfTYNl(jsonReader.nextString());
                    break;
                case "ram":
                    mY3jREszJ2B0a.oZ7qYn(jsonReader.nextLong());
                    break;
                case "arch":
                    mY3jREszJ2B0a.aXYSYCVY(jsonReader.nextInt());
                    break;
                case "diskSpace":
                    mY3jREszJ2B0a.zDWsfFRp(jsonReader.nextLong());
                    break;
                case "cores":
                    mY3jREszJ2B0a.eLbhX59K(jsonReader.nextInt());
                    break;
                case "model":
                    mY3jREszJ2B0a.osx7Pl0E(jsonReader.nextString());
                    break;
                case "state":
                    mY3jREszJ2B0a.zPJpxWz(jsonReader.nextInt());
                    break;
                case "modelClass":
                    mY3jREszJ2B0a.dUI84(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return mY3jREszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.N1vNRFSd.LNd998w.MY3jR rtsRj(JsonReader jsonReader) throws IOException {
        ZKBAd.N1vNRFSd.LNd998w.MY3jR.AbstractC2385MY3jR abstractC2385MY3jREszJ2B0a = ZKBAd.N1vNRFSd.LNd998w.MY3jR.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "appProcessDetails":
                    abstractC2385MY3jREszJ2B0a.aXYSYCVY(uYRSwDm(jsonReader, new MY3jR() { // from class: A.RFQ3AA8
                        @Override // A.JQAVH.MY3jR
                        public final Object eszJ2B0a(JsonReader jsonReader2) {
                            return JQAVH.z3luKc(jsonReader2);
                        }
                    }));
                    break;
                case "background":
                    abstractC2385MY3jREszJ2B0a.eLbhX59K(Boolean.valueOf(jsonReader.nextBoolean()));
                    break;
                case "execution":
                    abstractC2385MY3jREszJ2B0a.osx7Pl0E(bsO5Vo(jsonReader));
                    break;
                case "internalKeys":
                    abstractC2385MY3jREszJ2B0a.dUI84(uYRSwDm(jsonReader, new MY3jR() { // from class: A.AAnYcst
                        @Override // A.JQAVH.MY3jR
                        public final Object eszJ2B0a(JsonReader jsonReader2) {
                            return JQAVH.mTWLV(jsonReader2);
                        }
                    }));
                    break;
                case "customAttributes":
                    abstractC2385MY3jREszJ2B0a.ivfTYNl(uYRSwDm(jsonReader, new MY3jR() { // from class: A.AAnYcst
                        @Override // A.JQAVH.MY3jR
                        public final Object eszJ2B0a(JsonReader jsonReader2) {
                            return JQAVH.mTWLV(jsonReader2);
                        }
                    }));
                    break;
                case "uiOrientation":
                    abstractC2385MY3jREszJ2B0a.oZ7qYn(jsonReader.nextInt());
                    break;
                case "currentProcessDetails":
                    abstractC2385MY3jREszJ2B0a.zDWsfFRp(z3luKc(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC2385MY3jREszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 sMxPLer(JsonReader jsonReader) throws IOException {
        ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8.AbstractC2384MY3jR abstractC2384MY3jREszJ2B0a = ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC2384MY3jREszJ2B0a.eLbhX59K(uYRSwDm(jsonReader, new HicDZW()));
                    break;
                case "reason":
                    abstractC2384MY3jREszJ2B0a.ivfTYNl(jsonReader.nextString());
                    break;
                case "type":
                    abstractC2384MY3jREszJ2B0a.osx7Pl0E(jsonReader.nextString());
                    break;
                case "causedBy":
                    abstractC2384MY3jREszJ2B0a.aXYSYCVY(sMxPLer(jsonReader));
                    break;
                case "overflowCount":
                    abstractC2384MY3jREszJ2B0a.zDWsfFRp(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC2384MY3jREszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.MY3jR uTIfLNK0(JsonReader jsonReader) throws IOException {
        ZKBAd.MY3jR.AAnYcst aAnYcstEszJ2B0a = ZKBAd.MY3jR.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    aAnYcstEszJ2B0a.aXYSYCVY(uYRSwDm(jsonReader, new MY3jR() { // from class: A.MY3jR
                        @Override // A.JQAVH.MY3jR
                        public final Object eszJ2B0a(JsonReader jsonReader2) {
                            return JQAVH.yxejkub(jsonReader2);
                        }
                    }));
                    break;
                case "pid":
                    aAnYcstEszJ2B0a.zDWsfFRp(jsonReader.nextInt());
                    break;
                case "pss":
                    aAnYcstEszJ2B0a.osx7Pl0E(jsonReader.nextLong());
                    break;
                case "rss":
                    aAnYcstEszJ2B0a.oZ7qYn(jsonReader.nextLong());
                    break;
                case "timestamp":
                    aAnYcstEszJ2B0a.rjljd6i(jsonReader.nextLong());
                    break;
                case "processName":
                    aAnYcstEszJ2B0a.ivfTYNl(jsonReader.nextString());
                    break;
                case "reasonCode":
                    aAnYcstEszJ2B0a.dUI84(jsonReader.nextInt());
                    break;
                case "traceFile":
                    aAnYcstEszJ2B0a.zPJpxWz(jsonReader.nextString());
                    break;
                case "importance":
                    aAnYcstEszJ2B0a.eLbhX59K(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aAnYcstEszJ2B0a.eszJ2B0a();
    }

    public static List uYRSwDm(JsonReader jsonReader, MY3jR mY3jR) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(mY3jR.eszJ2B0a(jsonReader));
        }
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }

    public static ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd wtGiK9b(JsonReader jsonReader) throws IOException {
        ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2383MY3jR abstractC2383MY3jREszJ2B0a = ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC2383MY3jREszJ2B0a.aXYSYCVY(uYRSwDm(jsonReader, new HicDZW()));
                    break;
                case "name":
                    abstractC2383MY3jREszJ2B0a.zDWsfFRp(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC2383MY3jREszJ2B0a.eLbhX59K(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC2383MY3jREszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.MY3jR.AbstractC2372MY3jR yxejkub(JsonReader jsonReader) throws IOException {
        ZKBAd.MY3jR.AbstractC2372MY3jR.AbstractC2373MY3jR abstractC2373MY3jREszJ2B0a = ZKBAd.MY3jR.AbstractC2372MY3jR.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "libraryName":
                    abstractC2373MY3jREszJ2B0a.zDWsfFRp(jsonReader.nextString());
                    break;
                case "arch":
                    abstractC2373MY3jREszJ2B0a.aXYSYCVY(jsonReader.nextString());
                    break;
                case "buildId":
                    abstractC2373MY3jREszJ2B0a.eLbhX59K(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC2373MY3jREszJ2B0a.eszJ2B0a();
    }

    public static ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8 z3luKc(JsonReader jsonReader) throws IOException {
        ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8.AbstractC2386MY3jR abstractC2386MY3jREszJ2B0a = ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "pid":
                    abstractC2386MY3jREszJ2B0a.zDWsfFRp(jsonReader.nextInt());
                    break;
                case "processName":
                    abstractC2386MY3jREszJ2B0a.ivfTYNl(jsonReader.nextString());
                    break;
                case "defaultProcess":
                    abstractC2386MY3jREszJ2B0a.aXYSYCVY(jsonReader.nextBoolean());
                    break;
                case "importance":
                    abstractC2386MY3jREszJ2B0a.eLbhX59K(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC2386MY3jREszJ2B0a.eszJ2B0a();
    }

    public ZKBAd myMyVU(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                ZKBAd zKBAdEgsKh = egsKh(jsonReader);
                jsonReader.close();
                return zKBAdEgsKh;
            } catch (Throwable th2) {
                try {
                    jsonReader.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IllegalStateException e10) {
            throw new IOException(e10);
        }
    }

    public String qLLw0g(ZKBAd.N1vNRFSd.LNd998w lNd998w) {
        return eszJ2B0a.aXYSYCVY(lNd998w);
    }

    public String sgXstV(ZKBAd zKBAd) {
        return eszJ2B0a.aXYSYCVY(zKBAd);
    }

    public ZKBAd.N1vNRFSd.LNd998w zPJpxWz(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                ZKBAd.N1vNRFSd.LNd998w lNd998wJAM6dcNA = jAM6dcNA(jsonReader);
                jsonReader.close();
                return lNd998wJAM6dcNA;
            } catch (Throwable th2) {
                try {
                    jsonReader.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IllegalStateException e10) {
            throw new IOException(e10);
        }
    }

    public static ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst ceTXybVl(JsonReader jsonReader) throws IOException {
        ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst.MY3jR mY3jREszJ2B0a = ZKBAd.N1vNRFSd.LNd998w.AbstractC2387N1vNRFSd.AAnYcst.eszJ2B0a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (!strNextName.equals("variantId")) {
                if (!strNextName.equals(HKdYpEQOaC.FPmjnEG)) {
                    jsonReader.skipValue();
                } else {
                    mY3jREszJ2B0a.aXYSYCVY(jsonReader.nextString());
                }
            } else {
                mY3jREszJ2B0a.eLbhX59K(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return mY3jREszJ2B0a.eszJ2B0a();
    }
}
