package tu;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import okhttp3.ResponseBody;
import retrofit2.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class RFQ3AA8 implements GU39Hcg {
    public final TypeAdapter aXYSYCVY;
    public final Gson eszJ2B0a;

    public RFQ3AA8(Gson gson, TypeAdapter typeAdapter) {
        this.eszJ2B0a = gson;
        this.aXYSYCVY = typeAdapter;
    }

    @Override // retrofit2.GU39Hcg
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Object eszJ2B0a(ResponseBody responseBody) {
        JsonReader jsonReaderNewJsonReader = this.eszJ2B0a.newJsonReader(responseBody.charStream());
        try {
            Object obj = this.aXYSYCVY.read2(jsonReaderNewJsonReader);
            if (jsonReaderNewJsonReader.peek() != JsonToken.END_DOCUMENT) {
                throw new JsonIOException("JSON document was not fully consumed.");
            }
            responseBody.close();
            return obj;
        } catch (Throwable th2) {
            responseBody.close();
            throw th2;
        }
    }
}
