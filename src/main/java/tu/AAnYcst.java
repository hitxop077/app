package tu;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import p090cr.N1vNRFSd;
import retrofit2.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AAnYcst implements GU39Hcg {
    public static final MediaType eLbhX59K = MediaType.get("application/json; charset=UTF-8");
    public static final Charset zDWsfFRp = Charset.forName("UTF-8");
    public final TypeAdapter aXYSYCVY;
    public final Gson eszJ2B0a;

    public AAnYcst(Gson gson, TypeAdapter typeAdapter) {
        this.eszJ2B0a = gson;
        this.aXYSYCVY = typeAdapter;
    }

    @Override // retrofit2.GU39Hcg
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public RequestBody eszJ2B0a(Object obj) throws IOException {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        JsonWriter jsonWriterNewJsonWriter = this.eszJ2B0a.newJsonWriter(new OutputStreamWriter(n1vNRFSd.rtsRj(), zDWsfFRp));
        this.aXYSYCVY.write(jsonWriterNewJsonWriter, obj);
        jsonWriterNewJsonWriter.close();
        return RequestBody.create(eLbhX59K, n1vNRFSd.yeAakhkZ());
    }
}
