package okhttp3.internal.publicsuffix;

import com.paytm.network.utils.CJRNetworkConstants;
import java.net.IDN;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import ku.XbU7b;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import p090cr.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0012B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "Lokhttp3/internal/publicsuffix/MY3jR;", "publicSuffixList", "<init>", "(Lokhttp3/internal/publicsuffix/MY3jR;)V", "", CJRConstants.KEY_DOMAIN, "eLbhX59K", "(Ljava/lang/String;)Ljava/lang/String;", "", "zDWsfFRp", "(Ljava/lang/String;)Ljava/util/List;", "domainLabels", "aXYSYCVY", "(Ljava/util/List;)Ljava/util/List;", "eszJ2B0a", "Lokhttp3/internal/publicsuffix/MY3jR;", "MY3jR", CJRNetworkConstants.KEY_OKHTTP_STACK}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public final MY3jR publicSuffixList;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final GU39Hcg eLbhX59K = GU39Hcg.Companion.osx7Pl0E(42);
    public static final List zDWsfFRp = CollectionsKt.listOf(XbU7b.ANY_MARKER);
    public static final PublicSuffixDatabase ivfTYNl = new PublicSuffixDatabase(AAnYcst.eszJ2B0a(MY3jR.eszJ2B0a));

    /* JADX INFO: renamed from: okhttp3.internal.publicsuffix.PublicSuffixDatabase$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY(GU39Hcg gU39Hcg, GU39Hcg[] gU39HcgArr, int i10) {
            int i11;
            int iAXYSYCVY;
            boolean z10;
            int iAXYSYCVY2;
            int size = gU39Hcg.size();
            int i12 = 0;
            while (i12 < size) {
                int i13 = (i12 + size) / 2;
                while (i13 > -1 && gU39Hcg.getByte(i13) != 10) {
                    i13--;
                }
                int i14 = i13 + 1;
                int i15 = 1;
                while (true) {
                    i11 = i14 + i15;
                    if (gU39Hcg.getByte(i11) == 10) {
                        break;
                    }
                    i15++;
                }
                int i16 = i11 - i14;
                int i17 = i10;
                boolean z11 = false;
                int i18 = 0;
                int i19 = 0;
                while (true) {
                    if (z11) {
                        iAXYSYCVY = 46;
                        z10 = false;
                    } else {
                        boolean z12 = z11;
                        iAXYSYCVY = Hq.GU39Hcg.aXYSYCVY(gU39HcgArr[i17].getByte(i18), 255);
                        z10 = z12;
                    }
                    iAXYSYCVY2 = iAXYSYCVY - Hq.GU39Hcg.aXYSYCVY(gU39Hcg.getByte(i14 + i19), 255);
                    if (iAXYSYCVY2 != 0) {
                        break;
                    }
                    i19++;
                    i18++;
                    if (i19 == i16) {
                        break;
                    }
                    if (gU39HcgArr[i17].size() != i18) {
                        z11 = z10;
                    } else {
                        if (i17 == gU39HcgArr.length - 1) {
                            break;
                        }
                        i17++;
                        z11 = true;
                        i18 = -1;
                    }
                }
                if (iAXYSYCVY2 >= 0) {
                    if (iAXYSYCVY2 <= 0) {
                        int i20 = i16 - i19;
                        int size2 = gU39HcgArr[i17].size() - i18;
                        int length = gU39HcgArr.length;
                        for (int i21 = i17 + 1; i21 < length; i21++) {
                            size2 += gU39HcgArr[i21].size();
                        }
                        if (size2 >= i20) {
                            if (size2 <= i20) {
                                return gU39Hcg.substring(i14, i16 + i14).string(Charsets.UTF_8);
                            }
                        }
                    }
                    i12 = i11 + 1;
                }
                size = i13;
            }
            return null;
        }

        public final PublicSuffixDatabase eLbhX59K() {
            return PublicSuffixDatabase.ivfTYNl;
        }

        public Companion() {
        }
    }

    public PublicSuffixDatabase(MY3jR publicSuffixList) {
        Intrinsics.checkNotNullParameter(publicSuffixList, "publicSuffixList");
        this.publicSuffixList = publicSuffixList;
    }

    public final List aXYSYCVY(List domainLabels) {
        String str;
        String strAXYSYCVY;
        String str2;
        List listEmptyList;
        List listEmptyList2;
        this.publicSuffixList.aXYSYCVY();
        int size = domainLabels.size();
        GU39Hcg[] gU39HcgArr = new GU39Hcg[size];
        for (int i10 = 0; i10 < size; i10++) {
            gU39HcgArr[i10] = GU39Hcg.Companion.zDWsfFRp((String) domainLabels.get(i10));
        }
        int i11 = 0;
        while (true) {
            str = null;
            if (i11 >= size) {
                strAXYSYCVY = null;
                break;
            }
            strAXYSYCVY = INSTANCE.aXYSYCVY(this.publicSuffixList.eszJ2B0a(), gU39HcgArr, i11);
            if (strAXYSYCVY != null) {
                break;
            }
            i11++;
        }
        if (size <= 1) {
            str2 = null;
            break;
        }
        GU39Hcg[] gU39HcgArr2 = (GU39Hcg[]) gU39HcgArr.clone();
        int length = gU39HcgArr2.length - 1;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                str2 = null;
                break;
            }
            gU39HcgArr2[i12] = eLbhX59K;
            String strAXYSYCVY2 = INSTANCE.aXYSYCVY(this.publicSuffixList.eszJ2B0a(), gU39HcgArr2, i12);
            if (strAXYSYCVY2 != null) {
                str2 = strAXYSYCVY2;
                break;
            }
            i12++;
        }
        if (str2 != null) {
            int i13 = size - 1;
            for (int i14 = 0; i14 < i13; i14++) {
                String strAXYSYCVY3 = INSTANCE.aXYSYCVY(this.publicSuffixList.eLbhX59K(), gU39HcgArr, i14);
                if (strAXYSYCVY3 != null) {
                    str = strAXYSYCVY3;
                    break;
                }
            }
        }
        if (str != null) {
            return StringsKt.split$default((CharSequence) ('!' + str), new char[]{'.'}, false, 0, 6, (Object) null);
        }
        if (strAXYSYCVY == null && str2 == null) {
            return zDWsfFRp;
        }
        if (strAXYSYCVY == null || (listEmptyList = StringsKt.split$default((CharSequence) strAXYSYCVY, new char[]{'.'}, false, 0, 6, (Object) null)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (str2 == null || (listEmptyList2 = StringsKt.split$default((CharSequence) str2, new char[]{'.'}, false, 0, 6, (Object) null)) == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        return listEmptyList.size() > listEmptyList2.size() ? listEmptyList : listEmptyList2;
    }

    public final String eLbhX59K(String domain) {
        int size;
        int size2;
        Intrinsics.checkNotNullParameter(domain, "domain");
        String unicode = IDN.toUnicode(domain);
        Intrinsics.checkNotNull(unicode);
        List listZDWsfFRp = zDWsfFRp(unicode);
        List listAXYSYCVY = aXYSYCVY(listZDWsfFRp);
        if (listZDWsfFRp.size() == listAXYSYCVY.size() && ((String) listAXYSYCVY.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listAXYSYCVY.get(0)).charAt(0) == '!') {
            size = listZDWsfFRp.size();
            size2 = listAXYSYCVY.size();
        } else {
            size = listZDWsfFRp.size();
            size2 = listAXYSYCVY.size() + 1;
        }
        return SequencesKt.joinToString$default(SequencesKt.drop(CollectionsKt.asSequence(zDWsfFRp(domain)), size - size2), ".", null, null, 0, null, null, 62, null);
    }

    public final List zDWsfFRp(String domain) {
        List listSplit$default = StringsKt.split$default((CharSequence) domain, new char[]{'.'}, false, 0, 6, (Object) null);
        return Intrinsics.areEqual(CollectionsKt.last(listSplit$default), "") ? CollectionsKt.dropLast(listSplit$default, 1) : listSplit$default;
    }
}
