package V9;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class IvVqPzQ implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt.compareValues(((Response) obj2).getVulnerabilityActionRequired(), ((Response) obj).getVulnerabilityActionRequired());
    }
}
