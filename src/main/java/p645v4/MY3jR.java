package p645v4;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import java.util.List;
import kotlin.UByte;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class MY3jR {
    public static final List eszJ2B0a = CollectionsKt.listOf((Object[]) new List[]{CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4292997373L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4293194235L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4292858877L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4293454074L))}), CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4294964445L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4294832604L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4294965455L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4294766056L))}), CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4291428282L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4292673495L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4292083675L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4291231695L))}), CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4289513471L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4290964479L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4292081663L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4291157503L))}), CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4293386495L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4291351806L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4291942911L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4293122303L))}), CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4292076767L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4292926161L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4293582288L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4293714383L))})});

    public static final List aXYSYCVY(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int iEszJ2B0a = eszJ2B0a(str);
        List list = eszJ2B0a;
        return (List) list.get(iEszJ2B0a % list.size());
    }

    public static final int eszJ2B0a(String str) {
        int i10 = 0;
        if (str.length() == 0) {
            return 0;
        }
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        int length = bytes.length;
        int i11 = 5381;
        while (i10 < length) {
            int i12 = bytes[i10] & UByte.MAX_VALUE;
            i10++;
            i11 = ((i11 * 31) + (((((i12 * (((i10 * 17) + (i12 % 7)) % 6)) * i10) + (i10 * 13)) % 6) * 23)) % 6;
        }
        return i11;
    }
}
