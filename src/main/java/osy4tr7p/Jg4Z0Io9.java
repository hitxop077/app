package osy4tr7p;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Jg4Z0Io9 {
    public static Jg4Z0Io9 aXYSYCVY(Reader reader) throws IOException {
        JsonReader jsonReader = new JsonReader(reader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        Jg4Z0Io9 jg4Z0Io9EszJ2B0a = eszJ2B0a(Long.parseLong(jsonReader.nextString()));
                        jsonReader.close();
                        return jg4Z0Io9EszJ2B0a;
                    }
                    Jg4Z0Io9 jg4Z0Io9EszJ2B0a2 = eszJ2B0a(jsonReader.nextLong());
                    jsonReader.close();
                    return jg4Z0Io9EszJ2B0a2;
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } catch (Throwable th2) {
            jsonReader.close();
            throw th2;
        }
    }

    public static Jg4Z0Io9 eszJ2B0a(long j10) {
        return new Bv3FS(j10);
    }

    public abstract long eLbhX59K();
}
