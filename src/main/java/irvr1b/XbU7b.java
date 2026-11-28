package irvr1b;

import Oa.zP.COsHXoE;
import android.location.Location;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b {
    public static final String eLbhX59K = "XbU7b";
    public boolean aXYSYCVY = false;
    public final znre2z.MY3jR eszJ2B0a;
    public static final ThreadLocal zDWsfFRp = new MY3jR();
    public static final ThreadLocal ivfTYNl = new AAnYcst();
    public static final ThreadLocal osx7Pl0E = new RFQ3AA8();
    public static final List dUI84 = uYRSwDm();
    public static final List oZ7qYn = Arrays.asList("ImageWidth", "ImageLength", "PixelXDimension", "PixelYDimension", "Compression", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation");

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat(p497q7.SFMiYa.BUS_ORDER_SUMMARY_INPUT_TIME_FORMAT, Locale.US);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public final double eszJ2B0a;

            public MY3jR(double d10) {
                this.eszJ2B0a = d10;
            }

            public double eszJ2B0a() {
                return this.eszJ2B0a / 2.23694d;
            }
        }

        public static MY3jR aXYSYCVY(double d10) {
            return new MY3jR(d10 * 1.15078d);
        }

        public static MY3jR eLbhX59K(double d10) {
            return new MY3jR(d10);
        }

        public static MY3jR eszJ2B0a(double d10) {
            return new MY3jR(d10 * 0.621371d);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        }
    }

    public XbU7b(znre2z.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    public static Date eLbhX59K(String str) {
        return ((SimpleDateFormat) zDWsfFRp.get()).parse(str);
    }

    public static Date ivfTYNl(String str) {
        return ((SimpleDateFormat) ivfTYNl.get()).parse(str);
    }

    public static XbU7b oZ7qYn(File file) {
        return rjljd6i(file.toString());
    }

    public static String osx7Pl0E(long j10) {
        return ((SimpleDateFormat) osx7Pl0E.get()).format(new Date(j10));
    }

    public static XbU7b qLLw0g(InputStream inputStream) {
        return new XbU7b(new znre2z.MY3jR(inputStream));
    }

    public static XbU7b rjljd6i(String str) {
        return new XbU7b(new znre2z.MY3jR(str));
    }

    public static Date zDWsfFRp(String str) {
        return ((SimpleDateFormat) osx7Pl0E.get()).parse(str);
    }

    public static XbU7b zPJpxWz(androidx.camera.core.LNd998w lNd998w) {
        ByteBuffer byteBufferZDWsfFRp = lNd998w.pv6OM()[0].zDWsfFRp();
        byteBufferZDWsfFRp.rewind();
        byte[] bArr = new byte[byteBufferZDWsfFRp.capacity()];
        byteBufferZDWsfFRp.get(bArr);
        return qLLw0g(new ByteArrayInputStream(bArr));
    }

    public void aXYSYCVY(Location location) {
        this.eszJ2B0a.gbFHS2(location);
    }

    public boolean bsO5Vo() {
        return jAM6dcNA() == 2;
    }

    public final long c1pvtY(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return zDWsfFRp(str).getTime();
        } catch (ParseException unused) {
            return -1L;
        }
    }

    public void dUI84(XbU7b xbU7b) {
        ArrayList<String> arrayList = new ArrayList(dUI84);
        arrayList.removeAll(oZ7qYn);
        for (String str : arrayList) {
            String strQLLw0g = this.eszJ2B0a.qLLw0g(str);
            String strQLLw0g2 = xbU7b.eszJ2B0a.qLLw0g(str);
            if (strQLLw0g != null && !strQLLw0g.equals(strQLLw0g2)) {
                xbU7b.eszJ2B0a.oFBLnx7(str, strQLLw0g);
            }
        }
    }

    public final long eImdmIyv(String str, String str2) {
        if (str == null && str2 == null) {
            return -1L;
        }
        if (str2 == null) {
            try {
                return eLbhX59K(str).getTime();
            } catch (ParseException unused) {
                return -1L;
            }
        }
        if (str == null) {
            try {
                return ivfTYNl(str2).getTime();
            } catch (ParseException unused2) {
                return -1L;
            }
        }
        return c1pvtY(str + " " + str2);
    }

    public void eTQUrp() throws Throwable {
        if (!this.aXYSYCVY) {
            eszJ2B0a();
        }
        this.eszJ2B0a.htsFy();
    }

    public final void eszJ2B0a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strOsx7Pl0E = osx7Pl0E(jCurrentTimeMillis);
        this.eszJ2B0a.oFBLnx7("DateTime", strOsx7Pl0E);
        try {
            this.eszJ2B0a.oFBLnx7("SubSecTime", Long.toString(jCurrentTimeMillis - zDWsfFRp(strOsx7Pl0E).getTime()));
        } catch (ParseException unused) {
        }
    }

    public int jAM6dcNA() {
        return this.eszJ2B0a.uTIfLNK0("Orientation", 0);
    }

    public void mK94T(int i10) {
        if (i10 % 90 != 0) {
            BcXKTU.q1ORKN(eLbhX59K, String.format(Locale.US, "Can only rotate in right angles (eg. 0, 90, 180, 270). %d is unsupported.", Integer.valueOf(i10)));
            this.eszJ2B0a.oFBLnx7("Orientation", String.valueOf(0));
            return;
        }
        int i11 = i10 % 360;
        int iJAM6dcNA = jAM6dcNA();
        while (i11 < 0) {
            i11 += 90;
            switch (iJAM6dcNA) {
                case 2:
                    iJAM6dcNA = 5;
                    break;
                case 3:
                case 8:
                    iJAM6dcNA = 6;
                    break;
                case 4:
                    iJAM6dcNA = 7;
                    break;
                case 5:
                    iJAM6dcNA = 4;
                    break;
                case 6:
                    iJAM6dcNA = 1;
                    break;
                case 7:
                    iJAM6dcNA = 2;
                    break;
                default:
                    iJAM6dcNA = 8;
                    break;
            }
        }
        while (i11 > 0) {
            i11 -= 90;
            switch (iJAM6dcNA) {
                case 2:
                    iJAM6dcNA = 7;
                    break;
                case 3:
                    iJAM6dcNA = 8;
                    break;
                case 4:
                    iJAM6dcNA = 5;
                    break;
                case 5:
                    iJAM6dcNA = 2;
                    break;
                case 6:
                    iJAM6dcNA = 3;
                    break;
                case 7:
                    iJAM6dcNA = 4;
                    break;
                case 8:
                    iJAM6dcNA = 1;
                    break;
                default:
                    iJAM6dcNA = 6;
                    break;
            }
        }
        this.eszJ2B0a.oFBLnx7("Orientation", String.valueOf(iJAM6dcNA));
    }

    public int mTWLV() {
        return this.eszJ2B0a.uTIfLNK0("ImageLength", 0);
    }

    public int n84TFkA9() {
        return this.eszJ2B0a.uTIfLNK0("ImageWidth", 0);
    }

    public long oyaOvpOs() {
        long jC1pvtY = c1pvtY(this.eszJ2B0a.qLLw0g("DateTimeOriginal"));
        if (jC1pvtY == -1) {
            return -1L;
        }
        String strQLLw0g = this.eszJ2B0a.qLLw0g("SubSecTimeOriginal");
        if (strQLLw0g == null) {
            return jC1pvtY;
        }
        try {
            long j10 = Long.parseLong(strQLLw0g);
            while (j10 > 1000) {
                j10 /= 10;
            }
            return jC1pvtY + j10;
        } catch (NumberFormatException unused) {
            return jC1pvtY;
        }
    }

    public void q1ORKN() {
        int i10;
        switch (jAM6dcNA()) {
            case 2:
                i10 = 1;
                break;
            case 3:
                i10 = 4;
                break;
            case 4:
                i10 = 3;
                break;
            case 5:
                i10 = 6;
                break;
            case 6:
                i10 = 5;
                break;
            case 7:
                i10 = 8;
                break;
            case 8:
                i10 = 7;
                break;
            default:
                i10 = 2;
                break;
        }
        this.eszJ2B0a.oFBLnx7("Orientation", String.valueOf(i10));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    public Location rJCQt16() {
        byte b10;
        double dEszJ2B0a;
        String strQLLw0g = this.eszJ2B0a.qLLw0g("GPSProcessingMethod");
        double[] dArrRJCQt16 = this.eszJ2B0a.rJCQt16();
        double dZPJpxWz = this.eszJ2B0a.zPJpxWz(0.0d);
        double dQ1ORKN = this.eszJ2B0a.q1ORKN("GPSSpeed", 0.0d);
        String strQLLw0g2 = this.eszJ2B0a.qLLw0g("GPSSpeedRef");
        if (strQLLw0g2 == null) {
            strQLLw0g2 = "K";
        }
        long jEImdmIyv = eImdmIyv(this.eszJ2B0a.qLLw0g("GPSDateStamp"), this.eszJ2B0a.qLLw0g("GPSTimeStamp"));
        if (dArrRJCQt16 == null) {
            return null;
        }
        if (strQLLw0g == null) {
            strQLLw0g = eLbhX59K;
        }
        Location location = new Location(strQLLw0g);
        location.setLatitude(dArrRJCQt16[0]);
        location.setLongitude(dArrRJCQt16[1]);
        if (dZPJpxWz != 0.0d) {
            location.setAltitude(dZPJpxWz);
        }
        if (dQ1ORKN != 0.0d) {
            int iHashCode = strQLLw0g2.hashCode();
            if (iHashCode != 75) {
                if (iHashCode != 77) {
                    if (iHashCode == 78 && strQLLw0g2.equals("N")) {
                        b10 = 1;
                    } else {
                        b10 = -1;
                    }
                } else if (strQLLw0g2.equals("M")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
            } else if (strQLLw0g2.equals("K")) {
                b10 = 2;
            } else {
                b10 = -1;
            }
            if (b10 != 0) {
                dEszJ2B0a = b10 != 1 ? LNd998w.eszJ2B0a(dQ1ORKN).eszJ2B0a() : LNd998w.aXYSYCVY(dQ1ORKN).eszJ2B0a();
            } else {
                dEszJ2B0a = LNd998w.eLbhX59K(dQ1ORKN).eszJ2B0a();
            }
            location.setSpeed((float) dEszJ2B0a);
        }
        if (jEImdmIyv != -1) {
            location.setTime(jEImdmIyv);
        }
        return location;
    }

    public int rtsRj() {
        switch (jAM6dcNA()) {
            case 3:
            case 4:
                return 180;
            case 5:
                return 270;
            case 6:
            case 7:
                return 90;
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    public boolean sMxPLer() {
        int iJAM6dcNA = jAM6dcNA();
        return iJAM6dcNA == 4 || iJAM6dcNA == 5 || iJAM6dcNA == 7;
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", Integer.valueOf(n84TFkA9()), Integer.valueOf(mTWLV()), Integer.valueOf(rtsRj()), Boolean.valueOf(sMxPLer()), Boolean.valueOf(bsO5Vo()), rJCQt16(), Long.valueOf(oyaOvpOs()), yxejkub());
    }

    public void uTIfLNK0() {
        int i10;
        switch (jAM6dcNA()) {
            case 2:
                i10 = 3;
                break;
            case 3:
                i10 = 2;
                break;
            case 4:
                i10 = 1;
                break;
            case 5:
                i10 = 8;
                break;
            case 6:
                i10 = 7;
                break;
            case 7:
                i10 = 6;
                break;
            case 8:
                i10 = 5;
                break;
            default:
                i10 = 4;
                break;
        }
        this.eszJ2B0a.oFBLnx7("Orientation", String.valueOf(i10));
    }

    public String yxejkub() {
        return this.eszJ2B0a.qLLw0g("ImageDescription");
    }

    public static List uYRSwDm() {
        return Arrays.asList("ImageWidth", "ImageLength", "BitsPerSample", "Compression", "PhotometricInterpretation", "Orientation", "SamplesPerPixel", "PlanarConfiguration", "YCbCrSubSampling", "YCbCrPositioning", "XResolution", "YResolution", "ResolutionUnit", "StripOffsets", "RowsPerStrip", "StripByteCounts", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "TransferFunction", "WhitePoint", "PrimaryChromaticities", "YCbCrCoefficients", "ReferenceBlackWhite", "DateTime", "ImageDescription", "Make", "Model", "Software", "Artist", "Copyright", "ExifVersion", "FlashpixVersion", "ColorSpace", "Gamma", "PixelXDimension", "PixelYDimension", "ComponentsConfiguration", "CompressedBitsPerPixel", "MakerNote", "UserComment", COsHXoE.ukFuELnmJ, "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "SubjectArea", "FocalLength", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "SubjectLocation", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation", "DNGVersion", "DefaultCropSize", "ThumbnailImage", "PreviewImageStart", "PreviewImageLength", "AspectFrame", "SensorBottomBorder", "SensorLeftBorder", "SensorRightBorder", "SensorTopBorder", "ISO", "JpgFromRaw", "Xmp", "NewSubfileType", "SubfileType");
    }
}
