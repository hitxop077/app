package p104db;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AppScanResult;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class EY5bX implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt.compareValues(Integer.valueOf(((AppScanResult) obj2).getRiskScore()), Integer.valueOf(((AppScanResult) obj).getRiskScore()));
    }
}
