package twssb0;

import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import net.one97.paytm.nativesdk.common.model.BankOTPPageRedirection;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class GU39Hcg {
    public static final String[] eszJ2B0a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", BankOTPPageRedirection.Other, "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", lOwuPvixBgDWa.XwhuqQKIQI, "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    public static ApicFrame aXYSYCVY(ZKBAd zKBAd) {
        String str;
        int iUYRSwDm = zKBAd.uYRSwDm();
        if (zKBAd.uYRSwDm() != 1684108385) {
            O5Z56VT6.rjljd6i("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iAXYSYCVY = MY3jR.aXYSYCVY(zKBAd.uYRSwDm());
        if (iAXYSYCVY == 13) {
            str = "image/jpeg";
        } else {
            str = iAXYSYCVY == 14 ? "image/png" : null;
        }
        if (str == null) {
            StringBuilder sb2 = new StringBuilder(41);
            sb2.append("Unrecognized cover art flags: ");
            sb2.append(iAXYSYCVY);
            O5Z56VT6.rjljd6i("MetadataUtil", sb2.toString());
            return null;
        }
        zKBAd.sVizei(4);
        int i10 = iUYRSwDm - 16;
        byte[] bArr = new byte[i10];
        zKBAd.zPJpxWz(bArr, 0, i10);
        return new ApicFrame(str, null, 3, bArr);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0011  */
    public static TextInformationFrame dUI84(ZKBAd zKBAd) {
        String str;
        int iZPJpxWz = zPJpxWz(zKBAd);
        if (iZPJpxWz > 0) {
            String[] strArr = eszJ2B0a;
            if (iZPJpxWz <= strArr.length) {
                str = strArr[iZPJpxWz - 1];
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        if (str != null) {
            return new TextInformationFrame("TCON", null, str);
        }
        O5Z56VT6.rjljd6i("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    public static Metadata.Entry eLbhX59K(ZKBAd zKBAd) {
        int iIvfTYNl = zKBAd.ivfTYNl() + zKBAd.uYRSwDm();
        int iUYRSwDm = zKBAd.uYRSwDm();
        int i10 = (iUYRSwDm >> 24) & 255;
        try {
            if (i10 == 169 || i10 == 253) {
                int i11 = 16777215 & iUYRSwDm;
                if (i11 == 6516084) {
                    CommentFrame commentFrameEszJ2B0a = eszJ2B0a(iUYRSwDm, zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return commentFrameEszJ2B0a;
                }
                if (i11 == 7233901 || i11 == 7631467) {
                    TextInformationFrame textInformationFrameOZ7qYn = oZ7qYn(iUYRSwDm, "TIT2", zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameOZ7qYn;
                }
                if (i11 == 6516589 || i11 == 7828084) {
                    TextInformationFrame textInformationFrameOZ7qYn2 = oZ7qYn(iUYRSwDm, "TCOM", zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameOZ7qYn2;
                }
                if (i11 == 6578553) {
                    TextInformationFrame textInformationFrameOZ7qYn3 = oZ7qYn(iUYRSwDm, "TDRC", zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameOZ7qYn3;
                }
                if (i11 == 4280916) {
                    TextInformationFrame textInformationFrameOZ7qYn4 = oZ7qYn(iUYRSwDm, "TPE1", zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameOZ7qYn4;
                }
                if (i11 == 7630703) {
                    TextInformationFrame textInformationFrameOZ7qYn5 = oZ7qYn(iUYRSwDm, "TSSE", zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameOZ7qYn5;
                }
                if (i11 == 6384738) {
                    TextInformationFrame textInformationFrameOZ7qYn6 = oZ7qYn(iUYRSwDm, "TALB", zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameOZ7qYn6;
                }
                if (i11 == 7108978) {
                    TextInformationFrame textInformationFrameOZ7qYn7 = oZ7qYn(iUYRSwDm, "USLT", zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameOZ7qYn7;
                }
                if (i11 == 6776174) {
                    TextInformationFrame textInformationFrameOZ7qYn8 = oZ7qYn(iUYRSwDm, "TCON", zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameOZ7qYn8;
                }
                if (i11 == 6779504) {
                    TextInformationFrame textInformationFrameOZ7qYn9 = oZ7qYn(iUYRSwDm, "TIT1", zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameOZ7qYn9;
                }
            } else {
                if (iUYRSwDm == 1735291493) {
                    TextInformationFrame textInformationFrameDUI84 = dUI84(zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameDUI84;
                }
                if (iUYRSwDm == 1684632427) {
                    TextInformationFrame textInformationFrameZDWsfFRp = zDWsfFRp(iUYRSwDm, "TPOS", zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameZDWsfFRp;
                }
                if (iUYRSwDm == 1953655662) {
                    TextInformationFrame textInformationFrameZDWsfFRp2 = zDWsfFRp(iUYRSwDm, "TRCK", zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameZDWsfFRp2;
                }
                if (iUYRSwDm == 1953329263) {
                    Id3Frame id3FrameRjljd6i = rjljd6i(iUYRSwDm, "TBPM", zKBAd, true, false);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return id3FrameRjljd6i;
                }
                if (iUYRSwDm == 1668311404) {
                    Id3Frame id3FrameRjljd6i2 = rjljd6i(iUYRSwDm, "TCMP", zKBAd, true, true);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return id3FrameRjljd6i2;
                }
                if (iUYRSwDm == 1668249202) {
                    ApicFrame apicFrameAXYSYCVY = aXYSYCVY(zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return apicFrameAXYSYCVY;
                }
                if (iUYRSwDm == 1631670868) {
                    TextInformationFrame textInformationFrameOZ7qYn10 = oZ7qYn(iUYRSwDm, "TPE2", zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameOZ7qYn10;
                }
                if (iUYRSwDm == 1936682605) {
                    TextInformationFrame textInformationFrameOZ7qYn11 = oZ7qYn(iUYRSwDm, "TSOT", zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameOZ7qYn11;
                }
                if (iUYRSwDm == 1936679276) {
                    TextInformationFrame textInformationFrameOZ7qYn12 = oZ7qYn(iUYRSwDm, "TSO2", zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameOZ7qYn12;
                }
                if (iUYRSwDm == 1936679282) {
                    TextInformationFrame textInformationFrameOZ7qYn13 = oZ7qYn(iUYRSwDm, "TSOA", zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameOZ7qYn13;
                }
                if (iUYRSwDm == 1936679265) {
                    TextInformationFrame textInformationFrameOZ7qYn14 = oZ7qYn(iUYRSwDm, "TSOP", zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameOZ7qYn14;
                }
                if (iUYRSwDm == 1936679791) {
                    TextInformationFrame textInformationFrameOZ7qYn15 = oZ7qYn(iUYRSwDm, "TSOC", zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameOZ7qYn15;
                }
                if (iUYRSwDm == 1920233063) {
                    Id3Frame id3FrameRjljd6i3 = rjljd6i(iUYRSwDm, "ITUNESADVISORY", zKBAd, false, false);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return id3FrameRjljd6i3;
                }
                if (iUYRSwDm == 1885823344) {
                    Id3Frame id3FrameRjljd6i4 = rjljd6i(iUYRSwDm, "ITUNESGAPLESS", zKBAd, false, true);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return id3FrameRjljd6i4;
                }
                if (iUYRSwDm == 1936683886) {
                    TextInformationFrame textInformationFrameOZ7qYn16 = oZ7qYn(iUYRSwDm, "TVSHOWSORT", zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameOZ7qYn16;
                }
                if (iUYRSwDm == 1953919848) {
                    TextInformationFrame textInformationFrameOZ7qYn17 = oZ7qYn(iUYRSwDm, "TVSHOW", zKBAd);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return textInformationFrameOZ7qYn17;
                }
                if (iUYRSwDm == 757935405) {
                    Id3Frame id3FrameIvfTYNl = ivfTYNl(zKBAd, iIvfTYNl);
                    zKBAd.fIz14cTt(iIvfTYNl);
                    return id3FrameIvfTYNl;
                }
            }
            String strValueOf = String.valueOf(MY3jR.eszJ2B0a(iUYRSwDm));
            O5Z56VT6.aXYSYCVY("MetadataUtil", strValueOf.length() != 0 ? "Skipped unknown metadata entry: ".concat(strValueOf) : new String("Skipped unknown metadata entry: "));
            zKBAd.fIz14cTt(iIvfTYNl);
            return null;
        } catch (Throwable th2) {
            zKBAd.fIz14cTt(iIvfTYNl);
            throw th2;
        }
    }

    public static CommentFrame eszJ2B0a(int i10, ZKBAd zKBAd) {
        int iUYRSwDm = zKBAd.uYRSwDm();
        if (zKBAd.uYRSwDm() == 1684108385) {
            zKBAd.sVizei(8);
            String strEImdmIyv = zKBAd.eImdmIyv(iUYRSwDm - 16);
            return new CommentFrame("und", strEImdmIyv, strEImdmIyv);
        }
        String strValueOf = String.valueOf(MY3jR.eszJ2B0a(i10));
        O5Z56VT6.rjljd6i("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse comment attribute: ".concat(strValueOf) : new String("Failed to parse comment attribute: "));
        return null;
    }

    public static Id3Frame ivfTYNl(ZKBAd zKBAd, int i10) {
        String strEImdmIyv = null;
        String strEImdmIyv2 = null;
        int i11 = -1;
        int i12 = -1;
        while (zKBAd.ivfTYNl() < i10) {
            int iIvfTYNl = zKBAd.ivfTYNl();
            int iUYRSwDm = zKBAd.uYRSwDm();
            int iUYRSwDm2 = zKBAd.uYRSwDm();
            zKBAd.sVizei(4);
            if (iUYRSwDm2 == 1835360622) {
                strEImdmIyv = zKBAd.eImdmIyv(iUYRSwDm - 12);
            } else if (iUYRSwDm2 == 1851878757) {
                strEImdmIyv2 = zKBAd.eImdmIyv(iUYRSwDm - 12);
            } else {
                if (iUYRSwDm2 == 1684108385) {
                    i11 = iIvfTYNl;
                    i12 = iUYRSwDm;
                }
                zKBAd.sVizei(iUYRSwDm - 12);
            }
        }
        if (strEImdmIyv == null || strEImdmIyv2 == null || i11 == -1) {
            return null;
        }
        zKBAd.fIz14cTt(i11);
        zKBAd.sVizei(16);
        return new InternalFrame(strEImdmIyv, strEImdmIyv2, zKBAd.eImdmIyv(i12 - 16));
    }

    public static TextInformationFrame oZ7qYn(int i10, String str, ZKBAd zKBAd) {
        int iUYRSwDm = zKBAd.uYRSwDm();
        if (zKBAd.uYRSwDm() == 1684108385) {
            zKBAd.sVizei(8);
            return new TextInformationFrame(str, null, zKBAd.eImdmIyv(iUYRSwDm - 16));
        }
        String strValueOf = String.valueOf(MY3jR.eszJ2B0a(i10));
        O5Z56VT6.rjljd6i("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse text attribute: ".concat(strValueOf) : new String("Failed to parse text attribute: "));
        return null;
    }

    public static MdtaMetadataEntry osx7Pl0E(ZKBAd zKBAd, int i10, String str) {
        while (true) {
            int iIvfTYNl = zKBAd.ivfTYNl();
            if (iIvfTYNl >= i10) {
                return null;
            }
            int iUYRSwDm = zKBAd.uYRSwDm();
            if (zKBAd.uYRSwDm() == 1684108385) {
                int iUYRSwDm2 = zKBAd.uYRSwDm();
                int iUYRSwDm3 = zKBAd.uYRSwDm();
                int i11 = iUYRSwDm - 16;
                byte[] bArr = new byte[i11];
                zKBAd.zPJpxWz(bArr, 0, i11);
                return new MdtaMetadataEntry(str, bArr, iUYRSwDm3, iUYRSwDm2);
            }
            zKBAd.fIz14cTt(iIvfTYNl + iUYRSwDm);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    public static void q1ORKN(int i10, Metadata metadata, Metadata metadata2, LzHtV.AAnYcst aAnYcst, Metadata... metadataArr) {
        Metadata metadata3 = new Metadata(new Metadata.Entry[0]);
        if (i10 == 1) {
            if (metadata == null) {
                metadata = metadata3;
                break;
            }
        } else {
            if (i10 != 2 || metadata2 == null) {
                metadata = metadata3;
                break;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= metadata2.zDWsfFRp()) {
                    metadata = metadata3;
                    break;
                }
                Metadata.Entry entryELbhX59K = metadata2.eLbhX59K(i11);
                if (entryELbhX59K instanceof MdtaMetadataEntry) {
                    MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) entryELbhX59K;
                    if ("com.android.capture.fps".equals(mdtaMetadataEntry.njNibPNp)) {
                        metadata = new Metadata(mdtaMetadataEntry);
                        break;
                    }
                }
                i11++;
            }
        }
        for (Metadata metadata4 : metadataArr) {
            metadata = metadata.aXYSYCVY(metadata4);
        }
        if (metadata.zDWsfFRp() > 0) {
            aAnYcst.jNLC3lHE(metadata);
        }
    }

    public static void qLLw0g(int i10, l1vhbl.O5Z56VT6 o5z56vt6, LzHtV.AAnYcst aAnYcst) {
        if (i10 == 1 && o5z56vt6.eszJ2B0a()) {
            aAnYcst.ydGaB1bU(o5z56vt6.eszJ2B0a).aNB31q(o5z56vt6.aXYSYCVY);
        }
    }

    public static Id3Frame rjljd6i(int i10, String str, ZKBAd zKBAd, boolean z10, boolean z11) {
        int iZPJpxWz = zPJpxWz(zKBAd);
        if (z11) {
            iZPJpxWz = Math.min(1, iZPJpxWz);
        }
        if (iZPJpxWz >= 0) {
            return z10 ? new TextInformationFrame(str, null, Integer.toString(iZPJpxWz)) : new CommentFrame("und", str, Integer.toString(iZPJpxWz));
        }
        String strValueOf = String.valueOf(MY3jR.eszJ2B0a(i10));
        O5Z56VT6.rjljd6i("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse uint8 attribute: ".concat(strValueOf) : new String("Failed to parse uint8 attribute: "));
        return null;
    }

    public static TextInformationFrame zDWsfFRp(int i10, String str, ZKBAd zKBAd) {
        int iUYRSwDm = zKBAd.uYRSwDm();
        if (zKBAd.uYRSwDm() == 1684108385 && iUYRSwDm >= 22) {
            zKBAd.sVizei(10);
            int iD3penA = zKBAd.d3penA();
            if (iD3penA > 0) {
                StringBuilder sb2 = new StringBuilder(11);
                sb2.append(iD3penA);
                String string = sb2.toString();
                int iD3penA2 = zKBAd.d3penA();
                if (iD3penA2 > 0) {
                    String strValueOf = String.valueOf(string);
                    StringBuilder sb3 = new StringBuilder(strValueOf.length() + 12);
                    sb3.append(strValueOf);
                    sb3.append("/");
                    sb3.append(iD3penA2);
                    string = sb3.toString();
                }
                return new TextInformationFrame(str, null, string);
            }
        }
        String strValueOf2 = String.valueOf(MY3jR.eszJ2B0a(i10));
        O5Z56VT6.rjljd6i("MetadataUtil", strValueOf2.length() != 0 ? "Failed to parse index/count attribute: ".concat(strValueOf2) : new String("Failed to parse index/count attribute: "));
        return null;
    }

    public static int zPJpxWz(ZKBAd zKBAd) {
        zKBAd.sVizei(4);
        if (zKBAd.uYRSwDm() == 1684108385) {
            zKBAd.sVizei(8);
            return zKBAd.jdF33N();
        }
        O5Z56VT6.rjljd6i("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }
}
