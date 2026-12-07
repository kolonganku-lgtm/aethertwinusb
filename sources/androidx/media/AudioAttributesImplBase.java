package androidx.media;

import java.util.Arrays;
import xyz.aethersx2.android.FileHelper;
import xyz.aethersx2.android.MemoryCardInfo;

/* JADX INFO: loaded from: classes.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1629a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1630b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1631c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1632d = -1;

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f1630b != audioAttributesImplBase.f1630b) {
            return false;
        }
        int i3 = this.f1631c;
        int i4 = audioAttributesImplBase.f1631c;
        int i5 = audioAttributesImplBase.f1632d;
        int i6 = 4;
        if (i5 == -1) {
            int i7 = audioAttributesImplBase.f1629a;
            int i8 = AudioAttributesCompat.f1625b;
            if ((i4 & 1) != 1) {
                if ((i4 & 4) != 4) {
                    switch (i7) {
                        case 2:
                            i6 = 0;
                            break;
                        case 3:
                            i6 = 8;
                            break;
                        case 4:
                            break;
                        case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                        case 7:
                        case FileHelper.FILESYSTEM_FIND_FOLDERS /* 8 */:
                        case 9:
                        case 10:
                            i6 = 5;
                            break;
                        case 6:
                            i6 = 2;
                            break;
                        case 11:
                            i6 = 10;
                            break;
                        case 12:
                        default:
                            i6 = 3;
                            break;
                        case 13:
                            i6 = 1;
                            break;
                    }
                } else {
                    i6 = 6;
                }
            } else {
                i6 = 7;
            }
        } else {
            i6 = i5;
        }
        if (i6 == 6) {
            i4 |= 4;
        } else if (i6 == 7) {
            i4 |= 1;
        }
        return i3 == (i4 & 273) && this.f1629a == audioAttributesImplBase.f1629a && this.f1632d == i5;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1630b), Integer.valueOf(this.f1631c), Integer.valueOf(this.f1629a), Integer.valueOf(this.f1632d)});
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f1632d != -1) {
            sb.append(" stream=");
            sb.append(this.f1632d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        int i3 = this.f1629a;
        int i4 = AudioAttributesCompat.f1625b;
        switch (i3) {
            case 0:
                str = "USAGE_UNKNOWN";
                break;
            case 1:
                str = "USAGE_MEDIA";
                break;
            case 2:
                str = "USAGE_VOICE_COMMUNICATION";
                break;
            case 3:
                str = "USAGE_VOICE_COMMUNICATION_SIGNALLING";
                break;
            case 4:
                str = "USAGE_ALARM";
                break;
            case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                str = "USAGE_NOTIFICATION";
                break;
            case 6:
                str = "USAGE_NOTIFICATION_RINGTONE";
                break;
            case 7:
                str = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
                break;
            case FileHelper.FILESYSTEM_FIND_FOLDERS /* 8 */:
                str = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
                break;
            case 9:
                str = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            case 10:
                str = "USAGE_NOTIFICATION_EVENT";
                break;
            case 11:
                str = "USAGE_ASSISTANCE_ACCESSIBILITY";
                break;
            case 12:
                str = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
                break;
            case 13:
                str = "USAGE_ASSISTANCE_SONIFICATION";
                break;
            case 14:
                str = "USAGE_GAME";
                break;
            case 15:
            default:
                str = "unknown usage " + i3;
                break;
            case FileHelper.FILESYSTEM_FIND_FILES /* 16 */:
                str = "USAGE_ASSISTANT";
                break;
        }
        sb.append(str);
        sb.append(" content=");
        sb.append(this.f1630b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f1631c).toUpperCase());
        return sb.toString();
    }
}
