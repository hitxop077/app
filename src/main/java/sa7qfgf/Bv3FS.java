package sa7qfgf;

import android.graphics.Matrix;
import android.util.Xml;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ViewHolderFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DefaultHandler2;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Bv3FS {
    public int zDWsfFRp;
    public sa7qfgf.GU39Hcg eszJ2B0a = null;
    public sa7qfgf.GU39Hcg.RNKsLmd aXYSYCVY = null;
    public boolean eLbhX59K = false;
    public boolean ivfTYNl = false;
    public GU39Hcg osx7Pl0E = null;
    public StringBuilder dUI84 = null;
    public boolean oZ7qYn = false;
    public StringBuilder rjljd6i = null;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static final Map eszJ2B0a;

        static {
            HashMap map = new HashMap(10);
            eszJ2B0a = map;
            map.put("none", sa7qfgf.N1vNRFSd.MY3jR.none);
            map.put("xMinYMin", sa7qfgf.N1vNRFSd.MY3jR.xMinYMin);
            map.put("xMidYMin", sa7qfgf.N1vNRFSd.MY3jR.xMidYMin);
            map.put("xMaxYMin", sa7qfgf.N1vNRFSd.MY3jR.xMaxYMin);
            map.put("xMinYMid", sa7qfgf.N1vNRFSd.MY3jR.xMinYMid);
            map.put("xMidYMid", sa7qfgf.N1vNRFSd.MY3jR.xMidYMid);
            map.put("xMaxYMid", sa7qfgf.N1vNRFSd.MY3jR.xMaxYMid);
            map.put("xMinYMax", sa7qfgf.N1vNRFSd.MY3jR.xMinYMax);
            map.put("xMidYMax", sa7qfgf.N1vNRFSd.MY3jR.xMidYMax);
            map.put("xMaxYMax", sa7qfgf.N1vNRFSd.MY3jR.xMaxYMax);
        }

        public static sa7qfgf.N1vNRFSd.MY3jR eszJ2B0a(String str) {
            return (sa7qfgf.N1vNRFSd.MY3jR) eszJ2B0a.get(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum GU39Hcg {
        svg,
        a,
        circle,
        clipPath,
        defs,
        desc,
        ellipse,
        g,
        image,
        line,
        linearGradient,
        marker,
        mask,
        path,
        pattern,
        polygon,
        polyline,
        radialGradient,
        rect,
        solidColor,
        stop,
        style,
        SWITCH,
        symbol,
        text,
        textPath,
        title,
        tref,
        tspan,
        use,
        view,
        UNSUPPORTED;

        private static final Map<String, GU39Hcg> cache = new HashMap();

        public static GU39Hcg fromString(String str) {
            GU39Hcg gU39Hcg = cache.get(str);
            return gU39Hcg != null ? gU39Hcg : UNSUPPORTED;
        }

        static {
            for (GU39Hcg gU39Hcg : values()) {
                if (gU39Hcg == SWITCH) {
                    cache.put("switch", gU39Hcg);
                } else if (gU39Hcg != UNSUPPORTED) {
                    cache.put(gU39Hcg.name(), gU39Hcg);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW {
        public int eLbhX59K;
        public String eszJ2B0a;
        public int aXYSYCVY = 0;
        public sa7qfgf.LNd998w zDWsfFRp = new sa7qfgf.LNd998w();

        public HicDZW(String str) {
            this.eLbhX59K = 0;
            String strTrim = str.trim();
            this.eszJ2B0a = strTrim;
            this.eLbhX59K = strTrim.length();
        }

        public String aXYSYCVY() {
            int i10 = this.aXYSYCVY;
            while (!oZ7qYn() && !qLLw0g(this.eszJ2B0a.charAt(this.aXYSYCVY))) {
                this.aXYSYCVY++;
            }
            String strSubstring = this.eszJ2B0a.substring(i10, this.aXYSYCVY);
            this.aXYSYCVY = i10;
            return strSubstring;
        }

        public sa7qfgf.GU39Hcg.Db8eU7XV bsO5Vo() {
            if (oZ7qYn()) {
                return null;
            }
            if (this.eszJ2B0a.charAt(this.aXYSYCVY) == '%') {
                this.aXYSYCVY++;
                return sa7qfgf.GU39Hcg.Db8eU7XV.percent;
            }
            int i10 = this.aXYSYCVY;
            if (i10 > this.eLbhX59K - 2) {
                return null;
            }
            try {
                sa7qfgf.GU39Hcg.Db8eU7XV db8eU7XVValueOf = sa7qfgf.GU39Hcg.Db8eU7XV.valueOf(this.eszJ2B0a.substring(i10, i10 + 2).toLowerCase(Locale.US));
                this.aXYSYCVY += 2;
                return db8eU7XVValueOf;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public float c1pvtY() {
            mK94T();
            float fAXYSYCVY = this.zDWsfFRp.aXYSYCVY(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
            if (!Float.isNaN(fAXYSYCVY)) {
                this.aXYSYCVY = this.zDWsfFRp.eszJ2B0a();
            }
            return fAXYSYCVY;
        }

        public boolean dUI84(String str) {
            int length = str.length();
            int i10 = this.aXYSYCVY;
            boolean z10 = i10 <= this.eLbhX59K - length && this.eszJ2B0a.substring(i10, i10 + length).equals(str);
            if (z10) {
                this.aXYSYCVY += length;
            }
            return z10;
        }

        public String eImdmIyv() {
            if (oZ7qYn()) {
                return null;
            }
            int i10 = this.aXYSYCVY;
            this.aXYSYCVY = this.eLbhX59K;
            return this.eszJ2B0a.substring(i10);
        }

        public Boolean eLbhX59K(Object obj) {
            if (obj == null) {
                return null;
            }
            mK94T();
            return uTIfLNK0();
        }

        public void eTQUrp() {
            while (true) {
                int i10 = this.aXYSYCVY;
                if (i10 >= this.eLbhX59K || !qLLw0g(this.eszJ2B0a.charAt(i10))) {
                    return;
                } else {
                    this.aXYSYCVY++;
                }
            }
        }

        public int eszJ2B0a() {
            int i10 = this.aXYSYCVY;
            int i11 = this.eLbhX59K;
            if (i10 == i11) {
                return -1;
            }
            int i12 = i10 + 1;
            this.aXYSYCVY = i12;
            if (i12 < i11) {
                return this.eszJ2B0a.charAt(i12);
            }
            return -1;
        }

        public float ivfTYNl(Boolean bool) {
            if (bool == null) {
                return Float.NaN;
            }
            mK94T();
            return uYRSwDm();
        }

        public String jAM6dcNA() {
            return oyaOvpOs(' ', false);
        }

        public boolean mK94T() {
            eTQUrp();
            int i10 = this.aXYSYCVY;
            if (i10 == this.eLbhX59K || this.eszJ2B0a.charAt(i10) != ',') {
                return false;
            }
            this.aXYSYCVY++;
            eTQUrp();
            return true;
        }

        public sa7qfgf.GU39Hcg.VI3TfJlk mTWLV() {
            float fUYRSwDm = uYRSwDm();
            if (Float.isNaN(fUYRSwDm)) {
                return null;
            }
            sa7qfgf.GU39Hcg.Db8eU7XV db8eU7XVBsO5Vo = bsO5Vo();
            return db8eU7XVBsO5Vo == null ? new sa7qfgf.GU39Hcg.VI3TfJlk(fUYRSwDm, sa7qfgf.GU39Hcg.Db8eU7XV.px) : new sa7qfgf.GU39Hcg.VI3TfJlk(fUYRSwDm, db8eU7XVBsO5Vo);
        }

        public String n84TFkA9(char c10) {
            return oyaOvpOs(c10, true);
        }

        public boolean oZ7qYn() {
            return this.aXYSYCVY == this.eLbhX59K;
        }

        public boolean osx7Pl0E(char c10) {
            int i10 = this.aXYSYCVY;
            boolean z10 = i10 < this.eLbhX59K && this.eszJ2B0a.charAt(i10) == c10;
            if (z10) {
                this.aXYSYCVY++;
            }
            return z10;
        }

        public String oyaOvpOs(char c10, boolean z10) {
            if (oZ7qYn()) {
                return null;
            }
            char cCharAt = this.eszJ2B0a.charAt(this.aXYSYCVY);
            if ((!z10 && qLLw0g(cCharAt)) || cCharAt == c10) {
                return null;
            }
            int i10 = this.aXYSYCVY;
            int iEszJ2B0a = eszJ2B0a();
            while (iEszJ2B0a != -1 && iEszJ2B0a != c10 && (z10 || !qLLw0g(iEszJ2B0a))) {
                iEszJ2B0a = eszJ2B0a();
            }
            return this.eszJ2B0a.substring(i10, this.aXYSYCVY);
        }

        public Integer q1ORKN() {
            int i10 = this.aXYSYCVY;
            if (i10 == this.eLbhX59K) {
                return null;
            }
            String str = this.eszJ2B0a;
            this.aXYSYCVY = i10 + 1;
            return Integer.valueOf(str.charAt(i10));
        }

        public boolean qLLw0g(int i10) {
            return i10 == 32 || i10 == 10 || i10 == 13 || i10 == 9;
        }

        public String rJCQt16() {
            if (oZ7qYn()) {
                return null;
            }
            int i10 = this.aXYSYCVY;
            char cCharAt = this.eszJ2B0a.charAt(i10);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            int iEszJ2B0a = eszJ2B0a();
            while (iEszJ2B0a != -1 && iEszJ2B0a != cCharAt) {
                iEszJ2B0a = eszJ2B0a();
            }
            if (iEszJ2B0a == -1) {
                this.aXYSYCVY = i10;
                return null;
            }
            int i11 = this.aXYSYCVY;
            this.aXYSYCVY = i11 + 1;
            return this.eszJ2B0a.substring(i10 + 1, i11);
        }

        public boolean rjljd6i() {
            int i10 = this.aXYSYCVY;
            if (i10 == this.eLbhX59K) {
                return false;
            }
            char cCharAt = this.eszJ2B0a.charAt(i10);
            if (cCharAt < 'a' || cCharAt > 'z') {
                return cCharAt >= 'A' && cCharAt <= 'Z';
            }
            return true;
        }

        public String rtsRj(char c10) {
            return oyaOvpOs(c10, false);
        }

        public String sMxPLer() {
            if (oZ7qYn()) {
                return null;
            }
            int i10 = this.aXYSYCVY;
            char cCharAt = this.eszJ2B0a.charAt(i10);
            if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
                this.aXYSYCVY = i10;
                return null;
            }
            int iEszJ2B0a = eszJ2B0a();
            while (true) {
                if ((iEszJ2B0a < 65 || iEszJ2B0a > 90) && (iEszJ2B0a < 97 || iEszJ2B0a > 122)) {
                    break;
                }
                iEszJ2B0a = eszJ2B0a();
            }
            return this.eszJ2B0a.substring(i10, this.aXYSYCVY);
        }

        public Boolean uTIfLNK0() {
            int i10 = this.aXYSYCVY;
            if (i10 == this.eLbhX59K) {
                return null;
            }
            char cCharAt = this.eszJ2B0a.charAt(i10);
            if (cCharAt != '0' && cCharAt != '1') {
                return null;
            }
            this.aXYSYCVY++;
            return Boolean.valueOf(cCharAt == '1');
        }

        public float uYRSwDm() {
            float fAXYSYCVY = this.zDWsfFRp.aXYSYCVY(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
            if (!Float.isNaN(fAXYSYCVY)) {
                this.aXYSYCVY = this.zDWsfFRp.eszJ2B0a();
            }
            return fAXYSYCVY;
        }

        public String yxejkub() {
            if (oZ7qYn()) {
                return null;
            }
            int i10 = this.aXYSYCVY;
            int iCharAt = this.eszJ2B0a.charAt(i10);
            while (true) {
                if ((iCharAt < 97 || iCharAt > 122) && (iCharAt < 65 || iCharAt > 90)) {
                    break;
                }
                iCharAt = eszJ2B0a();
            }
            int i11 = this.aXYSYCVY;
            while (qLLw0g(iCharAt)) {
                iCharAt = eszJ2B0a();
            }
            if (iCharAt == 40) {
                this.aXYSYCVY++;
                return this.eszJ2B0a.substring(i10, i11);
            }
            this.aXYSYCVY = i10;
            return null;
        }

        public float zDWsfFRp(float f10) {
            if (Float.isNaN(f10)) {
                return Float.NaN;
            }
            mK94T();
            return uYRSwDm();
        }

        public boolean zPJpxWz(int i10) {
            return i10 == 10 || i10 == 13;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements Attributes {
        public XmlPullParser eszJ2B0a;

        public JQAVH(XmlPullParser xmlPullParser) {
            this.eszJ2B0a = xmlPullParser;
        }

        @Override // org.xml.sax.Attributes
        public int getIndex(String str, String str2) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public int getLength() {
            return this.eszJ2B0a.getAttributeCount();
        }

        @Override // org.xml.sax.Attributes
        public String getLocalName(int i10) {
            return this.eszJ2B0a.getAttributeName(i10);
        }

        @Override // org.xml.sax.Attributes
        public String getQName(int i10) {
            String attributeName = this.eszJ2B0a.getAttributeName(i10);
            if (this.eszJ2B0a.getAttributePrefix(i10) == null) {
                return attributeName;
            }
            return this.eszJ2B0a.getAttributePrefix(i10) + ':' + attributeName;
        }

        @Override // org.xml.sax.Attributes
        public String getType(int i10) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getURI(int i10) {
            return this.eszJ2B0a.getAttributeNamespace(i10);
        }

        @Override // org.xml.sax.Attributes
        public String getValue(int i10) {
            return this.eszJ2B0a.getAttributeValue(i10);
        }

        @Override // org.xml.sax.Attributes
        public int getIndex(String str) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public String getType(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getValue(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getType(String str) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getValue(String str) {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public static final Map eszJ2B0a;

        static {
            HashMap map = new HashMap(9);
            eszJ2B0a = map;
            sa7qfgf.GU39Hcg.Db8eU7XV db8eU7XV = sa7qfgf.GU39Hcg.Db8eU7XV.pt;
            map.put("xx-small", new sa7qfgf.GU39Hcg.VI3TfJlk(0.694f, db8eU7XV));
            map.put("x-small", new sa7qfgf.GU39Hcg.VI3TfJlk(0.833f, db8eU7XV));
            map.put("small", new sa7qfgf.GU39Hcg.VI3TfJlk(10.0f, db8eU7XV));
            map.put("medium", new sa7qfgf.GU39Hcg.VI3TfJlk(12.0f, db8eU7XV));
            map.put(ViewHolderFactory.LARGE, new sa7qfgf.GU39Hcg.VI3TfJlk(14.4f, db8eU7XV));
            map.put("x-large", new sa7qfgf.GU39Hcg.VI3TfJlk(17.3f, db8eU7XV));
            map.put("xx-large", new sa7qfgf.GU39Hcg.VI3TfJlk(20.7f, db8eU7XV));
            sa7qfgf.GU39Hcg.Db8eU7XV db8eU7XV2 = sa7qfgf.GU39Hcg.Db8eU7XV.percent;
            map.put("smaller", new sa7qfgf.GU39Hcg.VI3TfJlk(83.33f, db8eU7XV2));
            map.put("larger", new sa7qfgf.GU39Hcg.VI3TfJlk(120.0f, db8eU7XV2));
        }

        public static sa7qfgf.GU39Hcg.VI3TfJlk eszJ2B0a(String str) {
            return (sa7qfgf.GU39Hcg.VI3TfJlk) eszJ2B0a.get(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[W7Cnq5.values().length];
            aXYSYCVY = iArr;
            try {
                iArr[W7Cnq5.x.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                aXYSYCVY[W7Cnq5.y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                aXYSYCVY[W7Cnq5.width.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                aXYSYCVY[W7Cnq5.height.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                aXYSYCVY[W7Cnq5.version.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                aXYSYCVY[W7Cnq5.href.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                aXYSYCVY[W7Cnq5.preserveAspectRatio.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                aXYSYCVY[W7Cnq5.d.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                aXYSYCVY[W7Cnq5.pathLength.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                aXYSYCVY[W7Cnq5.rx.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                aXYSYCVY[W7Cnq5.ry.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                aXYSYCVY[W7Cnq5.cx.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                aXYSYCVY[W7Cnq5.cy.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                aXYSYCVY[W7Cnq5.r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                aXYSYCVY[W7Cnq5.x1.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                aXYSYCVY[W7Cnq5.y1.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                aXYSYCVY[W7Cnq5.x2.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                aXYSYCVY[W7Cnq5.y2.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                aXYSYCVY[W7Cnq5.dx.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                aXYSYCVY[W7Cnq5.dy.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                aXYSYCVY[W7Cnq5.requiredFeatures.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                aXYSYCVY[W7Cnq5.requiredExtensions.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                aXYSYCVY[W7Cnq5.systemLanguage.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                aXYSYCVY[W7Cnq5.requiredFormats.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                aXYSYCVY[W7Cnq5.requiredFonts.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                aXYSYCVY[W7Cnq5.refX.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                aXYSYCVY[W7Cnq5.refY.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                aXYSYCVY[W7Cnq5.markerWidth.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                aXYSYCVY[W7Cnq5.markerHeight.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                aXYSYCVY[W7Cnq5.markerUnits.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                aXYSYCVY[W7Cnq5.orient.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                aXYSYCVY[W7Cnq5.gradientUnits.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                aXYSYCVY[W7Cnq5.gradientTransform.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                aXYSYCVY[W7Cnq5.spreadMethod.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                aXYSYCVY[W7Cnq5.fx.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                aXYSYCVY[W7Cnq5.fy.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                aXYSYCVY[W7Cnq5.offset.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                aXYSYCVY[W7Cnq5.clipPathUnits.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                aXYSYCVY[W7Cnq5.startOffset.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                aXYSYCVY[W7Cnq5.patternUnits.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                aXYSYCVY[W7Cnq5.patternContentUnits.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                aXYSYCVY[W7Cnq5.patternTransform.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                aXYSYCVY[W7Cnq5.maskUnits.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                aXYSYCVY[W7Cnq5.maskContentUnits.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                aXYSYCVY[W7Cnq5.style.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                aXYSYCVY[W7Cnq5.CLASS.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                aXYSYCVY[W7Cnq5.fill.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                aXYSYCVY[W7Cnq5.fill_rule.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                aXYSYCVY[W7Cnq5.fill_opacity.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                aXYSYCVY[W7Cnq5.stroke.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                aXYSYCVY[W7Cnq5.stroke_opacity.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                aXYSYCVY[W7Cnq5.stroke_width.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                aXYSYCVY[W7Cnq5.stroke_linecap.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                aXYSYCVY[W7Cnq5.stroke_linejoin.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                aXYSYCVY[W7Cnq5.stroke_miterlimit.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                aXYSYCVY[W7Cnq5.stroke_dasharray.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                aXYSYCVY[W7Cnq5.stroke_dashoffset.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                aXYSYCVY[W7Cnq5.opacity.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                aXYSYCVY[W7Cnq5.color.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                aXYSYCVY[W7Cnq5.font.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                aXYSYCVY[W7Cnq5.font_family.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                aXYSYCVY[W7Cnq5.font_size.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                aXYSYCVY[W7Cnq5.font_weight.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                aXYSYCVY[W7Cnq5.font_style.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                aXYSYCVY[W7Cnq5.text_decoration.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                aXYSYCVY[W7Cnq5.direction.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                aXYSYCVY[W7Cnq5.text_anchor.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                aXYSYCVY[W7Cnq5.overflow.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                aXYSYCVY[W7Cnq5.marker.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                aXYSYCVY[W7Cnq5.marker_start.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                aXYSYCVY[W7Cnq5.marker_mid.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                aXYSYCVY[W7Cnq5.marker_end.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                aXYSYCVY[W7Cnq5.display.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                aXYSYCVY[W7Cnq5.visibility.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                aXYSYCVY[W7Cnq5.stop_color.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                aXYSYCVY[W7Cnq5.stop_opacity.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                aXYSYCVY[W7Cnq5.clip.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                aXYSYCVY[W7Cnq5.clip_path.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                aXYSYCVY[W7Cnq5.clip_rule.ordinal()] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                aXYSYCVY[W7Cnq5.mask.ordinal()] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                aXYSYCVY[W7Cnq5.solid_color.ordinal()] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                aXYSYCVY[W7Cnq5.solid_opacity.ordinal()] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                aXYSYCVY[W7Cnq5.viewport_fill.ordinal()] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                aXYSYCVY[W7Cnq5.viewport_fill_opacity.ordinal()] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                aXYSYCVY[W7Cnq5.vector_effect.ordinal()] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                aXYSYCVY[W7Cnq5.image_rendering.ordinal()] = 86;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                aXYSYCVY[W7Cnq5.viewBox.ordinal()] = 87;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                aXYSYCVY[W7Cnq5.type.ordinal()] = 88;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                aXYSYCVY[W7Cnq5.media.ordinal()] = 89;
            } catch (NoSuchFieldError unused89) {
            }
            int[] iArr2 = new int[GU39Hcg.values().length];
            eszJ2B0a = iArr2;
            try {
                iArr2[GU39Hcg.svg.ordinal()] = 1;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                eszJ2B0a[GU39Hcg.g.ordinal()] = 2;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                eszJ2B0a[GU39Hcg.a.ordinal()] = 3;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                eszJ2B0a[GU39Hcg.defs.ordinal()] = 4;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                eszJ2B0a[GU39Hcg.use.ordinal()] = 5;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                eszJ2B0a[GU39Hcg.path.ordinal()] = 6;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                eszJ2B0a[GU39Hcg.rect.ordinal()] = 7;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                eszJ2B0a[GU39Hcg.circle.ordinal()] = 8;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                eszJ2B0a[GU39Hcg.ellipse.ordinal()] = 9;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                eszJ2B0a[GU39Hcg.line.ordinal()] = 10;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                eszJ2B0a[GU39Hcg.polyline.ordinal()] = 11;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                eszJ2B0a[GU39Hcg.polygon.ordinal()] = 12;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                eszJ2B0a[GU39Hcg.text.ordinal()] = 13;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                eszJ2B0a[GU39Hcg.tspan.ordinal()] = 14;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                eszJ2B0a[GU39Hcg.tref.ordinal()] = 15;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                eszJ2B0a[GU39Hcg.SWITCH.ordinal()] = 16;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                eszJ2B0a[GU39Hcg.symbol.ordinal()] = 17;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                eszJ2B0a[GU39Hcg.marker.ordinal()] = 18;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                eszJ2B0a[GU39Hcg.linearGradient.ordinal()] = 19;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                eszJ2B0a[GU39Hcg.radialGradient.ordinal()] = 20;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                eszJ2B0a[GU39Hcg.stop.ordinal()] = 21;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                eszJ2B0a[GU39Hcg.title.ordinal()] = 22;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                eszJ2B0a[GU39Hcg.desc.ordinal()] = 23;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                eszJ2B0a[GU39Hcg.clipPath.ordinal()] = 24;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                eszJ2B0a[GU39Hcg.textPath.ordinal()] = 25;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                eszJ2B0a[GU39Hcg.pattern.ordinal()] = 26;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                eszJ2B0a[GU39Hcg.image.ordinal()] = 27;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                eszJ2B0a[GU39Hcg.view.ordinal()] = 28;
            } catch (NoSuchFieldError unused117) {
            }
            try {
                eszJ2B0a[GU39Hcg.mask.ordinal()] = 29;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                eszJ2B0a[GU39Hcg.style.ordinal()] = 30;
            } catch (NoSuchFieldError unused119) {
            }
            try {
                eszJ2B0a[GU39Hcg.solidColor.ordinal()] = 31;
            } catch (NoSuchFieldError unused120) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd {
        public static final Map eszJ2B0a;

        static {
            HashMap map = new HashMap(13);
            eszJ2B0a = map;
            map.put("normal", 400);
            map.put("bold", 700);
            map.put("bolder", 1);
            map.put("lighter", -1);
            map.put("100", 100);
            map.put("200", 200);
            map.put("300", 300);
            map.put("400", 400);
            map.put(SFMiYa.SERVER_ERROR_500, 500);
            map.put("600", Integer.valueOf(SFMiYa.REQUEST_CODE_SEND_FEEDBACK));
            map.put(SFMiYa.NETWORK_ERROR_CODE, 700);
            map.put("800", 800);
            map.put("900", 900);
        }

        public static Integer eszJ2B0a(String str) {
            return (Integer) eszJ2B0a.get(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public static final Map eszJ2B0a;

        static {
            HashMap map = new HashMap(47);
            eszJ2B0a = map;
            map.put("aliceblue", -984833);
            map.put("antiquewhite", -332841);
            map.put("aqua", -16711681);
            map.put("aquamarine", -8388652);
            map.put("azure", -983041);
            map.put("beige", -657956);
            map.put("bisque", -6972);
            map.put("black", Integer.valueOf(SFMiYa.QR_KEY_BLACK));
            map.put("blanchedalmond", -5171);
            map.put("blue", -16776961);
            map.put("blueviolet", -7722014);
            map.put("brown", -5952982);
            map.put("burlywood", -2180985);
            map.put("cadetblue", -10510688);
            map.put("chartreuse", -8388864);
            map.put("chocolate", -2987746);
            map.put("coral", -32944);
            map.put("cornflowerblue", -10185235);
            map.put("cornsilk", -1828);
            map.put("crimson", -2354116);
            map.put("cyan", -16711681);
            map.put("darkblue", -16777077);
            map.put("darkcyan", -16741493);
            map.put("darkgoldenrod", -4684277);
            map.put("darkgray", -5658199);
            map.put("darkgreen", -16751616);
            map.put("darkgrey", -5658199);
            map.put("darkkhaki", -4343957);
            map.put("darkmagenta", -7667573);
            map.put("darkolivegreen", -11179217);
            map.put("darkorange", -29696);
            map.put("darkorchid", -6737204);
            map.put("darkred", -7667712);
            map.put("darksalmon", -1468806);
            map.put("darkseagreen", -7357297);
            map.put("darkslateblue", -12042869);
            map.put("darkslategray", -13676721);
            map.put("darkslategrey", -13676721);
            map.put("darkturquoise", -16724271);
            map.put("darkviolet", -7077677);
            map.put("deeppink", -60269);
            map.put("deepskyblue", -16728065);
            map.put("dimgray", -9868951);
            map.put("dimgrey", -9868951);
            map.put("dodgerblue", -14774017);
            map.put("firebrick", -5103070);
            map.put("floralwhite", -1296);
            map.put("forestgreen", -14513374);
            map.put("fuchsia", -65281);
            map.put("gainsboro", -2302756);
            map.put("ghostwhite", -460545);
            map.put("gold", -10496);
            map.put("goldenrod", -2448096);
            map.put("gray", -8355712);
            map.put(SFMiYa.ORDER_SUMMARY_STATUS_COLOR_GREEN, -16744448);
            map.put("greenyellow", -5374161);
            map.put(SFMiYa.ORDER_SUMMARY_STATUS_COLOR_GREY, -8355712);
            map.put("honeydew", -983056);
            map.put("hotpink", -38476);
            map.put("indianred", -3318692);
            map.put("indigo", -11861886);
            map.put("ivory", -16);
            map.put("khaki", -989556);
            map.put("lavender", -1644806);
            map.put("lavenderblush", -3851);
            map.put("lawngreen", -8586240);
            map.put("lemonchiffon", -1331);
            map.put("lightblue", -5383962);
            map.put("lightcoral", -1015680);
            map.put("lightcyan", -2031617);
            map.put("lightgoldenrodyellow", -329006);
            map.put("lightgray", -2894893);
            map.put("lightgreen", -7278960);
            map.put("lightgrey", -2894893);
            map.put("lightpink", -18751);
            map.put("lightsalmon", -24454);
            map.put("lightseagreen", -14634326);
            map.put("lightskyblue", -7876870);
            map.put("lightslategray", -8943463);
            map.put("lightslategrey", -8943463);
            map.put("lightsteelblue", -5192482);
            map.put("lightyellow", -32);
            map.put("lime", -16711936);
            map.put("limegreen", -13447886);
            map.put("linen", -331546);
            map.put("magenta", -65281);
            map.put("maroon", -8388608);
            map.put("mediumaquamarine", -10039894);
            map.put("mediumblue", -16777011);
            map.put("mediumorchid", -4565549);
            map.put("mediumpurple", -7114533);
            map.put("mediumseagreen", -12799119);
            map.put("mediumslateblue", -8689426);
            map.put("mediumspringgreen", -16713062);
            map.put("mediumturquoise", -12004916);
            map.put("mediumvioletred", -3730043);
            map.put("midnightblue", -15132304);
            map.put("mintcream", -655366);
            map.put("mistyrose", -6943);
            map.put("moccasin", -6987);
            map.put("navajowhite", -8531);
            map.put("navy", -16777088);
            map.put("oldlace", -133658);
            map.put("olive", -8355840);
            map.put("olivedrab", -9728477);
            map.put("orange", -23296);
            map.put("orangered", -47872);
            map.put("orchid", -2461482);
            map.put("palegoldenrod", -1120086);
            map.put("palegreen", -6751336);
            map.put("paleturquoise", -5247250);
            map.put("palevioletred", -2396013);
            map.put("papayawhip", -4139);
            map.put("peachpuff", -9543);
            map.put("peru", -3308225);
            map.put("pink", -16181);
            map.put("plum", -2252579);
            map.put("powderblue", -5185306);
            map.put("purple", -8388480);
            map.put("rebeccapurple", -10079335);
            map.put(SFMiYa.ORDER_SUMMARY_STATUS_COLOR_RED, -65536);
            map.put("rosybrown", -4419697);
            map.put("royalblue", -12490271);
            map.put("saddlebrown", -7650029);
            map.put("salmon", -360334);
            map.put("sandybrown", -744352);
            map.put("seagreen", -13726889);
            map.put("seashell", -2578);
            map.put("sienna", -6270419);
            map.put("silver", -4144960);
            map.put("skyblue", -7876885);
            map.put("slateblue", -9807155);
            map.put("slategray", -9404272);
            map.put("slategrey", -9404272);
            map.put("snow", -1286);
            map.put("springgreen", -16711809);
            map.put("steelblue", -12156236);
            map.put("tan", -2968436);
            map.put("teal", -16744320);
            map.put("thistle", -2572328);
            map.put("tomato", -40121);
            map.put("turquoise", -12525360);
            map.put("violet", -1146130);
            map.put("wheat", -663885);
            map.put("white", -1);
            map.put("whitesmoke", -657931);
            map.put("yellow", -256);
            map.put("yellowgreen", -6632142);
            map.put("transparent", 0);
        }

        public static Integer eszJ2B0a(String str) {
            return (Integer) eszJ2B0a.get(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum W7Cnq5 {
        CLASS,
        clip,
        clip_path,
        clipPathUnits,
        clip_rule,
        color,
        cx,
        cy,
        direction,
        dx,
        dy,
        fx,
        fy,
        d,
        display,
        fill,
        fill_rule,
        fill_opacity,
        font,
        font_family,
        font_size,
        font_weight,
        font_style,
        gradientTransform,
        gradientUnits,
        height,
        href,
        image_rendering,
        marker,
        marker_start,
        marker_mid,
        marker_end,
        markerHeight,
        markerUnits,
        markerWidth,
        mask,
        maskContentUnits,
        maskUnits,
        media,
        offset,
        opacity,
        orient,
        overflow,
        pathLength,
        patternContentUnits,
        patternTransform,
        patternUnits,
        points,
        preserveAspectRatio,
        r,
        refX,
        refY,
        requiredFeatures,
        requiredExtensions,
        requiredFormats,
        requiredFonts,
        rx,
        ry,
        solid_color,
        solid_opacity,
        spreadMethod,
        startOffset,
        stop_color,
        stop_opacity,
        stroke,
        stroke_dasharray,
        stroke_dashoffset,
        stroke_linecap,
        stroke_linejoin,
        stroke_miterlimit,
        stroke_opacity,
        stroke_width,
        style,
        systemLanguage,
        text_anchor,
        text_decoration,
        transform,
        type,
        vector_effect,
        version,
        viewBox,
        width,
        x,
        y,
        x1,
        y1,
        x2,
        y2,
        viewport_fill,
        viewport_fill_opacity,
        visibility,
        UNSUPPORTED;

        private static final Map<String, W7Cnq5> cache = new HashMap();

        static {
            for (W7Cnq5 w7Cnq5 : values()) {
                if (w7Cnq5 == CLASS) {
                    cache.put(Item.KEY_CLASS, w7Cnq5);
                } else if (w7Cnq5 != UNSUPPORTED) {
                    cache.put(w7Cnq5.name().replace('_', '-'), w7Cnq5);
                }
            }
        }

        public static W7Cnq5 fromString(String str) {
            W7Cnq5 w7Cnq5 = cache.get(str);
            return w7Cnq5 != null ? w7Cnq5 : UNSUPPORTED;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends DefaultHandler2 {
        public XbU7b() {
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i10, int i11) {
            Bv3FS.this.wzitIAJ8(new String(cArr, i10, i11));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endDocument() {
            Bv3FS.this.yxejkub();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) {
            Bv3FS.this.mTWLV(str, str2, str3);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void processingInstruction(String str, String str2) {
            Bv3FS.this.jAM6dcNA(str, Bv3FS.this.cNOKsX(new HicDZW(str2)));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startDocument() {
            Bv3FS.this.jQ1un5PA();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) throws Lx1jI {
            Bv3FS.this.k85yoboL(str, str2, str3, attributes);
        }

        public /* synthetic */ XbU7b(Bv3FS bv3FS, MY3jR mY3jR) {
            this();
        }
    }

    public static Set aB0u11(String str) {
        HicDZW hicDZW = new HicDZW(str);
        HashSet hashSet = new HashSet();
        while (!hicDZW.oZ7qYn()) {
            String strJAM6dcNA = hicDZW.jAM6dcNA();
            if (strJAM6dcNA.startsWith("http://www.w3.org/TR/SVG11/feature#")) {
                hashSet.add(strJAM6dcNA.substring(35));
            } else {
                hashSet.add("UNSUPPORTED");
            }
            hicDZW.eTQUrp();
        }
        return hashSet;
    }

    public static sa7qfgf.GU39Hcg.RFQ3AA8 akPTh9t(String str) {
        if ("auto".equals(str) || !str.startsWith("rect(")) {
            return null;
        }
        HicDZW hicDZW = new HicDZW(str.substring(5));
        hicDZW.eTQUrp();
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkRCZ0V = rCZ0V(hicDZW);
        hicDZW.mK94T();
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkRCZ0V2 = rCZ0V(hicDZW);
        hicDZW.mK94T();
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkRCZ0V3 = rCZ0V(hicDZW);
        hicDZW.mK94T();
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkRCZ0V4 = rCZ0V(hicDZW);
        hicDZW.eTQUrp();
        if (hicDZW.osx7Pl0E(')') || hicDZW.oZ7qYn()) {
            return new sa7qfgf.GU39Hcg.RFQ3AA8(vI3TfJlkRCZ0V, vI3TfJlkRCZ0V2, vI3TfJlkRCZ0V3, vI3TfJlkRCZ0V4);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01bd  */
    public static sa7qfgf.GU39Hcg.XR9Xco asrpyB(String str) {
        float f10;
        float f11;
        float f12;
        HicDZW hicDZW = new HicDZW(str);
        sa7qfgf.GU39Hcg.XR9Xco xR9Xco = new sa7qfgf.GU39Hcg.XR9Xco();
        if (!hicDZW.oZ7qYn()) {
            int iIntValue = hicDZW.q1ORKN().intValue();
            int i10 = 109;
            if (iIntValue == 77 || iIntValue == 109) {
                int iIntValue2 = iIntValue;
                float f13 = 0.0f;
                float fUYRSwDm = 0.0f;
                float f14 = 0.0f;
                float fZDWsfFRp = 0.0f;
                float f15 = 0.0f;
                float f16 = 0.0f;
                while (true) {
                    hicDZW.eTQUrp();
                    switch (iIntValue2) {
                        case 65:
                        case 97:
                            float f17 = f13;
                            float fUYRSwDm2 = hicDZW.uYRSwDm();
                            float fZDWsfFRp2 = hicDZW.zDWsfFRp(fUYRSwDm2);
                            float f18 = f14;
                            float fZDWsfFRp3 = hicDZW.zDWsfFRp(fZDWsfFRp2);
                            Boolean boolELbhX59K = hicDZW.eLbhX59K(Float.valueOf(fZDWsfFRp3));
                            Boolean boolELbhX59K2 = hicDZW.eLbhX59K(boolELbhX59K);
                            float fIvfTYNl = hicDZW.ivfTYNl(boolELbhX59K2);
                            float fZDWsfFRp4 = hicDZW.zDWsfFRp(fIvfTYNl);
                            if (!Float.isNaN(fZDWsfFRp4) && fUYRSwDm2 >= 0.0f && fZDWsfFRp2 >= 0.0f) {
                                if (iIntValue2 == 97) {
                                    fIvfTYNl += f17;
                                    fZDWsfFRp4 += f18;
                                }
                                boolean zBooleanValue = boolELbhX59K.booleanValue();
                                boolean zBooleanValue2 = boolELbhX59K2.booleanValue();
                                float f19 = fIvfTYNl;
                                float f20 = fZDWsfFRp4;
                                xR9Xco.ivfTYNl(fUYRSwDm2, fZDWsfFRp2, fZDWsfFRp3, zBooleanValue, zBooleanValue2, f19, f20);
                                f13 = f19;
                                fUYRSwDm = f13;
                                f14 = f20;
                                fZDWsfFRp = f14;
                                hicDZW.mK94T();
                                if (hicDZW.oZ7qYn()) {
                                    if (hicDZW.rjljd6i()) {
                                        iIntValue2 = hicDZW.q1ORKN().intValue();
                                    }
                                    i10 = 109;
                                }
                            }
                            break;
                        case 67:
                        case 99:
                            float fUYRSwDm3 = hicDZW.uYRSwDm();
                            float fZDWsfFRp5 = hicDZW.zDWsfFRp(fUYRSwDm3);
                            float fZDWsfFRp6 = hicDZW.zDWsfFRp(fZDWsfFRp5);
                            float fZDWsfFRp7 = hicDZW.zDWsfFRp(fZDWsfFRp6);
                            float fZDWsfFRp8 = hicDZW.zDWsfFRp(fZDWsfFRp7);
                            float fZDWsfFRp9 = hicDZW.zDWsfFRp(fZDWsfFRp8);
                            if (!Float.isNaN(fZDWsfFRp9)) {
                                if (iIntValue2 == 99) {
                                    fZDWsfFRp8 += f13;
                                    fZDWsfFRp9 += f14;
                                    fUYRSwDm3 += f13;
                                    fZDWsfFRp5 += f14;
                                    fZDWsfFRp6 += f13;
                                    fZDWsfFRp7 += f14;
                                }
                                float f21 = fUYRSwDm3;
                                float f22 = fZDWsfFRp5;
                                f10 = fZDWsfFRp6;
                                fZDWsfFRp = fZDWsfFRp7;
                                f11 = fZDWsfFRp8;
                                f12 = fZDWsfFRp9;
                                xR9Xco.eLbhX59K(f21, f22, f10, fZDWsfFRp, f11, f12);
                                fUYRSwDm = f10;
                                f13 = f11;
                                f14 = f12;
                                hicDZW.mK94T();
                                if (hicDZW.oZ7qYn()) {
                                    if (hicDZW.rjljd6i()) {
                                        iIntValue2 = hicDZW.q1ORKN().intValue();
                                    }
                                    i10 = 109;
                                }
                            }
                            break;
                        case 72:
                        case 104:
                            float fUYRSwDm4 = hicDZW.uYRSwDm();
                            if (!Float.isNaN(fUYRSwDm4)) {
                                if (iIntValue2 == 104) {
                                    fUYRSwDm4 += f13;
                                }
                                f13 = fUYRSwDm4;
                                xR9Xco.aXYSYCVY(f13, f14);
                                fUYRSwDm = f13;
                                hicDZW.mK94T();
                                if (hicDZW.oZ7qYn()) {
                                    if (hicDZW.rjljd6i()) {
                                        iIntValue2 = hicDZW.q1ORKN().intValue();
                                    }
                                    i10 = 109;
                                }
                            }
                            break;
                        case 76:
                        case 108:
                            float fUYRSwDm5 = hicDZW.uYRSwDm();
                            float fZDWsfFRp10 = hicDZW.zDWsfFRp(fUYRSwDm5);
                            if (!Float.isNaN(fZDWsfFRp10)) {
                                if (iIntValue2 == 108) {
                                    fUYRSwDm5 += f13;
                                    fZDWsfFRp10 += f14;
                                }
                                f13 = fUYRSwDm5;
                                f14 = fZDWsfFRp10;
                                xR9Xco.aXYSYCVY(f13, f14);
                                fUYRSwDm = f13;
                                fZDWsfFRp = f14;
                                hicDZW.mK94T();
                                if (hicDZW.oZ7qYn()) {
                                    if (hicDZW.rjljd6i()) {
                                        iIntValue2 = hicDZW.q1ORKN().intValue();
                                    }
                                    i10 = 109;
                                }
                            }
                            break;
                        case 77:
                        case 109:
                            float fUYRSwDm6 = hicDZW.uYRSwDm();
                            float fZDWsfFRp11 = hicDZW.zDWsfFRp(fUYRSwDm6);
                            if (!Float.isNaN(fZDWsfFRp11)) {
                                if (iIntValue2 == i10 && !xR9Xco.rjljd6i()) {
                                    fUYRSwDm6 += f13;
                                    fZDWsfFRp11 += f14;
                                }
                                f13 = fUYRSwDm6;
                                f14 = fZDWsfFRp11;
                                xR9Xco.eszJ2B0a(f13, f14);
                                fUYRSwDm = f13;
                                f15 = fUYRSwDm;
                                fZDWsfFRp = f14;
                                f16 = fZDWsfFRp;
                                iIntValue2 = iIntValue2 != i10 ? 76 : 108;
                                hicDZW.mK94T();
                                if (hicDZW.oZ7qYn()) {
                                    if (hicDZW.rjljd6i()) {
                                        iIntValue2 = hicDZW.q1ORKN().intValue();
                                    }
                                    i10 = 109;
                                }
                            }
                            break;
                        case 81:
                        case 113:
                            fUYRSwDm = hicDZW.uYRSwDm();
                            fZDWsfFRp = hicDZW.zDWsfFRp(fUYRSwDm);
                            float fZDWsfFRp12 = hicDZW.zDWsfFRp(fZDWsfFRp);
                            float fZDWsfFRp13 = hicDZW.zDWsfFRp(fZDWsfFRp12);
                            if (!Float.isNaN(fZDWsfFRp13)) {
                                if (iIntValue2 == 113) {
                                    fZDWsfFRp12 += f13;
                                    fZDWsfFRp13 += f14;
                                    fUYRSwDm += f13;
                                    fZDWsfFRp += f14;
                                }
                                f13 = fZDWsfFRp12;
                                f14 = fZDWsfFRp13;
                                xR9Xco.zDWsfFRp(fUYRSwDm, fZDWsfFRp, f13, f14);
                                hicDZW.mK94T();
                                if (hicDZW.oZ7qYn()) {
                                    if (hicDZW.rjljd6i()) {
                                        iIntValue2 = hicDZW.q1ORKN().intValue();
                                    }
                                    i10 = 109;
                                }
                            }
                            break;
                        case 83:
                        case 115:
                            float f23 = (f13 * 2.0f) - fUYRSwDm;
                            float f24 = (2.0f * f14) - fZDWsfFRp;
                            float fUYRSwDm7 = hicDZW.uYRSwDm();
                            float fZDWsfFRp14 = hicDZW.zDWsfFRp(fUYRSwDm7);
                            float fZDWsfFRp15 = hicDZW.zDWsfFRp(fZDWsfFRp14);
                            float fZDWsfFRp16 = hicDZW.zDWsfFRp(fZDWsfFRp15);
                            if (!Float.isNaN(fZDWsfFRp16)) {
                                if (iIntValue2 == 115) {
                                    fZDWsfFRp15 += f13;
                                    fZDWsfFRp16 += f14;
                                    fUYRSwDm7 += f13;
                                    fZDWsfFRp14 += f14;
                                }
                                f10 = fUYRSwDm7;
                                fZDWsfFRp = fZDWsfFRp14;
                                f11 = fZDWsfFRp15;
                                f12 = fZDWsfFRp16;
                                xR9Xco.eLbhX59K(f23, f24, f10, fZDWsfFRp, f11, f12);
                                fUYRSwDm = f10;
                                f13 = f11;
                                f14 = f12;
                                hicDZW.mK94T();
                                if (hicDZW.oZ7qYn()) {
                                    if (hicDZW.rjljd6i()) {
                                        iIntValue2 = hicDZW.q1ORKN().intValue();
                                    }
                                    i10 = 109;
                                }
                            }
                            break;
                        case 84:
                        case 116:
                            fUYRSwDm = (f13 * 2.0f) - fUYRSwDm;
                            fZDWsfFRp = (2.0f * f14) - fZDWsfFRp;
                            float fUYRSwDm8 = hicDZW.uYRSwDm();
                            float fZDWsfFRp17 = hicDZW.zDWsfFRp(fUYRSwDm8);
                            if (!Float.isNaN(fZDWsfFRp17)) {
                                if (iIntValue2 == 116) {
                                    fUYRSwDm8 += f13;
                                    fZDWsfFRp17 += f14;
                                }
                                f13 = fUYRSwDm8;
                                f14 = fZDWsfFRp17;
                                xR9Xco.zDWsfFRp(fUYRSwDm, fZDWsfFRp, f13, f14);
                                hicDZW.mK94T();
                                if (hicDZW.oZ7qYn()) {
                                    if (hicDZW.rjljd6i()) {
                                        iIntValue2 = hicDZW.q1ORKN().intValue();
                                    }
                                    i10 = 109;
                                }
                            }
                            break;
                        case 86:
                        case 118:
                            float fUYRSwDm9 = hicDZW.uYRSwDm();
                            if (!Float.isNaN(fUYRSwDm9)) {
                                if (iIntValue2 == 118) {
                                    fUYRSwDm9 += f14;
                                }
                                f14 = fUYRSwDm9;
                                xR9Xco.aXYSYCVY(f13, f14);
                                fZDWsfFRp = f14;
                                hicDZW.mK94T();
                                if (hicDZW.oZ7qYn()) {
                                    if (hicDZW.rjljd6i()) {
                                        iIntValue2 = hicDZW.q1ORKN().intValue();
                                    }
                                    i10 = 109;
                                }
                            }
                            break;
                        case 90:
                        case 122:
                            xR9Xco.close();
                            f13 = f15;
                            fUYRSwDm = f13;
                            f14 = f16;
                            fZDWsfFRp = f14;
                            hicDZW.mK94T();
                            if (hicDZW.oZ7qYn()) {
                                if (hicDZW.rjljd6i()) {
                                    iIntValue2 = hicDZW.q1ORKN().intValue();
                                }
                                i10 = 109;
                            }
                            break;
                        default:
                            break;
                    }
                    return xR9Xco;
                }
            }
        }
        return xR9Xco;
    }

    public static sa7qfgf.GU39Hcg.O0DWnU ax4dV(String str) {
        if (!str.startsWith("url(")) {
            return dhljW(str);
        }
        int iIndexOf = str.indexOf(")");
        if (iIndexOf == -1) {
            return new sa7qfgf.GU39Hcg.JmXmcSi(str.substring(4).trim(), null);
        }
        String strTrim = str.substring(4, iIndexOf).trim();
        String strTrim2 = str.substring(iIndexOf + 1).trim();
        return new sa7qfgf.GU39Hcg.JmXmcSi(strTrim, strTrim2.length() > 0 ? dhljW(strTrim2) : null);
    }

    public static float baBvqf(String str) throws Lx1jI {
        int length = str.length();
        if (length != 0) {
            return zlPyDfl(str, 0, length);
        }
        throw new Lx1jI("Invalid float value (empty string)");
    }

    public static sa7qfgf.GU39Hcg.GMtmhHQ.AAnYcst cn2fu(String str) {
        str.getClass();
        switch (str) {
            case "oblique":
                return sa7qfgf.GU39Hcg.GMtmhHQ.AAnYcst.Oblique;
            case "italic":
                return sa7qfgf.GU39Hcg.GMtmhHQ.AAnYcst.Italic;
            case "normal":
                return sa7qfgf.GU39Hcg.GMtmhHQ.AAnYcst.Normal;
            default:
                return null;
        }
    }

    public static sa7qfgf.GU39Hcg.O0DWnU dhljW(String str) {
        str.getClass();
        if (str.equals("none")) {
            return sa7qfgf.GU39Hcg.XbU7b.gmzPK;
        }
        if (str.equals("currentColor")) {
            return sa7qfgf.GU39Hcg.W7Cnq5.eszJ2B0a();
        }
        try {
            return oqgjooY(str);
        } catch (Lx1jI unused) {
            return null;
        }
    }

    public static String e13FQ6(String str, String str2) {
        if (!str.equals("none") && str.startsWith("url(")) {
            return str.endsWith(")") ? str.substring(4, str.length() - 1).trim() : str.substring(4).trim();
        }
        return null;
    }

    public static Set gGesuy64(String str) {
        HicDZW hicDZW = new HicDZW(str);
        HashSet hashSet = new HashSet();
        while (!hicDZW.oZ7qYn()) {
            String strJAM6dcNA = hicDZW.jAM6dcNA();
            int iIndexOf = strJAM6dcNA.indexOf(45);
            if (iIndexOf != -1) {
                strJAM6dcNA = strJAM6dcNA.substring(0, iIndexOf);
            }
            hashSet.add(new Locale(strJAM6dcNA, "", "").getLanguage());
            hicDZW.eTQUrp();
        }
        return hashSet;
    }

    public static List gbFHS2(String str) {
        HicDZW hicDZW = new HicDZW(str);
        ArrayList arrayList = null;
        do {
            String strRJCQt16 = hicDZW.rJCQt16();
            if (strRJCQt16 == null) {
                strRJCQt16 = hicDZW.n84TFkA9(',');
            }
            if (strRJCQt16 == null) {
                return arrayList;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strRJCQt16);
            hicDZW.mK94T();
        } while (!hicDZW.oZ7qYn());
        return arrayList;
    }

    public static sa7qfgf.GU39Hcg.XbU7b htsFy(String str) throws Lx1jI {
        Integer numEszJ2B0a = RFQ3AA8.eszJ2B0a(str);
        if (numEszJ2B0a != null) {
            return new sa7qfgf.GU39Hcg.XbU7b(numEszJ2B0a.intValue());
        }
        throw new Lx1jI("Invalid colour keyword: " + str);
    }

    public static List iQPti(String str) throws Lx1jI {
        if (str.length() == 0) {
            throw new Lx1jI("Invalid length list (empty string)");
        }
        ArrayList arrayList = new ArrayList(1);
        HicDZW hicDZW = new HicDZW(str);
        hicDZW.eTQUrp();
        while (!hicDZW.oZ7qYn()) {
            float fUYRSwDm = hicDZW.uYRSwDm();
            if (Float.isNaN(fUYRSwDm)) {
                throw new Lx1jI("Invalid length list value: " + hicDZW.aXYSYCVY());
            }
            sa7qfgf.GU39Hcg.Db8eU7XV db8eU7XVBsO5Vo = hicDZW.bsO5Vo();
            if (db8eU7XVBsO5Vo == null) {
                db8eU7XVBsO5Vo = sa7qfgf.GU39Hcg.Db8eU7XV.px;
            }
            arrayList.add(new sa7qfgf.GU39Hcg.VI3TfJlk(fUYRSwDm, db8eU7XVBsO5Vo));
            hicDZW.mK94T();
        }
        return arrayList;
    }

    public static sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b jwHWK(String str) {
        str.getClass();
        switch (str) {
            case "middle":
                return sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b.Middle;
            case "end":
                return sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b.End;
            case "start":
                return sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b.Start;
            default:
                return null;
        }
    }

    public static sa7qfgf.N1vNRFSd k1RnCK1W(String str) throws Lx1jI {
        sa7qfgf.N1vNRFSd.AAnYcst aAnYcst;
        HicDZW hicDZW = new HicDZW(str);
        hicDZW.eTQUrp();
        String strJAM6dcNA = hicDZW.jAM6dcNA();
        if ("defer".equals(strJAM6dcNA)) {
            hicDZW.eTQUrp();
            strJAM6dcNA = hicDZW.jAM6dcNA();
        }
        sa7qfgf.N1vNRFSd.MY3jR mY3jREszJ2B0a = AAnYcst.eszJ2B0a(strJAM6dcNA);
        hicDZW.eTQUrp();
        if (hicDZW.oZ7qYn()) {
            aAnYcst = null;
        } else {
            String strJAM6dcNA2 = hicDZW.jAM6dcNA();
            strJAM6dcNA2.getClass();
            if (strJAM6dcNA2.equals("meet")) {
                aAnYcst = sa7qfgf.N1vNRFSd.AAnYcst.meet;
            } else {
                if (!strJAM6dcNA2.equals("slice")) {
                    throw new Lx1jI("Invalid preserveAspectRatio definition: " + str);
                }
                aAnYcst = sa7qfgf.N1vNRFSd.AAnYcst.slice;
            }
        }
        return new sa7qfgf.N1vNRFSd(mY3jREszJ2B0a, aAnYcst);
    }

    public static sa7qfgf.GU39Hcg.GMtmhHQ.RFQ3AA8 nZaGFW(String str) {
        if ("butt".equals(str)) {
            return sa7qfgf.GU39Hcg.GMtmhHQ.RFQ3AA8.Butt;
        }
        if ("round".equals(str)) {
            return sa7qfgf.GU39Hcg.GMtmhHQ.RFQ3AA8.Round;
        }
        if ("square".equals(str)) {
            return sa7qfgf.GU39Hcg.GMtmhHQ.RFQ3AA8.Square;
        }
        return null;
    }

    public static void oFBLnx7(sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ, String str) {
        String strRtsRj;
        if ("|caption|icon|menu|message-box|small-caption|status-bar|".contains('|' + str + '|')) {
            HicDZW hicDZW = new HicDZW(str);
            Integer numEszJ2B0a = null;
            sa7qfgf.GU39Hcg.GMtmhHQ.AAnYcst aAnYcstCn2fu = null;
            String str2 = null;
            while (true) {
                strRtsRj = hicDZW.rtsRj('/');
                hicDZW.eTQUrp();
                if (strRtsRj != null) {
                    if (numEszJ2B0a != null && aAnYcstCn2fu != null) {
                        break;
                    }
                    if (!strRtsRj.equals("normal") && (numEszJ2B0a != null || (numEszJ2B0a = N1vNRFSd.eszJ2B0a(strRtsRj)) == null)) {
                        if (aAnYcstCn2fu != null || (aAnYcstCn2fu = cn2fu(strRtsRj)) == null) {
                            if (str2 != null || !strRtsRj.equals("small-caps")) {
                                break;
                            } else {
                                str2 = strRtsRj;
                            }
                        }
                    }
                } else {
                    return;
                }
            }
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkSupclA = supclA(strRtsRj);
            if (hicDZW.osx7Pl0E('/')) {
                hicDZW.eTQUrp();
                String strJAM6dcNA = hicDZW.jAM6dcNA();
                if (strJAM6dcNA != null) {
                    try {
                        yRhi0ouT(strJAM6dcNA);
                    } catch (Lx1jI unused) {
                        return;
                    }
                }
                hicDZW.eTQUrp();
            }
            gMtmhHQ.cOkM2 = gbFHS2(hicDZW.eImdmIyv());
            gMtmhHQ.sRtu3PUY = vI3TfJlkSupclA;
            gMtmhHQ.ytgMq = Integer.valueOf(numEszJ2B0a == null ? 400 : numEszJ2B0a.intValue());
            if (aAnYcstCn2fu == null) {
                aAnYcstCn2fu = sa7qfgf.GU39Hcg.GMtmhHQ.AAnYcst.Normal;
            }
            gMtmhHQ.lw3QOa = aAnYcstCn2fu;
            gMtmhHQ.njNibPNp |= 122880;
        }
    }

    public static void oG3PNj(sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw, String str) {
        HicDZW hicDZW = new HicDZW(str.replaceAll("/\\*.*?\\*/", ""));
        while (true) {
            String strRtsRj = hicDZW.rtsRj(':');
            hicDZW.eTQUrp();
            if (!hicDZW.osx7Pl0E(':')) {
                return;
            }
            hicDZW.eTQUrp();
            String strN84TFkA9 = hicDZW.n84TFkA9(';');
            if (strN84TFkA9 == null) {
                return;
            }
            hicDZW.eTQUrp();
            if (hicDZW.oZ7qYn() || hicDZW.osx7Pl0E(';')) {
                if (ujGBKKw.osx7Pl0E == null) {
                    ujGBKKw.osx7Pl0E = new sa7qfgf.GU39Hcg.GMtmhHQ();
                }
                sxIF4R1(ujGBKKw.osx7Pl0E, strRtsRj, strN84TFkA9);
                hicDZW.eTQUrp();
            }
        }
    }

    public static sa7qfgf.GU39Hcg.GMtmhHQ.HicDZW oZuW0(String str) {
        str.getClass();
        if (str.equals("none")) {
            return sa7qfgf.GU39Hcg.GMtmhHQ.HicDZW.None;
        }
        if (str.equals("non-scaling-stroke")) {
            return sa7qfgf.GU39Hcg.GMtmhHQ.HicDZW.NonScalingStroke;
        }
        return null;
    }

    public static sa7qfgf.GU39Hcg.XbU7b oqgjooY(String str) throws Lx1jI {
        if (str.charAt(0) == '#') {
            sa7qfgf.RFQ3AA8 rfq3aa8AXYSYCVY = sa7qfgf.RFQ3AA8.aXYSYCVY(str, 1, str.length());
            if (rfq3aa8AXYSYCVY == null) {
                throw new Lx1jI("Bad hex colour value: " + str);
            }
            int iEszJ2B0a = rfq3aa8AXYSYCVY.eszJ2B0a();
            if (iEszJ2B0a == 4) {
                int iZDWsfFRp = rfq3aa8AXYSYCVY.zDWsfFRp();
                int i10 = iZDWsfFRp & 3840;
                int i11 = iZDWsfFRp & 240;
                int i12 = iZDWsfFRp & 15;
                return new sa7qfgf.GU39Hcg.XbU7b(i12 | (i10 << 8) | (-16777216) | (i10 << 12) | (i11 << 8) | (i11 << 4) | (i12 << 4));
            }
            if (iEszJ2B0a == 5) {
                int iZDWsfFRp2 = rfq3aa8AXYSYCVY.zDWsfFRp();
                int i13 = 61440 & iZDWsfFRp2;
                int i14 = iZDWsfFRp2 & 3840;
                int i15 = iZDWsfFRp2 & 240;
                int i16 = iZDWsfFRp2 & 15;
                return new sa7qfgf.GU39Hcg.XbU7b((i16 << 24) | (i16 << 28) | (i13 << 8) | (i13 << 4) | (i14 << 4) | i14 | i15 | (i15 >> 4));
            }
            if (iEszJ2B0a == 7) {
                return new sa7qfgf.GU39Hcg.XbU7b(rfq3aa8AXYSYCVY.zDWsfFRp() | SFMiYa.QR_KEY_BLACK);
            }
            if (iEszJ2B0a == 9) {
                return new sa7qfgf.GU39Hcg.XbU7b((rfq3aa8AXYSYCVY.zDWsfFRp() >>> 8) | (rfq3aa8AXYSYCVY.zDWsfFRp() << 24));
            }
            throw new Lx1jI("Bad hex colour value: " + str);
        }
        String lowerCase = str.toLowerCase(Locale.US);
        boolean zStartsWith = lowerCase.startsWith("rgba(");
        if (!zStartsWith && !lowerCase.startsWith("rgb(")) {
            boolean zStartsWith2 = lowerCase.startsWith("hsla(");
            if (!zStartsWith2 && !lowerCase.startsWith("hsl(")) {
                return htsFy(lowerCase);
            }
            HicDZW hicDZW = new HicDZW(str.substring(zStartsWith2 ? 5 : 4));
            hicDZW.eTQUrp();
            float fUYRSwDm = hicDZW.uYRSwDm();
            float fZDWsfFRp = hicDZW.zDWsfFRp(fUYRSwDm);
            if (!Float.isNaN(fZDWsfFRp)) {
                hicDZW.osx7Pl0E('%');
            }
            float fZDWsfFRp2 = hicDZW.zDWsfFRp(fZDWsfFRp);
            if (!Float.isNaN(fZDWsfFRp2)) {
                hicDZW.osx7Pl0E('%');
            }
            if (!zStartsWith2) {
                hicDZW.eTQUrp();
                if (!Float.isNaN(fZDWsfFRp2) && hicDZW.osx7Pl0E(')')) {
                    return new sa7qfgf.GU39Hcg.XbU7b(rtsRj(fUYRSwDm, fZDWsfFRp, fZDWsfFRp2) | SFMiYa.QR_KEY_BLACK);
                }
                throw new Lx1jI("Bad hsl() colour value: " + str);
            }
            float fZDWsfFRp3 = hicDZW.zDWsfFRp(fZDWsfFRp2);
            hicDZW.eTQUrp();
            if (!Float.isNaN(fZDWsfFRp3) && hicDZW.osx7Pl0E(')')) {
                return new sa7qfgf.GU39Hcg.XbU7b((zPJpxWz(fZDWsfFRp3 * 256.0f) << 24) | rtsRj(fUYRSwDm, fZDWsfFRp, fZDWsfFRp2));
            }
            throw new Lx1jI("Bad hsla() colour value: " + str);
        }
        HicDZW hicDZW2 = new HicDZW(str.substring(zStartsWith ? 5 : 4));
        hicDZW2.eTQUrp();
        float fUYRSwDm2 = hicDZW2.uYRSwDm();
        if (!Float.isNaN(fUYRSwDm2) && hicDZW2.osx7Pl0E('%')) {
            fUYRSwDm2 = (fUYRSwDm2 * 256.0f) / 100.0f;
        }
        float fZDWsfFRp4 = hicDZW2.zDWsfFRp(fUYRSwDm2);
        if (!Float.isNaN(fZDWsfFRp4) && hicDZW2.osx7Pl0E('%')) {
            fZDWsfFRp4 = (fZDWsfFRp4 * 256.0f) / 100.0f;
        }
        float fZDWsfFRp5 = hicDZW2.zDWsfFRp(fZDWsfFRp4);
        if (!Float.isNaN(fZDWsfFRp5) && hicDZW2.osx7Pl0E('%')) {
            fZDWsfFRp5 = (fZDWsfFRp5 * 256.0f) / 100.0f;
        }
        if (!zStartsWith) {
            hicDZW2.eTQUrp();
            if (!Float.isNaN(fZDWsfFRp5) && hicDZW2.osx7Pl0E(')')) {
                return new sa7qfgf.GU39Hcg.XbU7b((zPJpxWz(fUYRSwDm2) << 16) | SFMiYa.QR_KEY_BLACK | (zPJpxWz(fZDWsfFRp4) << 8) | zPJpxWz(fZDWsfFRp5));
            }
            throw new Lx1jI("Bad rgb() colour value: " + str);
        }
        float fZDWsfFRp6 = hicDZW2.zDWsfFRp(fZDWsfFRp5);
        hicDZW2.eTQUrp();
        if (!Float.isNaN(fZDWsfFRp6) && hicDZW2.osx7Pl0E(')')) {
            return new sa7qfgf.GU39Hcg.XbU7b((zPJpxWz(fZDWsfFRp6 * 256.0f) << 24) | (zPJpxWz(fUYRSwDm2) << 16) | (zPJpxWz(fZDWsfFRp4) << 8) | zPJpxWz(fZDWsfFRp5));
        }
        throw new Lx1jI("Bad rgba() colour value: " + str);
    }

    public static float oyaOvpOs(float f10, float f11, float f12) {
        float f13;
        if (f12 < 0.0f) {
            f12 += 6.0f;
        }
        if (f12 >= 6.0f) {
            f12 -= 6.0f;
        }
        if (f12 < 1.0f) {
            f13 = (f11 - f10) * f12;
        } else {
            if (f12 < 3.0f) {
                return f11;
            }
            if (f12 >= 4.0f) {
                return f10;
            }
            f13 = (f11 - f10) * (4.0f - f12);
        }
        return f13 + f10;
    }

    public static Float pGHyP(String str) {
        try {
            float fBaBvqf = baBvqf(str);
            float f10 = 0.0f;
            if (fBaBvqf < 0.0f) {
                fBaBvqf = f10;
            } else {
                f10 = 1.0f;
                if (fBaBvqf > 1.0f) {
                    fBaBvqf = f10;
                }
            }
            return Float.valueOf(fBaBvqf);
        } catch (Lx1jI unused) {
            return null;
        }
    }

    public static void pIeOLUO0(sa7qfgf.GU39Hcg.QLaNltKD qLaNltKD, String str) {
        qLaNltKD.yxejkub = k1RnCK1W(str);
    }

    public static sa7qfgf.GU39Hcg.GMtmhHQ.MY3jR pXVfQS(String str) {
        if ("nonzero".equals(str)) {
            return sa7qfgf.GU39Hcg.GMtmhHQ.MY3jR.NonZero;
        }
        if ("evenodd".equals(str)) {
            return sa7qfgf.GU39Hcg.GMtmhHQ.MY3jR.EvenOdd;
        }
        return null;
    }

    public static sa7qfgf.GU39Hcg.GMtmhHQ.EnumC2233GU39Hcg pfHToxF(String str) {
        str.getClass();
        if (str.equals("ltr")) {
            return sa7qfgf.GU39Hcg.GMtmhHQ.EnumC2233GU39Hcg.LTR;
        }
        if (str.equals("rtl")) {
            return sa7qfgf.GU39Hcg.GMtmhHQ.EnumC2233GU39Hcg.RTL;
        }
        return null;
    }

    public static sa7qfgf.GU39Hcg.VI3TfJlk[] pv6OM(String str) {
        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkMTWLV;
        HicDZW hicDZW = new HicDZW(str);
        hicDZW.eTQUrp();
        if (hicDZW.oZ7qYn() || (vI3TfJlkMTWLV = hicDZW.mTWLV()) == null || vI3TfJlkMTWLV.oZ7qYn()) {
            return null;
        }
        float fEszJ2B0a = vI3TfJlkMTWLV.eszJ2B0a();
        ArrayList arrayList = new ArrayList();
        arrayList.add(vI3TfJlkMTWLV);
        while (!hicDZW.oZ7qYn()) {
            hicDZW.mK94T();
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkMTWLV2 = hicDZW.mTWLV();
            if (vI3TfJlkMTWLV2 == null || vI3TfJlkMTWLV2.oZ7qYn()) {
                return null;
            }
            arrayList.add(vI3TfJlkMTWLV2);
            fEszJ2B0a += vI3TfJlkMTWLV2.eszJ2B0a();
        }
        if (fEszJ2B0a == 0.0f) {
            return null;
        }
        return (sa7qfgf.GU39Hcg.VI3TfJlk[]) arrayList.toArray(new sa7qfgf.GU39Hcg.VI3TfJlk[arrayList.size()]);
    }

    public static Integer qCP0O(String str) {
        return N1vNRFSd.eszJ2B0a(str);
    }

    public static sa7qfgf.GU39Hcg.GMtmhHQ.W7Cnq5 r5PETn(String str) {
        str.getClass();
        switch (str) {
            case "line-through":
                return sa7qfgf.GU39Hcg.GMtmhHQ.W7Cnq5.LineThrough;
            case "underline":
                return sa7qfgf.GU39Hcg.GMtmhHQ.W7Cnq5.Underline;
            case "none":
                return sa7qfgf.GU39Hcg.GMtmhHQ.W7Cnq5.None;
            case "blink":
                return sa7qfgf.GU39Hcg.GMtmhHQ.W7Cnq5.Blink;
            case "overline":
                return sa7qfgf.GU39Hcg.GMtmhHQ.W7Cnq5.Overline;
            default:
                return null;
        }
    }

    public static sa7qfgf.GU39Hcg.VI3TfJlk rCZ0V(HicDZW hicDZW) {
        return hicDZW.dUI84("auto") ? new sa7qfgf.GU39Hcg.VI3TfJlk(0.0f) : hicDZW.mTWLV();
    }

    public static sa7qfgf.GU39Hcg.AAnYcst rD35B(String str) throws Lx1jI {
        HicDZW hicDZW = new HicDZW(str);
        hicDZW.eTQUrp();
        float fUYRSwDm = hicDZW.uYRSwDm();
        hicDZW.mK94T();
        float fUYRSwDm2 = hicDZW.uYRSwDm();
        hicDZW.mK94T();
        float fUYRSwDm3 = hicDZW.uYRSwDm();
        hicDZW.mK94T();
        float fUYRSwDm4 = hicDZW.uYRSwDm();
        if (Float.isNaN(fUYRSwDm) || Float.isNaN(fUYRSwDm2) || Float.isNaN(fUYRSwDm3) || Float.isNaN(fUYRSwDm4)) {
            throw new Lx1jI("Invalid viewBox definition - should have four numbers");
        }
        if (fUYRSwDm3 < 0.0f) {
            throw new Lx1jI("Invalid viewBox. width cannot be negative");
        }
        if (fUYRSwDm4 >= 0.0f) {
            return new sa7qfgf.GU39Hcg.AAnYcst(fUYRSwDm, fUYRSwDm2, fUYRSwDm3, fUYRSwDm4);
        }
        throw new Lx1jI("Invalid viewBox. height cannot be negative");
    }

    public static sa7qfgf.GU39Hcg.GMtmhHQ.LNd998w rE2D9ww(String str) {
        if ("miter".equals(str)) {
            return sa7qfgf.GU39Hcg.GMtmhHQ.LNd998w.Miter;
        }
        if ("round".equals(str)) {
            return sa7qfgf.GU39Hcg.GMtmhHQ.LNd998w.Round;
        }
        if ("bevel".equals(str)) {
            return sa7qfgf.GU39Hcg.GMtmhHQ.LNd998w.Bevel;
        }
        return null;
    }

    public static int rtsRj(float f10, float f11, float f12) {
        float f13 = 0.0f;
        float f14 = f10 % 360.0f;
        if (f10 < 0.0f) {
            f14 += 360.0f;
        }
        float f15 = f14 / 60.0f;
        float f16 = f11 / 100.0f;
        float f17 = f12 / 100.0f;
        if (f16 < 0.0f) {
            f16 = 0.0f;
        } else if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        if (f17 >= 0.0f) {
            f13 = f17 > 1.0f ? 1.0f : f17;
        }
        float f18 = f13 <= 0.5f ? (f16 + 1.0f) * f13 : (f13 + f16) - (f16 * f13);
        float f19 = (f13 * 2.0f) - f18;
        return zPJpxWz(oyaOvpOs(f19, f18, f15 - 2.0f) * 256.0f) | (zPJpxWz(oyaOvpOs(f19, f18, f15 + 2.0f) * 256.0f) << 16) | (zPJpxWz(oyaOvpOs(f19, f18, f15) * 256.0f) << 8);
    }

    public static Set sgCXktTD(String str) {
        HicDZW hicDZW = new HicDZW(str);
        HashSet hashSet = new HashSet();
        while (!hicDZW.oZ7qYn()) {
            hashSet.add(hicDZW.jAM6dcNA());
            hicDZW.eTQUrp();
        }
        return hashSet;
    }

    public static sa7qfgf.GU39Hcg.VI3TfJlk supclA(String str) {
        try {
            sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkEszJ2B0a = LNd998w.eszJ2B0a(str);
            return vI3TfJlkEszJ2B0a == null ? yRhi0ouT(str) : vI3TfJlkEszJ2B0a;
        } catch (Lx1jI unused) {
            return null;
        }
    }

    public static void sxIF4R1(sa7qfgf.GU39Hcg.GMtmhHQ gMtmhHQ, String str, String str2) {
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        try {
            switch (MY3jR.aXYSYCVY[W7Cnq5.fromString(str).ordinal()]) {
                case 47:
                    sa7qfgf.GU39Hcg.O0DWnU o0DWnUAx4dV = ax4dV(str2);
                    gMtmhHQ.vo5p9AUA = o0DWnUAx4dV;
                    if (o0DWnUAx4dV != null) {
                        gMtmhHQ.njNibPNp |= 1;
                    }
                    break;
                case 48:
                    sa7qfgf.GU39Hcg.GMtmhHQ.MY3jR mY3jRPXVfQS = pXVfQS(str2);
                    gMtmhHQ.gmzPK = mY3jRPXVfQS;
                    if (mY3jRPXVfQS != null) {
                        gMtmhHQ.njNibPNp |= 2;
                    }
                    break;
                case 49:
                    Float fPGHyP = pGHyP(str2);
                    gMtmhHQ.zYD7SXW6 = fPGHyP;
                    if (fPGHyP != null) {
                        gMtmhHQ.njNibPNp |= 4;
                    }
                    break;
                case 50:
                    sa7qfgf.GU39Hcg.O0DWnU o0DWnUAx4dV2 = ax4dV(str2);
                    gMtmhHQ.xINpNt2d = o0DWnUAx4dV2;
                    if (o0DWnUAx4dV2 != null) {
                        gMtmhHQ.njNibPNp |= 8;
                    }
                    break;
                case 51:
                    Float fPGHyP2 = pGHyP(str2);
                    gMtmhHQ.fdmP9GD = fPGHyP2;
                    if (fPGHyP2 != null) {
                        gMtmhHQ.njNibPNp |= 16;
                    }
                    break;
                case 52:
                    gMtmhHQ.vskcqLTQ = yRhi0ouT(str2);
                    gMtmhHQ.njNibPNp |= 32;
                    break;
                case 53:
                    sa7qfgf.GU39Hcg.GMtmhHQ.RFQ3AA8 rfq3aa8NZaGFW = nZaGFW(str2);
                    gMtmhHQ.pz7TsV = rfq3aa8NZaGFW;
                    if (rfq3aa8NZaGFW != null) {
                        gMtmhHQ.njNibPNp |= 64;
                    }
                    break;
                case 54:
                    sa7qfgf.GU39Hcg.GMtmhHQ.LNd998w lNd998wRE2D9ww = rE2D9ww(str2);
                    gMtmhHQ.dNE3s = lNd998wRE2D9ww;
                    if (lNd998wRE2D9ww != null) {
                        gMtmhHQ.njNibPNp |= 128;
                    }
                    break;
                case 55:
                    gMtmhHQ.i2VlO = Float.valueOf(baBvqf(str2));
                    gMtmhHQ.njNibPNp |= 256;
                    break;
                case 56:
                    if (!"none".equals(str2)) {
                        sa7qfgf.GU39Hcg.VI3TfJlk[] vI3TfJlkArrPv6OM = pv6OM(str2);
                        gMtmhHQ.zigsCJW = vI3TfJlkArrPv6OM;
                        if (vI3TfJlkArrPv6OM != null) {
                            gMtmhHQ.njNibPNp |= 512;
                        }
                    } else {
                        gMtmhHQ.zigsCJW = null;
                        gMtmhHQ.njNibPNp |= 512;
                    }
                    break;
                case 57:
                    gMtmhHQ.ca3iT = yRhi0ouT(str2);
                    gMtmhHQ.njNibPNp |= 1024;
                    break;
                case 58:
                    gMtmhHQ.bBHqyf = pGHyP(str2);
                    gMtmhHQ.njNibPNp |= 2048;
                    break;
                case 59:
                    gMtmhHQ.xnFvJEz = oqgjooY(str2);
                    gMtmhHQ.njNibPNp |= 4096;
                    break;
                case 60:
                    oFBLnx7(gMtmhHQ, str2);
                    break;
                case 61:
                    List listGbFHS2 = gbFHS2(str2);
                    gMtmhHQ.cOkM2 = listGbFHS2;
                    if (listGbFHS2 != null) {
                        gMtmhHQ.njNibPNp |= 8192;
                    }
                    break;
                case 62:
                    sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkSupclA = supclA(str2);
                    gMtmhHQ.sRtu3PUY = vI3TfJlkSupclA;
                    if (vI3TfJlkSupclA != null) {
                        gMtmhHQ.njNibPNp |= 16384;
                    }
                    break;
                case 63:
                    Integer numQCP0O = qCP0O(str2);
                    gMtmhHQ.ytgMq = numQCP0O;
                    if (numQCP0O != null) {
                        gMtmhHQ.njNibPNp |= 32768;
                    }
                    break;
                case 64:
                    sa7qfgf.GU39Hcg.GMtmhHQ.AAnYcst aAnYcstCn2fu = cn2fu(str2);
                    gMtmhHQ.lw3QOa = aAnYcstCn2fu;
                    if (aAnYcstCn2fu != null) {
                        gMtmhHQ.njNibPNp |= 65536;
                    }
                    break;
                case 65:
                    sa7qfgf.GU39Hcg.GMtmhHQ.W7Cnq5 w7Cnq5R5PETn = r5PETn(str2);
                    gMtmhHQ.qLTwSRg = w7Cnq5R5PETn;
                    if (w7Cnq5R5PETn != null) {
                        gMtmhHQ.njNibPNp |= 131072;
                    }
                    break;
                case 66:
                    sa7qfgf.GU39Hcg.GMtmhHQ.EnumC2233GU39Hcg enumC2233GU39HcgPfHToxF = pfHToxF(str2);
                    gMtmhHQ.kEFka3 = enumC2233GU39HcgPfHToxF;
                    if (enumC2233GU39HcgPfHToxF != null) {
                        gMtmhHQ.njNibPNp |= 68719476736L;
                    }
                    break;
                case 67:
                    sa7qfgf.GU39Hcg.GMtmhHQ.XbU7b xbU7bJwHWK = jwHWK(str2);
                    gMtmhHQ.nhkrxQ = xbU7bJwHWK;
                    if (xbU7bJwHWK != null) {
                        gMtmhHQ.njNibPNp |= 262144;
                    }
                    break;
                case 68:
                    Boolean boolZgyCN88q = zgyCN88q(str2);
                    gMtmhHQ.gzG2nSGx = boolZgyCN88q;
                    if (boolZgyCN88q != null) {
                        gMtmhHQ.njNibPNp |= 524288;
                    }
                    break;
                case 69:
                    String strE13FQ6 = e13FQ6(str2, str);
                    gMtmhHQ.lxTJQA = strE13FQ6;
                    gMtmhHQ.c7YX1WU9 = strE13FQ6;
                    gMtmhHQ.unpHX = strE13FQ6;
                    gMtmhHQ.njNibPNp |= 14680064;
                    break;
                case 70:
                    gMtmhHQ.lxTJQA = e13FQ6(str2, str);
                    gMtmhHQ.njNibPNp |= 2097152;
                    break;
                case 71:
                    gMtmhHQ.c7YX1WU9 = e13FQ6(str2, str);
                    gMtmhHQ.njNibPNp |= 4194304;
                    break;
                case 72:
                    gMtmhHQ.unpHX = e13FQ6(str2, str);
                    gMtmhHQ.njNibPNp |= 8388608;
                    break;
                case 73:
                    if (str2.indexOf(124) < 0) {
                        if ("|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".contains('|' + str2 + '|')) {
                            gMtmhHQ.jac3rpKK = Boolean.valueOf(!str2.equals("none"));
                            gMtmhHQ.njNibPNp |= 16777216;
                            break;
                        }
                    }
                    break;
                case 74:
                    if (str2.indexOf(124) < 0) {
                        if ("|visible|hidden|collapse|".contains('|' + str2 + '|')) {
                            gMtmhHQ.egwiL = Boolean.valueOf(str2.equals(SFMiYa.WEEX_VIEW_VISIBLE_KEY));
                            gMtmhHQ.njNibPNp |= 33554432;
                            break;
                        }
                    }
                    break;
                case 75:
                    if (str2.equals("currentColor")) {
                        gMtmhHQ.hPPIn = sa7qfgf.GU39Hcg.W7Cnq5.eszJ2B0a();
                    } else {
                        try {
                            gMtmhHQ.hPPIn = oqgjooY(str2);
                        } catch (Lx1jI e10) {
                            e10.getMessage();
                            return;
                        }
                    }
                    gMtmhHQ.njNibPNp |= 67108864;
                    break;
                case 76:
                    gMtmhHQ.tEbMphw = pGHyP(str2);
                    gMtmhHQ.njNibPNp |= 134217728;
                    break;
                case 77:
                    sa7qfgf.GU39Hcg.RFQ3AA8 rfq3aa8AkPTh9t = akPTh9t(str2);
                    gMtmhHQ.aunfN = rfq3aa8AkPTh9t;
                    if (rfq3aa8AkPTh9t != null) {
                        gMtmhHQ.njNibPNp |= 1048576;
                    }
                    break;
                case 78:
                    gMtmhHQ.vzUOf = e13FQ6(str2, str);
                    gMtmhHQ.njNibPNp |= 268435456;
                    break;
                case 79:
                    gMtmhHQ.tsE7SX = pXVfQS(str2);
                    gMtmhHQ.njNibPNp |= 536870912;
                    break;
                case 80:
                    gMtmhHQ.rNBr2J6 = e13FQ6(str2, str);
                    gMtmhHQ.njNibPNp |= 1073741824;
                    break;
                case 81:
                    if (str2.equals("currentColor")) {
                        gMtmhHQ.gWHlGdCk = sa7qfgf.GU39Hcg.W7Cnq5.eszJ2B0a();
                    } else {
                        try {
                            gMtmhHQ.gWHlGdCk = oqgjooY(str2);
                        } catch (Lx1jI e11) {
                            e11.getMessage();
                            return;
                        }
                    }
                    gMtmhHQ.njNibPNp |= 2147483648L;
                    break;
                case 82:
                    gMtmhHQ.mmRtg = pGHyP(str2);
                    gMtmhHQ.njNibPNp |= 4294967296L;
                    break;
                case 83:
                    if (str2.equals("currentColor")) {
                        gMtmhHQ.iAc5tE = sa7qfgf.GU39Hcg.W7Cnq5.eszJ2B0a();
                    } else {
                        try {
                            gMtmhHQ.iAc5tE = oqgjooY(str2);
                        } catch (Lx1jI e12) {
                            e12.getMessage();
                            return;
                        }
                    }
                    gMtmhHQ.njNibPNp |= 8589934592L;
                    break;
                case 84:
                    gMtmhHQ.jjhZYMmG = pGHyP(str2);
                    gMtmhHQ.njNibPNp |= 17179869184L;
                    break;
                case 85:
                    sa7qfgf.GU39Hcg.GMtmhHQ.HicDZW hicDZWOZuW0 = oZuW0(str2);
                    gMtmhHQ.xDFeab8G = hicDZWOZuW0;
                    if (hicDZWOZuW0 != null) {
                        gMtmhHQ.njNibPNp |= 34359738368L;
                    }
                    break;
                case 86:
                    sa7qfgf.GU39Hcg.GMtmhHQ.N1vNRFSd n1vNRFSdU4hrVG5i = u4hrVG5i(str2);
                    gMtmhHQ.kTQyJgB = n1vNRFSdU4hrVG5i;
                    if (n1vNRFSdU4hrVG5i != null) {
                        gMtmhHQ.njNibPNp |= 137438953472L;
                    }
                    break;
            }
        } catch (Lx1jI unused) {
        }
    }

    public static sa7qfgf.GU39Hcg.GMtmhHQ.N1vNRFSd u4hrVG5i(String str) {
        str.getClass();
        switch (str) {
            case "optimizeQuality":
                return sa7qfgf.GU39Hcg.GMtmhHQ.N1vNRFSd.optimizeQuality;
            case "auto":
                return sa7qfgf.GU39Hcg.GMtmhHQ.N1vNRFSd.auto;
            case "optimizeSpeed":
                return sa7qfgf.GU39Hcg.GMtmhHQ.N1vNRFSd.optimizeSpeed;
            default:
                return null;
        }
    }

    public static sa7qfgf.GU39Hcg.VI3TfJlk yRhi0ouT(String str) throws Lx1jI {
        if (str.length() == 0) {
            throw new Lx1jI("Invalid length value (empty string)");
        }
        int length = str.length();
        sa7qfgf.GU39Hcg.Db8eU7XV db8eU7XVValueOf = sa7qfgf.GU39Hcg.Db8eU7XV.px;
        char cCharAt = str.charAt(length - 1);
        if (cCharAt == '%') {
            length--;
            db8eU7XVValueOf = sa7qfgf.GU39Hcg.Db8eU7XV.percent;
        } else if (length > 2 && Character.isLetter(cCharAt) && Character.isLetter(str.charAt(length - 2))) {
            length -= 2;
            try {
                db8eU7XVValueOf = sa7qfgf.GU39Hcg.Db8eU7XV.valueOf(str.substring(length).toLowerCase(Locale.US));
            } catch (IllegalArgumentException unused) {
                throw new Lx1jI("Invalid length unit specifier: " + str);
            }
        }
        try {
            return new sa7qfgf.GU39Hcg.VI3TfJlk(zlPyDfl(str, 0, length), db8eU7XVValueOf);
        } catch (NumberFormatException e10) {
            throw new Lx1jI("Invalid length value: " + str, e10);
        }
    }

    public static int zPJpxWz(float f10) {
        if (f10 < 0.0f) {
            return 0;
        }
        if (f10 > 255.0f) {
            return 255;
        }
        return Math.round(f10);
    }

    public static Boolean zgyCN88q(String str) {
        str.getClass();
        switch (str) {
            case "hidden":
            case "scroll":
                return Boolean.FALSE;
            case "auto":
            case "visible":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    public static float zlPyDfl(String str, int i10, int i11) throws Lx1jI {
        float fAXYSYCVY = new sa7qfgf.LNd998w().aXYSYCVY(str, i10, i11);
        if (!Float.isNaN(fAXYSYCVY)) {
            return fAXYSYCVY;
        }
        throw new Lx1jI("Invalid float value: " + str);
    }

    public final void aNB31q(sa7qfgf.GU39Hcg.YcaGN ycaGN, Attributes attributes) throws Lx1jI {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 35) {
                ycaGN.mTWLV = yRhi0ouT(strTrim);
            } else if (i11 != 36) {
                switch (i11) {
                    case 12:
                        ycaGN.uTIfLNK0 = yRhi0ouT(strTrim);
                        break;
                    case 13:
                        ycaGN.uYRSwDm = yRhi0ouT(strTrim);
                        break;
                    case 14:
                        sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT = yRhi0ouT(strTrim);
                        ycaGN.yxejkub = vI3TfJlkYRhi0ouT;
                        if (vI3TfJlkYRhi0ouT.oZ7qYn()) {
                            throw new Lx1jI("Invalid <radialGradient> element. r cannot be negative");
                        }
                        break;
                        break;
                }
            } else {
                ycaGN.rJCQt16 = yRhi0ouT(strTrim);
            }
        }
    }

    public final Float ajI4U(String str) throws Lx1jI {
        if (str.length() == 0) {
            throw new Lx1jI("Invalid offset value in <stop> (empty string)");
        }
        int length = str.length();
        boolean z10 = true;
        if (str.charAt(str.length() - 1) == '%') {
            length--;
        } else {
            z10 = false;
        }
        try {
            float fZlPyDfl = zlPyDfl(str, 0, length);
            float f10 = 100.0f;
            if (z10) {
                fZlPyDfl /= 100.0f;
            }
            if (fZlPyDfl < 0.0f) {
                f10 = 0.0f;
            } else if (fZlPyDfl <= 100.0f) {
                f10 = fZlPyDfl;
            }
            return Float.valueOf(f10);
        } catch (NumberFormatException e10) {
            throw new Lx1jI("Invalid offset value in <stop>: " + str, e10);
        }
    }

    public final void bJd1xA(InputStream inputStream, boolean z10) throws Lx1jI {
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                JQAVH jqavh = new JQAVH(xmlPullParserNewPullParser);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", false);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                xmlPullParserNewPullParser.setInput(inputStream, null);
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.nextToken()) {
                    if (eventType == 0) {
                        jQ1un5PA();
                    } else if (eventType == 8) {
                        xmlPullParserNewPullParser.getText();
                        HicDZW hicDZW = new HicDZW(xmlPullParserNewPullParser.getText());
                        jAM6dcNA(hicDZW.jAM6dcNA(), cNOKsX(hicDZW));
                    } else if (eventType == 10) {
                        if (z10 && this.eszJ2B0a.mTWLV() == null && xmlPullParserNewPullParser.getText().contains("<!ENTITY ")) {
                            try {
                                inputStream.reset();
                                cSo0B(inputStream);
                                return;
                            } catch (IOException unused) {
                                return;
                            }
                        }
                    } else if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name = xmlPullParserNewPullParser.getPrefix() + ':' + name;
                        }
                        k85yoboL(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name, jqavh);
                    } else if (eventType == 3) {
                        String name2 = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name2 = xmlPullParserNewPullParser.getPrefix() + ':' + name2;
                        }
                        mTWLV(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name2);
                    } else if (eventType == 4) {
                        int[] iArr = new int[2];
                        bYzRfh(xmlPullParserNewPullParser.getTextCharacters(iArr), iArr[0], iArr[1]);
                    } else if (eventType == 5) {
                        wzitIAJ8(xmlPullParserNewPullParser.getText());
                    }
                }
                yxejkub();
            } catch (XmlPullParserException e10) {
                throw new Lx1jI("XML parser problem", e10);
            }
        } catch (IOException e11) {
            throw new Lx1jI("Stream error", e11);
        }
    }

    public final void bYzRfh(char[] cArr, int i10, int i11) {
        if (this.eLbhX59K) {
            return;
        }
        if (this.ivfTYNl) {
            if (this.dUI84 == null) {
                this.dUI84 = new StringBuilder(i11);
            }
            this.dUI84.append(cArr, i10, i11);
        } else if (this.oZ7qYn) {
            if (this.rjljd6i == null) {
                this.rjljd6i = new StringBuilder(i11);
            }
            this.rjljd6i.append(cArr, i10, i11);
        } else if (this.aXYSYCVY instanceof sa7qfgf.GU39Hcg.AL02fFI) {
            oZ7qYn(new String(cArr, i10, i11));
        }
    }

    public final void bsO5Vo(Attributes attributes) throws Lx1jI {
        q1ORKN("<line>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.Gyx10a gyx10a = new sa7qfgf.GU39Hcg.Gyx10a();
        gyx10a.eszJ2B0a = this.eszJ2B0a;
        gyx10a.aXYSYCVY = this.aXYSYCVY;
        jdF33N(gyx10a, attributes);
        rrOpSI(gyx10a, attributes);
        bzHsCEa(gyx10a, attributes);
        wtGiK9b(gyx10a, attributes);
        egsKh(gyx10a, attributes);
        this.aXYSYCVY.eszJ2B0a(gyx10a);
    }

    public final void bzHsCEa(sa7qfgf.GU39Hcg.SFMiYa sFMiYa, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            if (W7Cnq5.fromString(attributes.getLocalName(i10)) == W7Cnq5.transform) {
                sFMiYa.q1ORKN(o2Yc6s8(attributes.getValue(i10)));
            }
        }
    }

    public final void c1pvtY(Attributes attributes) throws Lx1jI {
        q1ORKN("<marker>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.NUIvmoc nUIvmoc = new sa7qfgf.GU39Hcg.NUIvmoc();
        nUIvmoc.eszJ2B0a = this.eszJ2B0a;
        nUIvmoc.aXYSYCVY = this.aXYSYCVY;
        jdF33N(nUIvmoc, attributes);
        rrOpSI(nUIvmoc, attributes);
        wtGiK9b(nUIvmoc, attributes);
        kOOHmYh(nUIvmoc, attributes);
        d3penA(nUIvmoc, attributes);
        this.aXYSYCVY.eszJ2B0a(nUIvmoc);
        this.aXYSYCVY = nUIvmoc;
    }

    public final Map cNOKsX(HicDZW hicDZW) {
        HashMap map = new HashMap();
        hicDZW.eTQUrp();
        String strRtsRj = hicDZW.rtsRj('=');
        while (strRtsRj != null) {
            hicDZW.osx7Pl0E('=');
            map.put(strRtsRj, hicDZW.rJCQt16());
            hicDZW.eTQUrp();
            strRtsRj = hicDZW.rtsRj('=');
        }
        return map;
    }

    public final void cSo0B(InputStream inputStream) throws Lx1jI {
        try {
            SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            XMLReader xMLReader = sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
            XbU7b xbU7b = new XbU7b(this, null);
            xMLReader.setContentHandler(xbU7b);
            xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", xbU7b);
            xMLReader.parse(new InputSource(inputStream));
        } catch (IOException e10) {
            throw new Lx1jI("Stream error", e10);
        } catch (ParserConfigurationException e11) {
            throw new Lx1jI("XML parser problem", e11);
        } catch (SAXException e12) {
            throw new Lx1jI("SVG parse error", e12);
        }
    }

    public final void ceTXybVl(sa7qfgf.GU39Hcg.QChIE25g qChIE25g, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()]) {
                case 15:
                    qChIE25g.uTIfLNK0 = yRhi0ouT(strTrim);
                    break;
                case 16:
                    qChIE25g.uYRSwDm = yRhi0ouT(strTrim);
                    break;
                case 17:
                    qChIE25g.yxejkub = yRhi0ouT(strTrim);
                    break;
                case 18:
                    qChIE25g.mTWLV = yRhi0ouT(strTrim);
                    break;
            }
        }
    }

    public final void d3penA(sa7qfgf.GU39Hcg.NUIvmoc nUIvmoc, Attributes attributes) throws Lx1jI {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()]) {
                case 26:
                    nUIvmoc.jAM6dcNA = yRhi0ouT(strTrim);
                    break;
                case 27:
                    nUIvmoc.rtsRj = yRhi0ouT(strTrim);
                    break;
                case 28:
                    sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT = yRhi0ouT(strTrim);
                    nUIvmoc.oyaOvpOs = vI3TfJlkYRhi0ouT;
                    if (vI3TfJlkYRhi0ouT.oZ7qYn()) {
                        throw new Lx1jI("Invalid <marker> element. markerWidth cannot be negative");
                    }
                    break;
                    break;
                case 29:
                    sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT2 = yRhi0ouT(strTrim);
                    nUIvmoc.n84TFkA9 = vI3TfJlkYRhi0ouT2;
                    if (vI3TfJlkYRhi0ouT2.oZ7qYn()) {
                        throw new Lx1jI("Invalid <marker> element. markerHeight cannot be negative");
                    }
                    break;
                    break;
                case 30:
                    if (!"strokeWidth".equals(strTrim)) {
                        if (!"userSpaceOnUse".equals(strTrim)) {
                            throw new Lx1jI("Invalid value for attribute markerUnits");
                        }
                        nUIvmoc.rJCQt16 = true;
                    } else {
                        nUIvmoc.rJCQt16 = false;
                    }
                    break;
                case 31:
                    if ("auto".equals(strTrim)) {
                        nUIvmoc.bsO5Vo = Float.valueOf(Float.NaN);
                    } else {
                        nUIvmoc.bsO5Vo = Float.valueOf(baBvqf(strTrim));
                    }
                    break;
            }
        }
    }

    public final void e0iijGfH(Attributes attributes) throws Lx1jI {
        q1ORKN("<tref>", new Object[0]);
        sa7qfgf.GU39Hcg.RNKsLmd rNKsLmd = this.aXYSYCVY;
        if (rNKsLmd == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        if (!(rNKsLmd instanceof sa7qfgf.GU39Hcg.AL02fFI)) {
            throw new Lx1jI("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
        }
        sa7qfgf.GU39Hcg.Kuh1mAB7 kuh1mAB7 = new sa7qfgf.GU39Hcg.Kuh1mAB7();
        kuh1mAB7.eszJ2B0a = this.eszJ2B0a;
        kuh1mAB7.aXYSYCVY = this.aXYSYCVY;
        jdF33N(kuh1mAB7, attributes);
        rrOpSI(kuh1mAB7, attributes);
        wtGiK9b(kuh1mAB7, attributes);
        hOK23P5(kuh1mAB7, attributes);
        this.aXYSYCVY.eszJ2B0a(kuh1mAB7);
        sa7qfgf.GU39Hcg.RNKsLmd rNKsLmd2 = kuh1mAB7.aXYSYCVY;
        if (rNKsLmd2 instanceof sa7qfgf.GU39Hcg.DrXCNOo9) {
            kuh1mAB7.yxejkub((sa7qfgf.GU39Hcg.DrXCNOo9) rNKsLmd2);
        } else {
            kuh1mAB7.yxejkub(((sa7qfgf.GU39Hcg.ZQB7k) rNKsLmd2).zDWsfFRp());
        }
    }

    public final void eImdmIyv(Attributes attributes) throws Lx1jI {
        q1ORKN("<mask>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.O5Z56VT6 o5z56vt6 = new sa7qfgf.GU39Hcg.O5Z56VT6();
        o5z56vt6.eszJ2B0a = this.eszJ2B0a;
        o5z56vt6.aXYSYCVY = this.aXYSYCVY;
        jdF33N(o5z56vt6, attributes);
        rrOpSI(o5z56vt6, attributes);
        wtGiK9b(o5z56vt6, attributes);
        f4bPf(o5z56vt6, attributes);
        this.aXYSYCVY.eszJ2B0a(o5z56vt6);
        this.aXYSYCVY = o5z56vt6;
    }

    public final void eTQUrp(sa7qfgf.GU39Hcg.LNd998w lNd998w, Attributes attributes) throws Lx1jI {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()]) {
                case 12:
                    lNd998w.yxejkub = yRhi0ouT(strTrim);
                    break;
                case 13:
                    lNd998w.mTWLV = yRhi0ouT(strTrim);
                    break;
                case 14:
                    sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT = yRhi0ouT(strTrim);
                    lNd998w.rJCQt16 = vI3TfJlkYRhi0ouT;
                    if (vI3TfJlkYRhi0ouT.oZ7qYn()) {
                        throw new Lx1jI("Invalid <circle> element. r cannot be negative");
                    }
                    break;
                    break;
            }
        }
    }

    public final void egsKh(sa7qfgf.GU39Hcg.Gyx10a gyx10a, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()]) {
                case 15:
                    gyx10a.yxejkub = yRhi0ouT(strTrim);
                    break;
                case 16:
                    gyx10a.mTWLV = yRhi0ouT(strTrim);
                    break;
                case 17:
                    gyx10a.rJCQt16 = yRhi0ouT(strTrim);
                    break;
                case 18:
                    gyx10a.jAM6dcNA = yRhi0ouT(strTrim);
                    break;
            }
        }
    }

    public final void elpzZmY(Attributes attributes) throws Lx1jI {
        q1ORKN("<rect>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.PGzD6265 pGzD6265 = new sa7qfgf.GU39Hcg.PGzD6265();
        pGzD6265.eszJ2B0a = this.eszJ2B0a;
        pGzD6265.aXYSYCVY = this.aXYSYCVY;
        jdF33N(pGzD6265, attributes);
        rrOpSI(pGzD6265, attributes);
        bzHsCEa(pGzD6265, attributes);
        wtGiK9b(pGzD6265, attributes);
        fIz14cTt(pGzD6265, attributes);
        this.aXYSYCVY.eszJ2B0a(pGzD6265);
    }

    public final void f4bPf(sa7qfgf.GU39Hcg.O5Z56VT6 o5z56vt6, Attributes attributes) throws Lx1jI {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                o5z56vt6.rJCQt16 = yRhi0ouT(strTrim);
            } else if (i11 == 2) {
                o5z56vt6.jAM6dcNA = yRhi0ouT(strTrim);
            } else if (i11 == 3) {
                sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT = yRhi0ouT(strTrim);
                o5z56vt6.rtsRj = vI3TfJlkYRhi0ouT;
                if (vI3TfJlkYRhi0ouT.oZ7qYn()) {
                    throw new Lx1jI("Invalid <mask> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT2 = yRhi0ouT(strTrim);
                o5z56vt6.oyaOvpOs = vI3TfJlkYRhi0ouT2;
                if (vI3TfJlkYRhi0ouT2.oZ7qYn()) {
                    throw new Lx1jI("Invalid <mask> element. height cannot be negative");
                }
            } else if (i11 != 43) {
                if (i11 != 44) {
                    continue;
                } else if ("objectBoundingBox".equals(strTrim)) {
                    o5z56vt6.mTWLV = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new Lx1jI("Invalid value for attribute maskContentUnits");
                    }
                    o5z56vt6.mTWLV = Boolean.TRUE;
                }
            } else if ("objectBoundingBox".equals(strTrim)) {
                o5z56vt6.yxejkub = Boolean.FALSE;
            } else {
                if (!"userSpaceOnUse".equals(strTrim)) {
                    throw new Lx1jI("Invalid value for attribute maskUnits");
                }
                o5z56vt6.yxejkub = Boolean.TRUE;
            }
        }
    }

    public final void fDw2PHn(Attributes attributes) throws Lx1jI {
        q1ORKN("<textPath>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.VX4rr vX4rr = new sa7qfgf.GU39Hcg.VX4rr();
        vX4rr.eszJ2B0a = this.eszJ2B0a;
        vX4rr.aXYSYCVY = this.aXYSYCVY;
        jdF33N(vX4rr, attributes);
        rrOpSI(vX4rr, attributes);
        wtGiK9b(vX4rr, attributes);
        yiLiUsMh(vX4rr, attributes);
        this.aXYSYCVY.eszJ2B0a(vX4rr);
        this.aXYSYCVY = vX4rr;
        sa7qfgf.GU39Hcg.RNKsLmd rNKsLmd = vX4rr.aXYSYCVY;
        if (rNKsLmd instanceof sa7qfgf.GU39Hcg.DrXCNOo9) {
            vX4rr.yxejkub((sa7qfgf.GU39Hcg.DrXCNOo9) rNKsLmd);
        } else {
            vX4rr.yxejkub(((sa7qfgf.GU39Hcg.ZQB7k) rNKsLmd).zDWsfFRp());
        }
    }

    public final void fIz14cTt(sa7qfgf.GU39Hcg.PGzD6265 pGzD6265, Attributes attributes) throws Lx1jI {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                pGzD6265.yxejkub = yRhi0ouT(strTrim);
            } else if (i11 == 2) {
                pGzD6265.mTWLV = yRhi0ouT(strTrim);
            } else if (i11 == 3) {
                sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT = yRhi0ouT(strTrim);
                pGzD6265.rJCQt16 = vI3TfJlkYRhi0ouT;
                if (vI3TfJlkYRhi0ouT.oZ7qYn()) {
                    throw new Lx1jI("Invalid <rect> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT2 = yRhi0ouT(strTrim);
                pGzD6265.jAM6dcNA = vI3TfJlkYRhi0ouT2;
                if (vI3TfJlkYRhi0ouT2.oZ7qYn()) {
                    throw new Lx1jI("Invalid <rect> element. height cannot be negative");
                }
            } else if (i11 == 10) {
                sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT3 = yRhi0ouT(strTrim);
                pGzD6265.rtsRj = vI3TfJlkYRhi0ouT3;
                if (vI3TfJlkYRhi0ouT3.oZ7qYn()) {
                    throw new Lx1jI("Invalid <rect> element. rx cannot be negative");
                }
            } else if (i11 != 11) {
                continue;
            } else {
                sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT4 = yRhi0ouT(strTrim);
                pGzD6265.oyaOvpOs = vI3TfJlkYRhi0ouT4;
                if (vI3TfJlkYRhi0ouT4.oZ7qYn()) {
                    throw new Lx1jI("Invalid <rect> element. ry cannot be negative");
                }
            }
        }
    }

    public final void fJF5ikJ(Attributes attributes) throws Lx1jI {
        q1ORKN("<tspan>", new Object[0]);
        sa7qfgf.GU39Hcg.RNKsLmd rNKsLmd = this.aXYSYCVY;
        if (rNKsLmd == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        if (!(rNKsLmd instanceof sa7qfgf.GU39Hcg.AL02fFI)) {
            throw new Lx1jI("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
        }
        sa7qfgf.GU39Hcg.ECK8f eCK8f = new sa7qfgf.GU39Hcg.ECK8f();
        eCK8f.eszJ2B0a = this.eszJ2B0a;
        eCK8f.aXYSYCVY = this.aXYSYCVY;
        jdF33N(eCK8f, attributes);
        rrOpSI(eCK8f, attributes);
        wtGiK9b(eCK8f, attributes);
        gOqrBax(eCK8f, attributes);
        this.aXYSYCVY.eszJ2B0a(eCK8f);
        this.aXYSYCVY = eCK8f;
        sa7qfgf.GU39Hcg.RNKsLmd rNKsLmd2 = eCK8f.aXYSYCVY;
        if (rNKsLmd2 instanceof sa7qfgf.GU39Hcg.DrXCNOo9) {
            eCK8f.yxejkub((sa7qfgf.GU39Hcg.DrXCNOo9) rNKsLmd2);
        } else {
            eCK8f.yxejkub(((sa7qfgf.GU39Hcg.ZQB7k) rNKsLmd2).zDWsfFRp());
        }
    }

    public final void fk0tr(sa7qfgf.GU39Hcg.JQAVH jqavh, Attributes attributes) throws Lx1jI {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()];
            if (i11 != 6) {
                switch (i11) {
                    case 32:
                        if (!"objectBoundingBox".equals(strTrim)) {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new Lx1jI("Invalid value for attribute gradientUnits");
                            }
                            jqavh.rjljd6i = Boolean.TRUE;
                        } else {
                            jqavh.rjljd6i = Boolean.FALSE;
                        }
                        break;
                    case 33:
                        jqavh.zPJpxWz = o2Yc6s8(strTrim);
                        break;
                    case 34:
                        try {
                            jqavh.qLLw0g = sa7qfgf.GU39Hcg.Lx1jI.valueOf(strTrim);
                        } catch (IllegalArgumentException unused) {
                            throw new Lx1jI("Invalid spreadMethod attribute. \"" + strTrim + "\" is not a valid value.");
                        }
                        break;
                }
            } else if ("".equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10))) {
                jqavh.q1ORKN = strTrim;
            }
        }
    }

    public final void g6RGH0(Attributes attributes) throws Lx1jI {
        q1ORKN("<text>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.ZTkvew3 zTkvew3 = new sa7qfgf.GU39Hcg.ZTkvew3();
        zTkvew3.eszJ2B0a = this.eszJ2B0a;
        zTkvew3.aXYSYCVY = this.aXYSYCVY;
        jdF33N(zTkvew3, attributes);
        rrOpSI(zTkvew3, attributes);
        bzHsCEa(zTkvew3, attributes);
        wtGiK9b(zTkvew3, attributes);
        gOqrBax(zTkvew3, attributes);
        this.aXYSYCVY.eszJ2B0a(zTkvew3);
        this.aXYSYCVY = zTkvew3;
    }

    public final void gA0EO(sa7qfgf.GU39Hcg.HicDZW hicDZW, Attributes attributes) throws Lx1jI {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()]) {
                case 10:
                    sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT = yRhi0ouT(strTrim);
                    hicDZW.rJCQt16 = vI3TfJlkYRhi0ouT;
                    if (vI3TfJlkYRhi0ouT.oZ7qYn()) {
                        throw new Lx1jI("Invalid <ellipse> element. rx cannot be negative");
                    }
                    break;
                    break;
                case 11:
                    sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT2 = yRhi0ouT(strTrim);
                    hicDZW.jAM6dcNA = vI3TfJlkYRhi0ouT2;
                    if (vI3TfJlkYRhi0ouT2.oZ7qYn()) {
                        throw new Lx1jI("Invalid <ellipse> element. ry cannot be negative");
                    }
                    break;
                    break;
                case 12:
                    hicDZW.yxejkub = yRhi0ouT(strTrim);
                    break;
                case 13:
                    hicDZW.mTWLV = yRhi0ouT(strTrim);
                    break;
            }
        }
    }

    public final void gOqrBax(sa7qfgf.GU39Hcg.ZnYtB8l znYtB8l, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                znYtB8l.yxejkub = iQPti(strTrim);
            } else if (i11 == 2) {
                znYtB8l.mTWLV = iQPti(strTrim);
            } else if (i11 == 19) {
                znYtB8l.rJCQt16 = iQPti(strTrim);
            } else if (i11 == 20) {
                znYtB8l.jAM6dcNA = iQPti(strTrim);
            }
        }
    }

    public final void h50zL1N(Attributes attributes) throws Lx1jI {
        q1ORKN("<pattern>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.LksRT6 lksRT6 = new sa7qfgf.GU39Hcg.LksRT6();
        lksRT6.eszJ2B0a = this.eszJ2B0a;
        lksRT6.aXYSYCVY = this.aXYSYCVY;
        jdF33N(lksRT6, attributes);
        rrOpSI(lksRT6, attributes);
        wtGiK9b(lksRT6, attributes);
        kOOHmYh(lksRT6, attributes);
        sgXstV(lksRT6, attributes);
        this.aXYSYCVY.eszJ2B0a(lksRT6);
        this.aXYSYCVY = lksRT6;
    }

    public final void hFmLjv(Attributes attributes) throws Lx1jI {
        q1ORKN("<radialGradient>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.YcaGN ycaGN = new sa7qfgf.GU39Hcg.YcaGN();
        ycaGN.eszJ2B0a = this.eszJ2B0a;
        ycaGN.aXYSYCVY = this.aXYSYCVY;
        jdF33N(ycaGN, attributes);
        rrOpSI(ycaGN, attributes);
        fk0tr(ycaGN, attributes);
        aNB31q(ycaGN, attributes);
        this.aXYSYCVY.eszJ2B0a(ycaGN);
        this.aXYSYCVY = ycaGN;
    }

    public final void hOK23P5(sa7qfgf.GU39Hcg.Kuh1mAB7 kuh1mAB7, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            if (MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()] == 6 && ("".equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10)))) {
                kuh1mAB7.yxejkub = strTrim;
            }
        }
    }

    public final void ixFdeR(Attributes attributes) throws Lx1jI {
        q1ORKN("<style>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        String str = "all";
        boolean zEquals = true;
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 88) {
                zEquals = strTrim.equals("text/css");
            } else if (i11 == 89) {
                str = strTrim;
            }
        }
        if (zEquals && sa7qfgf.AAnYcst.aXYSYCVY(str, sa7qfgf.AAnYcst.XbU7b.screen)) {
            this.oZ7qYn = true;
        } else {
            this.eLbhX59K = true;
            this.zDWsfFRp = 1;
        }
    }

    public final void jAM6dcNA(String str, Map map) {
        if (str.equals("xml-stylesheet")) {
            sa7qfgf.GU39Hcg.qLLw0g();
        }
    }

    public final void jNLC3lHE(sa7qfgf.GU39Hcg.TPlO3 tPlO3, Attributes attributes) throws Lx1jI {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                tPlO3.rJCQt16 = yRhi0ouT(strTrim);
            } else if (i11 == 2) {
                tPlO3.jAM6dcNA = yRhi0ouT(strTrim);
            } else if (i11 == 3) {
                sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT = yRhi0ouT(strTrim);
                tPlO3.rtsRj = vI3TfJlkYRhi0ouT;
                if (vI3TfJlkYRhi0ouT.oZ7qYn()) {
                    throw new Lx1jI("Invalid <use> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT2 = yRhi0ouT(strTrim);
                tPlO3.oyaOvpOs = vI3TfJlkYRhi0ouT2;
                if (vI3TfJlkYRhi0ouT2.oZ7qYn()) {
                    throw new Lx1jI("Invalid <use> element. height cannot be negative");
                }
            } else if (i11 == 6 && ("".equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10)))) {
                tPlO3.mTWLV = strTrim;
            }
        }
    }

    public final void jQ1un5PA() {
        this.eszJ2B0a = new sa7qfgf.GU39Hcg();
    }

    public final void jdF33N(sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw, Attributes attributes) throws Lx1jI {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String qName = attributes.getQName(i10);
            if (qName.equals("id") || qName.equals("xml:id")) {
                ujGBKKw.eLbhX59K = attributes.getValue(i10).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String strTrim = attributes.getValue(i10).trim();
                if ("default".equals(strTrim)) {
                    ujGBKKw.zDWsfFRp = Boolean.FALSE;
                    return;
                } else {
                    if ("preserve".equals(strTrim)) {
                        ujGBKKw.zDWsfFRp = Boolean.TRUE;
                        return;
                    }
                    throw new Lx1jI("Invalid value for \"xml:space\" attribute: " + strTrim);
                }
            }
        }
    }

    public final void k3b39g5(Attributes attributes) throws Lx1jI {
        q1ORKN("<switch>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.BgOcqi bgOcqi = new sa7qfgf.GU39Hcg.BgOcqi();
        bgOcqi.eszJ2B0a = this.eszJ2B0a;
        bgOcqi.aXYSYCVY = this.aXYSYCVY;
        jdF33N(bgOcqi, attributes);
        rrOpSI(bgOcqi, attributes);
        bzHsCEa(bgOcqi, attributes);
        wtGiK9b(bgOcqi, attributes);
        this.aXYSYCVY.eszJ2B0a(bgOcqi);
        this.aXYSYCVY = bgOcqi;
    }

    public final void k85yoboL(String str, String str2, String str3, Attributes attributes) throws Lx1jI {
        if (this.eLbhX59K) {
            this.zDWsfFRp++;
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            GU39Hcg gU39HcgFromString = GU39Hcg.fromString(str2);
            switch (MY3jR.eszJ2B0a[gU39HcgFromString.ordinal()]) {
                case 1:
                    yeAakhkZ(attributes);
                    break;
                case 2:
                case 3:
                    rJCQt16(attributes);
                    break;
                case 4:
                    uTIfLNK0(attributes);
                    break;
                case 5:
                    xtDvlagA(attributes);
                    break;
                case 6:
                    pwNLHN6(attributes);
                    break;
                case 7:
                    elpzZmY(attributes);
                    break;
                case 8:
                    rjljd6i(attributes);
                    break;
                case 9:
                    uYRSwDm(attributes);
                    break;
                case 10:
                    bsO5Vo(attributes);
                    break;
                case 11:
                    tV9jQB5(attributes);
                    break;
                case 12:
                    xAepMXB(attributes);
                    break;
                case 13:
                    g6RGH0(attributes);
                    break;
                case 14:
                    fJF5ikJ(attributes);
                    break;
                case 15:
                    e0iijGfH(attributes);
                    break;
                case 16:
                    k3b39g5(attributes);
                    break;
                case 17:
                    nCkWf(attributes);
                    break;
                case 18:
                    c1pvtY(attributes);
                    break;
                case 19:
                    sMxPLer(attributes);
                    break;
                case 20:
                    hFmLjv(attributes);
                    break;
                case 21:
                    pjLCAo(attributes);
                    break;
                case 22:
                case 23:
                    this.ivfTYNl = true;
                    this.osx7Pl0E = gU39HcgFromString;
                    break;
                case 24:
                    qLLw0g(attributes);
                    break;
                case 25:
                    fDw2PHn(attributes);
                    break;
                case 26:
                    h50zL1N(attributes);
                    break;
                case 27:
                    n84TFkA9(attributes);
                    break;
                case 28:
                    kuaYnerb(attributes);
                    break;
                case 29:
                    eImdmIyv(attributes);
                    break;
                case 30:
                    ixFdeR(attributes);
                    break;
                case 31:
                    rxiMtKDl(attributes);
                    break;
                default:
                    this.eLbhX59K = true;
                    this.zDWsfFRp = 1;
                    break;
            }
        }
    }

    public final void kOOHmYh(sa7qfgf.GU39Hcg.CWlPQz9u cWlPQz9u, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 7) {
                pIeOLUO0(cWlPQz9u, strTrim);
            } else if (i11 == 87) {
                cWlPQz9u.mTWLV = rD35B(strTrim);
            }
        }
    }

    public final void kuaYnerb(Attributes attributes) throws Lx1jI {
        q1ORKN("<view>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.CWlPQz9u q5YIo = new sa7qfgf.GU39Hcg.Q5YIo();
        q5YIo.eszJ2B0a = this.eszJ2B0a;
        q5YIo.aXYSYCVY = this.aXYSYCVY;
        jdF33N(q5YIo, attributes);
        wtGiK9b(q5YIo, attributes);
        kOOHmYh(q5YIo, attributes);
        this.aXYSYCVY.eszJ2B0a(q5YIo);
        this.aXYSYCVY = q5YIo;
    }

    public final void m7KrVcu(sa7qfgf.GU39Hcg.ItX6BnZf itX6BnZf, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            if (MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()] == 37) {
                itX6BnZf.oZ7qYn = ajI4U(strTrim);
            }
        }
    }

    public sa7qfgf.GU39Hcg mK94T(InputStream inputStream, boolean z10) {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int i10 = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (i10 == 35615) {
                inputStream = new BufferedInputStream(new GZIPInputStream(inputStream));
            }
        } catch (IOException unused) {
        }
        try {
            inputStream.mark(4096);
            bJd1xA(inputStream, z10);
            return this.eszJ2B0a;
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
            }
        }
    }

    public final void mTWLV(String str, String str2, String str3) {
        if (this.eLbhX59K) {
            int i10 = this.zDWsfFRp - 1;
            this.zDWsfFRp = i10;
            if (i10 == 0) {
                this.eLbhX59K = false;
                return;
            }
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            int i11 = MY3jR.eszJ2B0a[GU39Hcg.fromString(str2).ordinal()];
            if (i11 != 1 && i11 != 2 && i11 != 4 && i11 != 5 && i11 != 13 && i11 != 14) {
                switch (i11) {
                    case 22:
                    case 23:
                        this.ivfTYNl = false;
                        StringBuilder sb2 = this.dUI84;
                        if (sb2 != null) {
                            GU39Hcg gU39Hcg = this.osx7Pl0E;
                            if (gU39Hcg == GU39Hcg.title) {
                                this.eszJ2B0a.eTQUrp(sb2.toString());
                            } else if (gU39Hcg == GU39Hcg.desc) {
                                this.eszJ2B0a.bsO5Vo(sb2.toString());
                            }
                            this.dUI84.setLength(0);
                        }
                        break;
                    case 30:
                        StringBuilder sb3 = this.rjljd6i;
                        if (sb3 != null) {
                            this.oZ7qYn = false;
                            wZvYQ(sb3.toString());
                            this.rjljd6i.setLength(0);
                        }
                        break;
                }
                return;
            }
            this.aXYSYCVY = ((sa7qfgf.GU39Hcg.UvR31Td) this.aXYSYCVY).aXYSYCVY;
        }
    }

    public final void myMyVU(sa7qfgf.GU39Hcg.Jg4Z0Io9 jg4Z0Io9, Attributes attributes) throws Lx1jI {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 8) {
                jg4Z0Io9.yxejkub = asrpyB(strTrim);
            } else if (i11 != 9) {
                continue;
            } else {
                Float fValueOf = Float.valueOf(baBvqf(strTrim));
                jg4Z0Io9.mTWLV = fValueOf;
                if (fValueOf.floatValue() < 0.0f) {
                    throw new Lx1jI("Invalid <path> element. pathLength cannot be negative");
                }
            }
        }
    }

    public final void n84TFkA9(Attributes attributes) throws Lx1jI {
        q1ORKN("<image>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.U080F u080f = new sa7qfgf.GU39Hcg.U080F();
        u080f.eszJ2B0a = this.eszJ2B0a;
        u080f.aXYSYCVY = this.aXYSYCVY;
        jdF33N(u080f, attributes);
        rrOpSI(u080f, attributes);
        bzHsCEa(u080f, attributes);
        wtGiK9b(u080f, attributes);
        z3luKc(u080f, attributes);
        this.aXYSYCVY.eszJ2B0a(u080f);
        this.aXYSYCVY = u080f;
    }

    public final void nCkWf(Attributes attributes) throws Lx1jI {
        q1ORKN("<symbol>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.CWlPQz9u fsJiNjAN = new sa7qfgf.GU39Hcg.FsJiNjAN();
        fsJiNjAN.eszJ2B0a = this.eszJ2B0a;
        fsJiNjAN.aXYSYCVY = this.aXYSYCVY;
        jdF33N(fsJiNjAN, attributes);
        rrOpSI(fsJiNjAN, attributes);
        wtGiK9b(fsJiNjAN, attributes);
        kOOHmYh(fsJiNjAN, attributes);
        this.aXYSYCVY.eszJ2B0a(fsJiNjAN);
        this.aXYSYCVY = fsJiNjAN;
    }

    public final void nyeBEo(sa7qfgf.GU39Hcg.N1vNRFSd n1vNRFSd, Attributes attributes) throws Lx1jI {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            if (MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()] == 38) {
                if ("objectBoundingBox".equals(strTrim)) {
                    n1vNRFSd.mTWLV = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new Lx1jI("Invalid value for attribute clipPathUnits");
                    }
                    n1vNRFSd.mTWLV = Boolean.TRUE;
                }
            }
        }
    }

    public final Matrix o2Yc6s8(String str) throws Lx1jI {
        Matrix matrix = new Matrix();
        HicDZW hicDZW = new HicDZW(str);
        hicDZW.eTQUrp();
        while (!hicDZW.oZ7qYn()) {
            String strYxejkub = hicDZW.yxejkub();
            if (strYxejkub == null) {
                throw new Lx1jI("Bad transform function encountered in transform list: " + str);
            }
            switch (strYxejkub) {
                case "matrix":
                    hicDZW.eTQUrp();
                    float fUYRSwDm = hicDZW.uYRSwDm();
                    hicDZW.mK94T();
                    float fUYRSwDm2 = hicDZW.uYRSwDm();
                    hicDZW.mK94T();
                    float fUYRSwDm3 = hicDZW.uYRSwDm();
                    hicDZW.mK94T();
                    float fUYRSwDm4 = hicDZW.uYRSwDm();
                    hicDZW.mK94T();
                    float fUYRSwDm5 = hicDZW.uYRSwDm();
                    hicDZW.mK94T();
                    float fUYRSwDm6 = hicDZW.uYRSwDm();
                    hicDZW.eTQUrp();
                    if (Float.isNaN(fUYRSwDm6) || !hicDZW.osx7Pl0E(')')) {
                        throw new Lx1jI("Invalid transform list: " + str);
                    }
                    Matrix matrix2 = new Matrix();
                    matrix2.setValues(new float[]{fUYRSwDm, fUYRSwDm3, fUYRSwDm5, fUYRSwDm2, fUYRSwDm4, fUYRSwDm6, 0.0f, 0.0f, 1.0f});
                    matrix.preConcat(matrix2);
                    break;
                    break;
                case "rotate":
                    hicDZW.eTQUrp();
                    float fUYRSwDm7 = hicDZW.uYRSwDm();
                    float fC1pvtY = hicDZW.c1pvtY();
                    float fC1pvtY2 = hicDZW.c1pvtY();
                    hicDZW.eTQUrp();
                    if (Float.isNaN(fUYRSwDm7) || !hicDZW.osx7Pl0E(')')) {
                        throw new Lx1jI("Invalid transform list: " + str);
                    }
                    if (Float.isNaN(fC1pvtY)) {
                        matrix.preRotate(fUYRSwDm7);
                    } else {
                        if (Float.isNaN(fC1pvtY2)) {
                            throw new Lx1jI("Invalid transform list: " + str);
                        }
                        matrix.preRotate(fUYRSwDm7, fC1pvtY, fC1pvtY2);
                    }
                    break;
                    break;
                case "scale":
                    hicDZW.eTQUrp();
                    float fUYRSwDm8 = hicDZW.uYRSwDm();
                    float fC1pvtY3 = hicDZW.c1pvtY();
                    hicDZW.eTQUrp();
                    if (Float.isNaN(fUYRSwDm8) || !hicDZW.osx7Pl0E(')')) {
                        throw new Lx1jI("Invalid transform list: " + str);
                    }
                    if (!Float.isNaN(fC1pvtY3)) {
                        matrix.preScale(fUYRSwDm8, fC1pvtY3);
                    } else {
                        matrix.preScale(fUYRSwDm8, fUYRSwDm8);
                    }
                    break;
                    break;
                case "skewX":
                    hicDZW.eTQUrp();
                    float fUYRSwDm9 = hicDZW.uYRSwDm();
                    hicDZW.eTQUrp();
                    if (Float.isNaN(fUYRSwDm9) || !hicDZW.osx7Pl0E(')')) {
                        throw new Lx1jI("Invalid transform list: " + str);
                    }
                    matrix.preSkew((float) Math.tan(Math.toRadians(fUYRSwDm9)), 0.0f);
                    break;
                    break;
                case "skewY":
                    hicDZW.eTQUrp();
                    float fUYRSwDm10 = hicDZW.uYRSwDm();
                    hicDZW.eTQUrp();
                    if (Float.isNaN(fUYRSwDm10) || !hicDZW.osx7Pl0E(')')) {
                        throw new Lx1jI("Invalid transform list: " + str);
                    }
                    matrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(fUYRSwDm10)));
                    break;
                    break;
                case "translate":
                    hicDZW.eTQUrp();
                    float fUYRSwDm11 = hicDZW.uYRSwDm();
                    float fC1pvtY4 = hicDZW.c1pvtY();
                    hicDZW.eTQUrp();
                    if (Float.isNaN(fUYRSwDm11) || !hicDZW.osx7Pl0E(')')) {
                        throw new Lx1jI("Invalid transform list: " + str);
                    }
                    if (!Float.isNaN(fC1pvtY4)) {
                        matrix.preTranslate(fUYRSwDm11, fC1pvtY4);
                    } else {
                        matrix.preTranslate(fUYRSwDm11, 0.0f);
                    }
                    break;
                    break;
                default:
                    throw new Lx1jI("Invalid transform list fn: " + strYxejkub + ")");
            }
            if (hicDZW.oZ7qYn()) {
                return matrix;
            }
            hicDZW.mK94T();
        }
        return matrix;
    }

    public final void oZ7qYn(String str) {
        sa7qfgf.GU39Hcg.Qq2TyU2J qq2TyU2J = (sa7qfgf.GU39Hcg.Qq2TyU2J) this.aXYSYCVY;
        int size = qq2TyU2J.rjljd6i.size();
        sa7qfgf.GU39Hcg.UvR31Td uvR31Td = size == 0 ? null : (sa7qfgf.GU39Hcg.UvR31Td) qq2TyU2J.rjljd6i.get(size - 1);
        if (!(uvR31Td instanceof sa7qfgf.GU39Hcg.B7egvu)) {
            this.aXYSYCVY.eszJ2B0a(new sa7qfgf.GU39Hcg.B7egvu(str));
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sa7qfgf.GU39Hcg.B7egvu b7egvu = (sa7qfgf.GU39Hcg.B7egvu) uvR31Td;
        sb2.append(b7egvu.eLbhX59K);
        sb2.append(str);
        b7egvu.eLbhX59K = sb2.toString();
    }

    public final void pjLCAo(Attributes attributes) throws Lx1jI {
        q1ORKN("<stop>", new Object[0]);
        sa7qfgf.GU39Hcg.RNKsLmd rNKsLmd = this.aXYSYCVY;
        if (rNKsLmd == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        if (!(rNKsLmd instanceof sa7qfgf.GU39Hcg.JQAVH)) {
            throw new Lx1jI("Invalid document. <stop> elements are only valid inside <linearGradient> or <radialGradient> elements.");
        }
        sa7qfgf.GU39Hcg.ItX6BnZf itX6BnZf = new sa7qfgf.GU39Hcg.ItX6BnZf();
        itX6BnZf.eszJ2B0a = this.eszJ2B0a;
        itX6BnZf.aXYSYCVY = this.aXYSYCVY;
        jdF33N(itX6BnZf, attributes);
        rrOpSI(itX6BnZf, attributes);
        m7KrVcu(itX6BnZf, attributes);
        this.aXYSYCVY.eszJ2B0a(itX6BnZf);
        this.aXYSYCVY = itX6BnZf;
    }

    public final void pwNLHN6(Attributes attributes) throws Lx1jI {
        q1ORKN("<path>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.Jg4Z0Io9 jg4Z0Io9 = new sa7qfgf.GU39Hcg.Jg4Z0Io9();
        jg4Z0Io9.eszJ2B0a = this.eszJ2B0a;
        jg4Z0Io9.aXYSYCVY = this.aXYSYCVY;
        jdF33N(jg4Z0Io9, attributes);
        rrOpSI(jg4Z0Io9, attributes);
        bzHsCEa(jg4Z0Io9, attributes);
        wtGiK9b(jg4Z0Io9, attributes);
        myMyVU(jg4Z0Io9, attributes);
        this.aXYSYCVY.eszJ2B0a(jg4Z0Io9);
    }

    public final void qLLw0g(Attributes attributes) throws Lx1jI {
        q1ORKN("<clipPath>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.N1vNRFSd n1vNRFSd = new sa7qfgf.GU39Hcg.N1vNRFSd();
        n1vNRFSd.eszJ2B0a = this.eszJ2B0a;
        n1vNRFSd.aXYSYCVY = this.aXYSYCVY;
        jdF33N(n1vNRFSd, attributes);
        rrOpSI(n1vNRFSd, attributes);
        bzHsCEa(n1vNRFSd, attributes);
        wtGiK9b(n1vNRFSd, attributes);
        nyeBEo(n1vNRFSd, attributes);
        this.aXYSYCVY.eszJ2B0a(n1vNRFSd);
        this.aXYSYCVY = n1vNRFSd;
    }

    public final void rJCQt16(Attributes attributes) throws Lx1jI {
        q1ORKN("<g>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.VVpVRy vVpVRy = new sa7qfgf.GU39Hcg.VVpVRy();
        vVpVRy.eszJ2B0a = this.eszJ2B0a;
        vVpVRy.aXYSYCVY = this.aXYSYCVY;
        jdF33N(vVpVRy, attributes);
        rrOpSI(vVpVRy, attributes);
        bzHsCEa(vVpVRy, attributes);
        wtGiK9b(vVpVRy, attributes);
        this.aXYSYCVY.eszJ2B0a(vVpVRy);
        this.aXYSYCVY = vVpVRy;
    }

    public final void rjljd6i(Attributes attributes) throws Lx1jI {
        q1ORKN("<circle>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.LNd998w lNd998w = new sa7qfgf.GU39Hcg.LNd998w();
        lNd998w.eszJ2B0a = this.eszJ2B0a;
        lNd998w.aXYSYCVY = this.aXYSYCVY;
        jdF33N(lNd998w, attributes);
        rrOpSI(lNd998w, attributes);
        bzHsCEa(lNd998w, attributes);
        wtGiK9b(lNd998w, attributes);
        eTQUrp(lNd998w, attributes);
        this.aXYSYCVY.eszJ2B0a(lNd998w);
    }

    public final void rrOpSI(sa7qfgf.GU39Hcg.UjGBKKw ujGBKKw, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            if (strTrim.length() != 0) {
                int i11 = MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()];
                if (i11 == 45) {
                    oG3PNj(ujGBKKw, strTrim);
                } else if (i11 != 46) {
                    if (ujGBKKw.ivfTYNl == null) {
                        ujGBKKw.ivfTYNl = new sa7qfgf.GU39Hcg.GMtmhHQ();
                    }
                    sxIF4R1(ujGBKKw.ivfTYNl, attributes.getLocalName(i10), attributes.getValue(i10).trim());
                } else {
                    ujGBKKw.dUI84 = sa7qfgf.AAnYcst.osx7Pl0E(strTrim);
                }
            }
        }
    }

    public final void rxiMtKDl(Attributes attributes) throws Lx1jI {
        q1ORKN("<solidColor>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.AliKj1I aliKj1I = new sa7qfgf.GU39Hcg.AliKj1I();
        aliKj1I.eszJ2B0a = this.eszJ2B0a;
        aliKj1I.aXYSYCVY = this.aXYSYCVY;
        jdF33N(aliKj1I, attributes);
        rrOpSI(aliKj1I, attributes);
        this.aXYSYCVY.eszJ2B0a(aliKj1I);
        this.aXYSYCVY = aliKj1I;
    }

    public final void sMxPLer(Attributes attributes) throws Lx1jI {
        q1ORKN("<linearGradient>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.QChIE25g qChIE25g = new sa7qfgf.GU39Hcg.QChIE25g();
        qChIE25g.eszJ2B0a = this.eszJ2B0a;
        qChIE25g.aXYSYCVY = this.aXYSYCVY;
        jdF33N(qChIE25g, attributes);
        rrOpSI(qChIE25g, attributes);
        fk0tr(qChIE25g, attributes);
        ceTXybVl(qChIE25g, attributes);
        this.aXYSYCVY.eszJ2B0a(qChIE25g);
        this.aXYSYCVY = qChIE25g;
    }

    public final void sVizei(sa7qfgf.GU39Hcg.ZKBAd zKBAd, Attributes attributes) throws Lx1jI {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                zKBAd.rJCQt16 = yRhi0ouT(strTrim);
            } else if (i11 == 2) {
                zKBAd.jAM6dcNA = yRhi0ouT(strTrim);
            } else if (i11 == 3) {
                sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT = yRhi0ouT(strTrim);
                zKBAd.rtsRj = vI3TfJlkYRhi0ouT;
                if (vI3TfJlkYRhi0ouT.oZ7qYn()) {
                    throw new Lx1jI("Invalid <svg> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT2 = yRhi0ouT(strTrim);
                zKBAd.oyaOvpOs = vI3TfJlkYRhi0ouT2;
                if (vI3TfJlkYRhi0ouT2.oZ7qYn()) {
                    throw new Lx1jI("Invalid <svg> element. height cannot be negative");
                }
            } else if (i11 == 5) {
                zKBAd.n84TFkA9 = strTrim;
            }
        }
    }

    public final void sgXstV(sa7qfgf.GU39Hcg.LksRT6 lksRT6, Attributes attributes) throws Lx1jI {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                lksRT6.oyaOvpOs = yRhi0ouT(strTrim);
            } else if (i11 == 2) {
                lksRT6.n84TFkA9 = yRhi0ouT(strTrim);
            } else if (i11 == 3) {
                sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT = yRhi0ouT(strTrim);
                lksRT6.bsO5Vo = vI3TfJlkYRhi0ouT;
                if (vI3TfJlkYRhi0ouT.oZ7qYn()) {
                    throw new Lx1jI("Invalid <pattern> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT2 = yRhi0ouT(strTrim);
                lksRT6.sMxPLer = vI3TfJlkYRhi0ouT2;
                if (vI3TfJlkYRhi0ouT2.oZ7qYn()) {
                    throw new Lx1jI("Invalid <pattern> element. height cannot be negative");
                }
            } else if (i11 != 6) {
                switch (i11) {
                    case 40:
                        if (!"objectBoundingBox".equals(strTrim)) {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new Lx1jI("Invalid value for attribute patternUnits");
                            }
                            lksRT6.rJCQt16 = Boolean.TRUE;
                        } else {
                            lksRT6.rJCQt16 = Boolean.FALSE;
                        }
                        break;
                    case 41:
                        if (!"objectBoundingBox".equals(strTrim)) {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new Lx1jI("Invalid value for attribute patternContentUnits");
                            }
                            lksRT6.jAM6dcNA = Boolean.TRUE;
                        } else {
                            lksRT6.jAM6dcNA = Boolean.FALSE;
                        }
                        break;
                    case 42:
                        lksRT6.rtsRj = o2Yc6s8(strTrim);
                        break;
                }
            } else if ("".equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10))) {
                lksRT6.c1pvtY = strTrim;
            }
        }
    }

    public final void tV9jQB5(Attributes attributes) throws Lx1jI {
        q1ORKN("<polyline>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.RkdvoZ rkdvoZ = new sa7qfgf.GU39Hcg.RkdvoZ();
        rkdvoZ.eszJ2B0a = this.eszJ2B0a;
        rkdvoZ.aXYSYCVY = this.aXYSYCVY;
        jdF33N(rkdvoZ, attributes);
        rrOpSI(rkdvoZ, attributes);
        bzHsCEa(rkdvoZ, attributes);
        wtGiK9b(rkdvoZ, attributes);
        ydGaB1bU(rkdvoZ, attributes, "polyline");
        this.aXYSYCVY.eszJ2B0a(rkdvoZ);
    }

    public final void uTIfLNK0(Attributes attributes) throws Lx1jI {
        q1ORKN("<defs>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.C2234GU39Hcg c2234GU39Hcg = new sa7qfgf.GU39Hcg.C2234GU39Hcg();
        c2234GU39Hcg.eszJ2B0a = this.eszJ2B0a;
        c2234GU39Hcg.aXYSYCVY = this.aXYSYCVY;
        jdF33N(c2234GU39Hcg, attributes);
        rrOpSI(c2234GU39Hcg, attributes);
        bzHsCEa(c2234GU39Hcg, attributes);
        this.aXYSYCVY.eszJ2B0a(c2234GU39Hcg);
        this.aXYSYCVY = c2234GU39Hcg;
    }

    public final void uYRSwDm(Attributes attributes) throws Lx1jI {
        q1ORKN("<ellipse>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.HicDZW hicDZW = new sa7qfgf.GU39Hcg.HicDZW();
        hicDZW.eszJ2B0a = this.eszJ2B0a;
        hicDZW.aXYSYCVY = this.aXYSYCVY;
        jdF33N(hicDZW, attributes);
        rrOpSI(hicDZW, attributes);
        bzHsCEa(hicDZW, attributes);
        wtGiK9b(hicDZW, attributes);
        gA0EO(hicDZW, attributes);
        this.aXYSYCVY.eszJ2B0a(hicDZW);
    }

    public final void wZvYQ(String str) {
        this.eszJ2B0a.eszJ2B0a(new sa7qfgf.AAnYcst(sa7qfgf.AAnYcst.XbU7b.screen, sa7qfgf.AAnYcst.JmXmcSi.Document).zDWsfFRp(str));
    }

    public final void wtGiK9b(sa7qfgf.GU39Hcg.EY5bX eY5bX, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()]) {
                case 21:
                    eY5bX.oZ7qYn(aB0u11(strTrim));
                    break;
                case 22:
                    eY5bX.qLLw0g(strTrim);
                    break;
                case 23:
                    eY5bX.ivfTYNl(gGesuy64(strTrim));
                    break;
                case 24:
                    eY5bX.zPJpxWz(sgCXktTD(strTrim));
                    break;
                case 25:
                    List listGbFHS2 = gbFHS2(strTrim);
                    eY5bX.eLbhX59K(listGbFHS2 != null ? new HashSet(listGbFHS2) : new HashSet(0));
                    break;
            }
        }
    }

    public final void wzitIAJ8(String str) {
        if (this.eLbhX59K) {
            return;
        }
        if (this.ivfTYNl) {
            if (this.dUI84 == null) {
                this.dUI84 = new StringBuilder(str.length());
            }
            this.dUI84.append(str);
        } else if (this.oZ7qYn) {
            if (this.rjljd6i == null) {
                this.rjljd6i = new StringBuilder(str.length());
            }
            this.rjljd6i.append(str);
        } else if (this.aXYSYCVY instanceof sa7qfgf.GU39Hcg.AL02fFI) {
            oZ7qYn(str);
        }
    }

    public final void xAepMXB(Attributes attributes) throws Lx1jI {
        q1ORKN("<polygon>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.RkdvoZ iMpOqqn = new sa7qfgf.GU39Hcg.IMpOqqn();
        iMpOqqn.eszJ2B0a = this.eszJ2B0a;
        iMpOqqn.aXYSYCVY = this.aXYSYCVY;
        jdF33N(iMpOqqn, attributes);
        rrOpSI(iMpOqqn, attributes);
        bzHsCEa(iMpOqqn, attributes);
        wtGiK9b(iMpOqqn, attributes);
        ydGaB1bU(iMpOqqn, attributes, "polygon");
        this.aXYSYCVY.eszJ2B0a(iMpOqqn);
    }

    public final void xtDvlagA(Attributes attributes) throws Lx1jI {
        q1ORKN("<use>", new Object[0]);
        if (this.aXYSYCVY == null) {
            throw new Lx1jI("Invalid document. Root element must be <svg>");
        }
        sa7qfgf.GU39Hcg.TPlO3 tPlO3 = new sa7qfgf.GU39Hcg.TPlO3();
        tPlO3.eszJ2B0a = this.eszJ2B0a;
        tPlO3.aXYSYCVY = this.aXYSYCVY;
        jdF33N(tPlO3, attributes);
        rrOpSI(tPlO3, attributes);
        bzHsCEa(tPlO3, attributes);
        wtGiK9b(tPlO3, attributes);
        jNLC3lHE(tPlO3, attributes);
        this.aXYSYCVY.eszJ2B0a(tPlO3);
        this.aXYSYCVY = tPlO3;
    }

    public final void ydGaB1bU(sa7qfgf.GU39Hcg.RkdvoZ rkdvoZ, Attributes attributes, String str) throws Lx1jI {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            if (W7Cnq5.fromString(attributes.getLocalName(i10)) == W7Cnq5.points) {
                HicDZW hicDZW = new HicDZW(attributes.getValue(i10));
                ArrayList arrayList = new ArrayList();
                hicDZW.eTQUrp();
                while (!hicDZW.oZ7qYn()) {
                    float fUYRSwDm = hicDZW.uYRSwDm();
                    if (Float.isNaN(fUYRSwDm)) {
                        throw new Lx1jI("Invalid <" + str + "> points attribute. Non-coordinate content found in list.");
                    }
                    hicDZW.mK94T();
                    float fUYRSwDm2 = hicDZW.uYRSwDm();
                    if (Float.isNaN(fUYRSwDm2)) {
                        throw new Lx1jI("Invalid <" + str + "> points attribute. There should be an even number of coordinates.");
                    }
                    hicDZW.mK94T();
                    arrayList.add(Float.valueOf(fUYRSwDm));
                    arrayList.add(Float.valueOf(fUYRSwDm2));
                }
                rkdvoZ.yxejkub = new float[arrayList.size()];
                Iterator it2 = arrayList.iterator();
                int i11 = 0;
                while (it2.hasNext()) {
                    rkdvoZ.yxejkub[i11] = ((Float) it2.next()).floatValue();
                    i11++;
                }
            }
        }
    }

    public final void yeAakhkZ(Attributes attributes) throws Lx1jI {
        q1ORKN("<svg>", new Object[0]);
        sa7qfgf.GU39Hcg.ZKBAd zKBAd = new sa7qfgf.GU39Hcg.ZKBAd();
        zKBAd.eszJ2B0a = this.eszJ2B0a;
        zKBAd.aXYSYCVY = this.aXYSYCVY;
        jdF33N(zKBAd, attributes);
        rrOpSI(zKBAd, attributes);
        wtGiK9b(zKBAd, attributes);
        kOOHmYh(zKBAd, attributes);
        sVizei(zKBAd, attributes);
        sa7qfgf.GU39Hcg.RNKsLmd rNKsLmd = this.aXYSYCVY;
        if (rNKsLmd == null) {
            this.eszJ2B0a.mK94T(zKBAd);
        } else {
            rNKsLmd.eszJ2B0a(zKBAd);
        }
        this.aXYSYCVY = zKBAd;
    }

    public final void yiLiUsMh(sa7qfgf.GU39Hcg.VX4rr vX4rr, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()];
            if (i11 != 6) {
                if (i11 == 39) {
                    vX4rr.mTWLV = yRhi0ouT(strTrim);
                }
            } else if ("".equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10))) {
                vX4rr.yxejkub = strTrim;
            }
        }
    }

    public final void z3luKc(sa7qfgf.GU39Hcg.U080F u080f, Attributes attributes) throws Lx1jI {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = MY3jR.aXYSYCVY[W7Cnq5.fromString(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                u080f.rJCQt16 = yRhi0ouT(strTrim);
            } else if (i11 == 2) {
                u080f.jAM6dcNA = yRhi0ouT(strTrim);
            } else if (i11 == 3) {
                sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT = yRhi0ouT(strTrim);
                u080f.rtsRj = vI3TfJlkYRhi0ouT;
                if (vI3TfJlkYRhi0ouT.oZ7qYn()) {
                    throw new Lx1jI("Invalid <use> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                sa7qfgf.GU39Hcg.VI3TfJlk vI3TfJlkYRhi0ouT2 = yRhi0ouT(strTrim);
                u080f.oyaOvpOs = vI3TfJlkYRhi0ouT2;
                if (vI3TfJlkYRhi0ouT2.oZ7qYn()) {
                    throw new Lx1jI("Invalid <use> element. height cannot be negative");
                }
            } else if (i11 != 6) {
                if (i11 == 7) {
                    pIeOLUO0(u080f, strTrim);
                }
            } else if ("".equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10))) {
                u080f.mTWLV = strTrim;
            }
        }
    }

    public final void yxejkub() {
    }

    public final void q1ORKN(String str, Object... objArr) {
    }
}
