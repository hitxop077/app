package kotlinx.datetime.internal.format;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JQAVH implements O5Z56VT6 {
    public final String eszJ2B0a;

    public JQAVH(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.eszJ2B0a = string;
    }

    @Override // kotlinx.datetime.internal.format.U080F
    public kotlinx.datetime.internal.format.parser.Gyx10a aXYSYCVY() {
        String strSubstring;
        List listBuild;
        if (this.eszJ2B0a.length() == 0) {
            listBuild = CollectionsKt.emptyList();
        } else {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            String strSubstring2 = "";
            if (Character.isDigit(this.eszJ2B0a.charAt(0))) {
                String strSubstring3 = this.eszJ2B0a;
                int length = strSubstring3.length();
                for (int i10 = 0; i10 < length; i10++) {
                    if (!Character.isDigit(strSubstring3.charAt(i10))) {
                        strSubstring3 = strSubstring3.substring(0, i10);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        break;
                    }
                }
                listCreateListBuilder.add(new kotlinx.datetime.internal.format.parser.GU39Hcg(CollectionsKt.listOf(new kotlinx.datetime.internal.format.parser.AAnYcst(strSubstring3))));
                String str = this.eszJ2B0a;
                int length2 = str.length();
                int i11 = 0;
                while (true) {
                    if (i11 >= length2) {
                        strSubstring = "";
                        break;
                    }
                    if (!Character.isDigit(str.charAt(i11))) {
                        strSubstring = str.substring(i11);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        break;
                    }
                    i11++;
                }
            } else {
                strSubstring = this.eszJ2B0a;
            }
            if (strSubstring.length() > 0) {
                if (Character.isDigit(strSubstring.charAt(strSubstring.length() - 1))) {
                    for (int lastIndex = StringsKt.getLastIndex(strSubstring); -1 < lastIndex; lastIndex--) {
                        if (!Character.isDigit(strSubstring.charAt(lastIndex))) {
                            strSubstring2 = strSubstring.substring(0, lastIndex + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            break;
                        }
                    }
                    listCreateListBuilder.add(new kotlinx.datetime.internal.format.parser.NUIvmoc(strSubstring2));
                    for (int lastIndex2 = StringsKt.getLastIndex(strSubstring); -1 < lastIndex2; lastIndex2--) {
                        if (!Character.isDigit(strSubstring.charAt(lastIndex2))) {
                            strSubstring = strSubstring.substring(lastIndex2 + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            break;
                        }
                    }
                    listCreateListBuilder.add(new kotlinx.datetime.internal.format.parser.GU39Hcg(CollectionsKt.listOf(new kotlinx.datetime.internal.format.parser.AAnYcst(strSubstring))));
                } else {
                    listCreateListBuilder.add(new kotlinx.datetime.internal.format.parser.NUIvmoc(strSubstring));
                }
            }
            listBuild = CollectionsKt.build(listCreateListBuilder);
        }
        return new kotlinx.datetime.internal.format.parser.Gyx10a(listBuild, CollectionsKt.emptyList());
    }

    public boolean equals(Object obj) {
        return (obj instanceof JQAVH) && Intrinsics.areEqual(this.eszJ2B0a, ((JQAVH) obj).eszJ2B0a);
    }

    @Override // kotlinx.datetime.internal.format.U080F
    public p530rb.N1vNRFSd eszJ2B0a() {
        return new p530rb.RFQ3AA8(this.eszJ2B0a);
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "ConstantFormatStructure(" + this.eszJ2B0a + ')';
    }
}
