###### Class xyz.aethersx2.android.GameListEntry (xyz.aethersx2.android.GameListEntry)
.class public Lxyz/aethersx2/android/GameListEntry;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxyz/aethersx2/android/GameListEntry$a;,
        Lxyz/aethersx2/android/GameListEntry$b;,
        Lxyz/aethersx2/android/GameListEntry$c;
    }
.end annotation


# instance fields
.field public a:Lxyz/aethersx2/android/GameListEntry$b;

.field public b:Lxyz/aethersx2/android/GameListEntry$c;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public f:J

.field public g:Ljava/lang/String;

.field public h:I

.field public i:Lxyz/aethersx2/android/GameListEntry$a;

.field public j:Ljava/lang/String;


# direct methods
.method public constructor <init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;IILjava/lang/String;)V
    .registers 13

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {}, Lxyz/aethersx2/android/GameListEntry$b;->values()[Lxyz/aethersx2/android/GameListEntry$b;

    move-result-object v0

    aget-object p1, v0, p1

    iput-object p1, p0, Lxyz/aethersx2/android/GameListEntry;->a:Lxyz/aethersx2/android/GameListEntry$b;

    .line 3
    invoke-static {}, Lxyz/aethersx2/android/GameListEntry$c;->values()[Lxyz/aethersx2/android/GameListEntry$c;

    move-result-object p1

    aget-object p1, p1, p2

    iput-object p1, p0, Lxyz/aethersx2/android/GameListEntry;->b:Lxyz/aethersx2/android/GameListEntry$c;

    .line 4
    iput-object p3, p0, Lxyz/aethersx2/android/GameListEntry;->c:Ljava/lang/String;

    .line 5
    iput-object p4, p0, Lxyz/aethersx2/android/GameListEntry;->d:Ljava/lang/String;

    .line 6
    iput-object p5, p0, Lxyz/aethersx2/android/GameListEntry;->e:Ljava/lang/String;

    .line 7
    iput-wide p6, p0, Lxyz/aethersx2/android/GameListEntry;->f:J

    .line 8
    iput-object p8, p0, Lxyz/aethersx2/android/GameListEntry;->g:Ljava/lang/String;

    .line 9
    iput p9, p0, Lxyz/aethersx2/android/GameListEntry;->h:I

    .line 10
    invoke-static {}, Lxyz/aethersx2/android/GameListEntry$a;->values()[Lxyz/aethersx2/android/GameListEntry$a;

    move-result-object p1

    aget-object p1, p1, p10

    iput-object p1, p0, Lxyz/aethersx2/android/GameListEntry;->i:Lxyz/aethersx2/android/GameListEntry$a;

    .line 11
    iput-object p11, p0, Lxyz/aethersx2/android/GameListEntry;->j:Ljava/lang/String;

    return-void
.end method

.method public static containsIgnoreCase(Ljava/lang/String;Ljava/lang/String;)Z
    .registers 14

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v6

    const/4 v7, 0x1

    if-nez v6, :cond_8

    return v7

    :cond_8
    const/4 v8, 0x0

    .line 2
    invoke-virtual {p1, v8}, Ljava/lang/String;->charAt(I)C

    move-result v0

    invoke-static {v0}, Ljava/lang/Character;->toLowerCase(C)C

    move-result v9

    .line 3
    invoke-virtual {p1, v8}, Ljava/lang/String;->charAt(I)C

    move-result v0

    invoke-static {v0}, Ljava/lang/Character;->toUpperCase(C)C

    move-result v10

    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    sub-int/2addr v0, v6

    move v11, v0

    :goto_1f
    if-ltz v11, :cond_3a

    .line 5
    invoke-virtual {p0, v11}, Ljava/lang/String;->charAt(I)C

    move-result v0

    if-eq v0, v9, :cond_2a

    if-eq v0, v10, :cond_2a

    goto :goto_37

    :cond_2a
    const/4 v1, 0x1

    const/4 v4, 0x0

    move-object v0, p0

    move v2, v11

    move-object v3, p1

    move v5, v6

    .line 6
    invoke-virtual/range {v0 .. v5}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    move-result v0

    if-eqz v0, :cond_37

    return v7

    :cond_37
    :goto_37
    add-int/lit8 v11, v11, -0x1

    goto :goto_1f

    :cond_3a
    return v8
.end method

.method public static generateCover(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Bitmap;
    .registers 12

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    const/high16 v0, 0x7f0e0000

    invoke-static {p0, v0}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    move-result-object p0

    if-nez p0, :cond_e

    const/4 p0, 0x0

    return-object p0

    .line 2
    :cond_e
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object v2

    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    .line 3
    new-instance v1, Landroid/graphics/Canvas;

    invoke-direct {v1, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 4
    new-instance v4, Landroid/text/TextPaint;

    const/4 v2, 0x1

    invoke-direct {v4, v2}, Landroid/text/TextPaint;-><init>(I)V

    const/4 v2, 0x0

    .line 5
    invoke-virtual {v1, p0, v2, v2, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    const/16 p0, 0xff

    .line 6
    invoke-static {p0, p0, p0}, Landroid/graphics/Color;->rgb(III)I

    move-result p0

    invoke-virtual {v4, p0}, Landroid/text/TextPaint;->setColor(I)V

    const/high16 p0, 0x42960000    # 75.0f

    .line 7
    invoke-virtual {v4, p0}, Landroid/text/TextPaint;->setTextSize(F)V

    const p0, -0xbbbbbc

    const/high16 v3, 0x3f800000    # 1.0f

    .line 8
    invoke-virtual {v4, v3, v2, v3, p0}, Landroid/text/TextPaint;->setShadowLayer(FFFI)V

    .line 9
    sget-object p0, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    invoke-virtual {v4, p0}, Landroid/text/TextPaint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 10
    new-instance p0, Landroid/text/StaticLayout;

    .line 11
    invoke-virtual {v1}, Landroid/graphics/Canvas;->getWidth()I

    move-result v5

    sget-object v6, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    const/high16 v7, 0x3f800000    # 1.0f

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v2, p0

    move-object v3, p1

    invoke-direct/range {v2 .. v9}, Landroid/text/StaticLayout;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/Layout$Alignment;FFZ)V

    .line 12
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 13
    invoke-virtual {v1}, Landroid/graphics/Canvas;->getWidth()I

    move-result p1

    div-int/lit8 p1, p1, 0x2

    int-to-float p1, p1

    invoke-virtual {v1}, Landroid/graphics/Canvas;->getHeight()I

    move-result v2

    div-int/lit8 v2, v2, 0x2

    invoke-virtual {p0}, Landroid/text/StaticLayout;->getHeight()I

    move-result v3

    div-int/lit8 v3, v3, 0x2

    sub-int/2addr v2, v3

    int-to-float v2, v2

    invoke-virtual {v1, p1, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 14
    invoke-virtual {p0, v1}, Landroid/text/StaticLayout;->draw(Landroid/graphics/Canvas;)V

    .line 15
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    return-object v0
.end method


# virtual methods
.method public getCRC()I
    .registers 2

    .line 1
    iget v0, p0, Lxyz/aethersx2/android/GameListEntry;->h:I

    return v0
.end method

.method public getCompatibilityRating()Lxyz/aethersx2/android/GameListEntry$a;
    .registers 2

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/GameListEntry;->i:Lxyz/aethersx2/android/GameListEntry$a;

    return-object v0
.end method

.method public getCoverPath()Ljava/lang/String;
    .registers 2

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/GameListEntry;->j:Ljava/lang/String;

    return-object v0
.end method

.method public getIconForLauncher(Landroid/content/Context;)Landroid/graphics/drawable/Icon;
    .registers 3

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/GameListEntry;->j:Ljava/lang/String;

    if-eqz v0, :cond_17

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_17

    .line 2
    iget-object v0, p0, Lxyz/aethersx2/android/GameListEntry;->j:Ljava/lang/String;

    invoke-static {v0}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v0

    if-eqz v0, :cond_17

    .line 3
    invoke-static {v0}, Landroid/graphics/drawable/Icon;->createWithBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/drawable/Icon;

    move-result-object p1

    return-object p1

    .line 4
    :cond_17
    iget-object v0, p0, Lxyz/aethersx2/android/GameListEntry;->e:Ljava/lang/String;

    invoke-static {p1, v0}, Lxyz/aethersx2/android/GameListEntry;->generateCover(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v0

    if-eqz v0, :cond_29

    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Lxyz/aethersx2/android/GameListEntry;->getTypeDrawableId(Z)I

    move-result v0

    invoke-static {p1, v0}, Landroid/graphics/drawable/Icon;->createWithResource(Landroid/content/Context;I)Landroid/graphics/drawable/Icon;

    move-result-object p1

    return-object p1

    :cond_29
    const/4 p1, 0x0

    return-object p1
.end method

.method public getModifiedTime()Ljava/lang/String;
    .registers 2

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/GameListEntry;->g:Ljava/lang/String;

    return-object v0
.end method

.method public getPath()Ljava/lang/String;
    .registers 2

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/GameListEntry;->c:Ljava/lang/String;

    return-object v0
.end method

.method public getRegion()Lxyz/aethersx2/android/GameListEntry$b;
    .registers 2

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/GameListEntry;->a:Lxyz/aethersx2/android/GameListEntry$b;

    return-object v0
.end method

.method public getSaveStatePath(Landroid/content/Context;I)Ljava/lang/String;
    .registers 7

    const/4 v0, 0x3

    new-array v0, v0, [Ljava/lang/Object;

    .line 1
    iget-object v1, p0, Lxyz/aethersx2/android/GameListEntry;->d:Ljava/lang/String;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    iget v1, p0, Lxyz/aethersx2/android/GameListEntry;->h:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v3, 0x1

    aput-object v1, v0, v3

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    const/4 v1, 0x2

    aput-object p2, v0, v1

    const-string p2, "%s (%08X).%02d.p2s"

    invoke-static {p2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object p1

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    new-array v0, v1, [Ljava/lang/String;

    const-string v1, "sstates"

    aput-object v1, v0, v2

    aput-object p2, v0, v3

    invoke-static {p1, v0}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    move-result-object p1

    invoke-interface {p1}, Ljava/nio/file/Path;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public getSerial()Ljava/lang/String;
    .registers 2

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/GameListEntry;->d:Ljava/lang/String;

    return-object v0
.end method

.method public getSize()J
    .registers 3

    .line 1
    iget-wide v0, p0, Lxyz/aethersx2/android/GameListEntry;->f:J

    return-wide v0
.end method

.method public getTitle()Ljava/lang/String;
    .registers 2

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/GameListEntry;->e:Ljava/lang/String;

    return-object v0
.end method

.method public getType()Lxyz/aethersx2/android/GameListEntry$c;
    .registers 2

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/GameListEntry;->b:Lxyz/aethersx2/android/GameListEntry$c;

    return-object v0
.end method

.method public getTypeDrawableId(Z)I
    .registers 4

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/GameListEntry;->b:Lxyz/aethersx2/android/GameListEntry$c;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_19

    const/4 v1, 0x2

    if-eq v0, v1, :cond_15

    if-eqz p1, :cond_11

    const/high16 p1, 0x7f0e0000

    goto :goto_14

    :cond_11
    const p1, 0x7f0800ba

    :goto_14
    return p1

    :cond_15
    const p1, 0x7f08008b

    return p1

    :cond_19
    const p1, 0x7f0800b7

    return p1
.end method

.method public setCoverPath(Ljava/lang/String;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lxyz/aethersx2/android/GameListEntry;->j:Ljava/lang/String;

    return-void
.end method

.method public titleMatchesForSearch(Ljava/lang/String;)Z
    .registers 3

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/GameListEntry;->e:Ljava/lang/String;

    invoke-static {v0, p1}, Lxyz/aethersx2/android/GameListEntry;->containsIgnoreCase(Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method

###### Class xyz.aethersx2.android.GameListEntry.a (xyz.aethersx2.android.GameListEntry$a)
.class public final enum Lxyz/aethersx2/android/GameListEntry$a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/GameListEntry;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lxyz/aethersx2/android/GameListEntry$a;",
        ">;"
    }
.end annotation


# static fields
.field public static final synthetic d:[Lxyz/aethersx2/android/GameListEntry$a;


# direct methods
.method public static constructor <clinit>()V
    .registers 15

    .line 1
    new-instance v0, Lxyz/aethersx2/android/GameListEntry$a;

    const-string v1, "Unknown"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lxyz/aethersx2/android/GameListEntry$a;-><init>(Ljava/lang/String;I)V

    .line 2
    new-instance v1, Lxyz/aethersx2/android/GameListEntry$a;

    const-string v3, "Nothing"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lxyz/aethersx2/android/GameListEntry$a;-><init>(Ljava/lang/String;I)V

    .line 3
    new-instance v3, Lxyz/aethersx2/android/GameListEntry$a;

    const-string v5, "Intro"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lxyz/aethersx2/android/GameListEntry$a;-><init>(Ljava/lang/String;I)V

    .line 4
    new-instance v5, Lxyz/aethersx2/android/GameListEntry$a;

    const-string v7, "Menu"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8}, Lxyz/aethersx2/android/GameListEntry$a;-><init>(Ljava/lang/String;I)V

    .line 5
    new-instance v7, Lxyz/aethersx2/android/GameListEntry$a;

    const-string v9, "InGame"

    const/4 v10, 0x4

    invoke-direct {v7, v9, v10}, Lxyz/aethersx2/android/GameListEntry$a;-><init>(Ljava/lang/String;I)V

    .line 6
    new-instance v9, Lxyz/aethersx2/android/GameListEntry$a;

    const-string v11, "Playable"

    const/4 v12, 0x5

    invoke-direct {v9, v11, v12}, Lxyz/aethersx2/android/GameListEntry$a;-><init>(Ljava/lang/String;I)V

    .line 7
    new-instance v11, Lxyz/aethersx2/android/GameListEntry$a;

    const-string v13, "Perfect"

    const/4 v14, 0x6

    invoke-direct {v11, v13, v14}, Lxyz/aethersx2/android/GameListEntry$a;-><init>(Ljava/lang/String;I)V

    const/4 v13, 0x7

    new-array v13, v13, [Lxyz/aethersx2/android/GameListEntry$a;

    aput-object v0, v13, v2

    aput-object v1, v13, v4

    aput-object v3, v13, v6

    aput-object v5, v13, v8

    aput-object v7, v13, v10

    aput-object v9, v13, v12

    aput-object v11, v13, v14

    .line 8
    sput-object v13, Lxyz/aethersx2/android/GameListEntry$a;->d:[Lxyz/aethersx2/android/GameListEntry$a;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lxyz/aethersx2/android/GameListEntry$a;
    .registers 2

    .line 1
    const-class v0, Lxyz/aethersx2/android/GameListEntry$a;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lxyz/aethersx2/android/GameListEntry$a;

    return-object p0
.end method

.method public static values()[Lxyz/aethersx2/android/GameListEntry$a;
    .registers 1

    .line 1
    sget-object v0, Lxyz/aethersx2/android/GameListEntry$a;->d:[Lxyz/aethersx2/android/GameListEntry$a;

    invoke-virtual {v0}, [Lxyz/aethersx2/android/GameListEntry$a;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lxyz/aethersx2/android/GameListEntry$a;

    return-object v0
.end method

###### Class xyz.aethersx2.android.GameListEntry.b (xyz.aethersx2.android.GameListEntry$b)
.class public final enum Lxyz/aethersx2/android/GameListEntry$b;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/GameListEntry;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lxyz/aethersx2/android/GameListEntry$b;",
        ">;"
    }
.end annotation


# static fields
.field public static final synthetic d:[Lxyz/aethersx2/android/GameListEntry$b;


# direct methods
.method public static constructor <clinit>()V
    .registers 9

    .line 1
    new-instance v0, Lxyz/aethersx2/android/GameListEntry$b;

    const-string v1, "NTSC_UC"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lxyz/aethersx2/android/GameListEntry$b;-><init>(Ljava/lang/String;I)V

    .line 2
    new-instance v1, Lxyz/aethersx2/android/GameListEntry$b;

    const-string v3, "NTSC_J"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lxyz/aethersx2/android/GameListEntry$b;-><init>(Ljava/lang/String;I)V

    .line 3
    new-instance v3, Lxyz/aethersx2/android/GameListEntry$b;

    const-string v5, "PAL"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lxyz/aethersx2/android/GameListEntry$b;-><init>(Ljava/lang/String;I)V

    .line 4
    new-instance v5, Lxyz/aethersx2/android/GameListEntry$b;

    const-string v7, "Other"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8}, Lxyz/aethersx2/android/GameListEntry$b;-><init>(Ljava/lang/String;I)V

    const/4 v7, 0x4

    new-array v7, v7, [Lxyz/aethersx2/android/GameListEntry$b;

    aput-object v0, v7, v2

    aput-object v1, v7, v4

    aput-object v3, v7, v6

    aput-object v5, v7, v8

    .line 5
    sput-object v7, Lxyz/aethersx2/android/GameListEntry$b;->d:[Lxyz/aethersx2/android/GameListEntry$b;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lxyz/aethersx2/android/GameListEntry$b;
    .registers 2

    .line 1
    const-class v0, Lxyz/aethersx2/android/GameListEntry$b;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lxyz/aethersx2/android/GameListEntry$b;

    return-object p0
.end method

.method public static values()[Lxyz/aethersx2/android/GameListEntry$b;
    .registers 1

    .line 1
    sget-object v0, Lxyz/aethersx2/android/GameListEntry$b;->d:[Lxyz/aethersx2/android/GameListEntry$b;

    invoke-virtual {v0}, [Lxyz/aethersx2/android/GameListEntry$b;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lxyz/aethersx2/android/GameListEntry$b;

    return-object v0
.end method

###### Class xyz.aethersx2.android.GameListEntry.c (xyz.aethersx2.android.GameListEntry$c)
.class public final enum Lxyz/aethersx2/android/GameListEntry$c;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/GameListEntry;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lxyz/aethersx2/android/GameListEntry$c;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum d:Lxyz/aethersx2/android/GameListEntry$c;

.field public static final enum e:Lxyz/aethersx2/android/GameListEntry$c;

.field public static final enum f:Lxyz/aethersx2/android/GameListEntry$c;

.field public static final synthetic g:[Lxyz/aethersx2/android/GameListEntry$c;


# direct methods
.method public static constructor <clinit>()V
    .registers 7

    .line 1
    new-instance v0, Lxyz/aethersx2/android/GameListEntry$c;

    const-string v1, "Disc"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lxyz/aethersx2/android/GameListEntry$c;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lxyz/aethersx2/android/GameListEntry$c;->d:Lxyz/aethersx2/android/GameListEntry$c;

    .line 2
    new-instance v1, Lxyz/aethersx2/android/GameListEntry$c;

    const-string v3, "Executable"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lxyz/aethersx2/android/GameListEntry$c;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lxyz/aethersx2/android/GameListEntry$c;->e:Lxyz/aethersx2/android/GameListEntry$c;

    .line 3
    new-instance v3, Lxyz/aethersx2/android/GameListEntry$c;

    const-string v5, "Playlist"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lxyz/aethersx2/android/GameListEntry$c;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lxyz/aethersx2/android/GameListEntry$c;->f:Lxyz/aethersx2/android/GameListEntry$c;

    const/4 v5, 0x3

    new-array v5, v5, [Lxyz/aethersx2/android/GameListEntry$c;

    aput-object v0, v5, v2

    aput-object v1, v5, v4

    aput-object v3, v5, v6

    .line 4
    sput-object v5, Lxyz/aethersx2/android/GameListEntry$c;->g:[Lxyz/aethersx2/android/GameListEntry$c;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lxyz/aethersx2/android/GameListEntry$c;
    .registers 2

    .line 1
    const-class v0, Lxyz/aethersx2/android/GameListEntry$c;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lxyz/aethersx2/android/GameListEntry$c;

    return-object p0
.end method

.method public static values()[Lxyz/aethersx2/android/GameListEntry$c;
    .registers 1

    .line 1
    sget-object v0, Lxyz/aethersx2/android/GameListEntry$c;->g:[Lxyz/aethersx2/android/GameListEntry$c;

    invoke-virtual {v0}, [Lxyz/aethersx2/android/GameListEntry$c;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lxyz/aethersx2/android/GameListEntry$c;

    return-object v0
.end method
