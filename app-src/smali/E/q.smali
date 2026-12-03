.class public final LE/q;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Landroid/media/MediaCodecInfo$CodecCapabilities;

.field public final e:Z

.field public final f:Z

.field public final g:Z

.field public final h:Z

.field public final i:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;ZZZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, LE/q;->a:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p2, p0, LE/q;->b:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p3, p0, LE/q;->c:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p4, p0, LE/q;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 14
    .line 15
    iput-boolean p5, p0, LE/q;->g:Z

    .line 16
    .line 17
    iput-boolean p6, p0, LE/q;->e:Z

    .line 18
    .line 19
    iput-boolean p7, p0, LE/q;->f:Z

    .line 20
    .line 21
    iput-boolean p8, p0, LE/q;->h:Z

    .line 22
    .line 23
    invoke-static {p2}, Lo/C;->l(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iput-boolean p1, p0, LE/q;->i:Z

    .line 28
    .line 29
    return-void
.end method

.method public static a(Landroid/media/MediaCodecInfo$VideoCapabilities;IID)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/media/MediaCodecInfo$VideoCapabilities;->getWidthAlignment()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/media/MediaCodecInfo$VideoCapabilities;->getHeightAlignment()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    new-instance v2, Landroid/graphics/Point;

    .line 10
    .line 11
    invoke-static {p1, v0}, Lr/w;->f(II)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    mul-int/2addr p1, v0

    .line 16
    invoke-static {p2, v1}, Lr/w;->f(II)I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    mul-int/2addr p2, v1

    .line 21
    invoke-direct {v2, p1, p2}, Landroid/graphics/Point;-><init>(II)V

    .line 22
    .line 23
    .line 24
    iget p1, v2, Landroid/graphics/Point;->x:I

    .line 25
    .line 26
    iget p2, v2, Landroid/graphics/Point;->y:I

    .line 27
    .line 28
    const-wide/high16 v0, -0x4010000000000000L    # -1.0

    .line 29
    .line 30
    cmpl-double v0, p3, v0

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 35
    .line 36
    cmpg-double v0, p3, v0

    .line 37
    .line 38
    if-gez v0, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-static {p3, p4}, Ljava/lang/Math;->floor(D)D

    .line 42
    .line 43
    .line 44
    move-result-wide p3

    .line 45
    invoke-virtual {p0, p1, p2, p3, p4}, Landroid/media/MediaCodecInfo$VideoCapabilities;->areSizeAndRateSupported(IID)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    return p0

    .line 50
    :cond_1
    :goto_0
    invoke-virtual {p0, p1, p2}, Landroid/media/MediaCodecInfo$VideoCapabilities;->isSizeSupported(II)Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    return p0
.end method

.method public static h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;ZZ)LE/q;
    .locals 9

    .line 1
    new-instance v0, LE/q;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz p3, :cond_2

    .line 6
    .line 7
    const-string v3, "adaptive-playback"

    .line 8
    .line 9
    invoke-virtual {p3, v3}, Landroid/media/MediaCodecInfo$CodecCapabilities;->isFeatureSupported(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_2

    .line 14
    .line 15
    sget v3, Lr/w;->a:I

    .line 16
    .line 17
    const/16 v4, 0x16

    .line 18
    .line 19
    if-gt v3, v4, :cond_1

    .line 20
    .line 21
    sget-object v3, Lr/w;->d:Ljava/lang/String;

    .line 22
    .line 23
    const-string v4, "ODROID-XU3"

    .line 24
    .line 25
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-nez v4, :cond_0

    .line 30
    .line 31
    const-string v4, "Nexus 10"

    .line 32
    .line 33
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_1

    .line 38
    .line 39
    :cond_0
    const-string v3, "OMX.Exynos.AVC.Decoder"

    .line 40
    .line 41
    invoke-virtual {v3, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-nez v3, :cond_2

    .line 46
    .line 47
    const-string v3, "OMX.Exynos.AVC.Decoder.secure"

    .line 48
    .line 49
    invoke-virtual {v3, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    move v6, v2

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    :goto_0
    move v6, v1

    .line 59
    :goto_1
    if-eqz p3, :cond_3

    .line 60
    .line 61
    const-string v3, "tunneled-playback"

    .line 62
    .line 63
    invoke-virtual {p3, v3}, Landroid/media/MediaCodecInfo$CodecCapabilities;->isFeatureSupported(Ljava/lang/String;)Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    :cond_3
    if-nez p5, :cond_5

    .line 68
    .line 69
    if-eqz p3, :cond_4

    .line 70
    .line 71
    const-string p5, "secure-playback"

    .line 72
    .line 73
    invoke-virtual {p3, p5}, Landroid/media/MediaCodecInfo$CodecCapabilities;->isFeatureSupported(Ljava/lang/String;)Z

    .line 74
    .line 75
    .line 76
    move-result p5

    .line 77
    if-eqz p5, :cond_4

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_4
    move v7, v1

    .line 81
    goto :goto_3

    .line 82
    :cond_5
    :goto_2
    move v7, v2

    .line 83
    :goto_3
    sget p5, Lr/w;->a:I

    .line 84
    .line 85
    const/16 v3, 0x23

    .line 86
    .line 87
    if-lt p5, v3, :cond_6

    .line 88
    .line 89
    if-eqz p3, :cond_6

    .line 90
    .line 91
    const-string p5, "detached-surface"

    .line 92
    .line 93
    invoke-virtual {p3, p5}, Landroid/media/MediaCodecInfo$CodecCapabilities;->isFeatureSupported(Ljava/lang/String;)Z

    .line 94
    .line 95
    .line 96
    move-result p5

    .line 97
    if-eqz p5, :cond_6

    .line 98
    .line 99
    move v8, v2

    .line 100
    move-object v1, p0

    .line 101
    move-object v3, p2

    .line 102
    move-object v4, p3

    .line 103
    move v5, p4

    .line 104
    move-object v2, p1

    .line 105
    goto :goto_4

    .line 106
    :cond_6
    move v8, v1

    .line 107
    move-object v2, p1

    .line 108
    move-object v3, p2

    .line 109
    move-object v4, p3

    .line 110
    move v5, p4

    .line 111
    move-object v1, p0

    .line 112
    :goto_4
    invoke-direct/range {v0 .. v8}, LE/q;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;ZZZZ)V

    .line 113
    .line 114
    .line 115
    return-object v0
.end method


# virtual methods
.method public final b(Lo/n;Lo/n;)Lv/h;
    .locals 8

    .line 1
    iget-object v0, p1, Lo/n;->n:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p1, Lo/n;->B:Lo/f;

    .line 4
    .line 5
    iget-object v2, p2, Lo/n;->n:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p2, Lo/n;->B:Lo/f;

    .line 8
    .line 9
    sget v4, Lr/w;->a:I

    .line 10
    .line 11
    invoke-static {v0, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/16 v0, 0x8

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    iget-boolean v2, p0, LE/q;->i:Z

    .line 22
    .line 23
    if-eqz v2, :cond_a

    .line 24
    .line 25
    iget v2, p1, Lo/n;->x:I

    .line 26
    .line 27
    iget v4, p2, Lo/n;->x:I

    .line 28
    .line 29
    if-eq v2, v4, :cond_1

    .line 30
    .line 31
    or-int/lit16 v0, v0, 0x400

    .line 32
    .line 33
    :cond_1
    iget-boolean v2, p0, LE/q;->e:Z

    .line 34
    .line 35
    if-nez v2, :cond_3

    .line 36
    .line 37
    iget v2, p1, Lo/n;->u:I

    .line 38
    .line 39
    iget v4, p2, Lo/n;->u:I

    .line 40
    .line 41
    if-ne v2, v4, :cond_2

    .line 42
    .line 43
    iget v2, p1, Lo/n;->v:I

    .line 44
    .line 45
    iget v4, p2, Lo/n;->v:I

    .line 46
    .line 47
    if-eq v2, v4, :cond_3

    .line 48
    .line 49
    :cond_2
    or-int/lit16 v0, v0, 0x200

    .line 50
    .line 51
    :cond_3
    invoke-static {v1}, Lo/f;->e(Lo/f;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_4

    .line 56
    .line 57
    invoke-static {v3}, Lo/f;->e(Lo/f;)Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-nez v2, :cond_5

    .line 62
    .line 63
    :cond_4
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-nez v1, :cond_5

    .line 68
    .line 69
    or-int/lit16 v0, v0, 0x800

    .line 70
    .line 71
    :cond_5
    sget-object v1, Lr/w;->d:Ljava/lang/String;

    .line 72
    .line 73
    const-string v2, "SM-T230"

    .line 74
    .line 75
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_6

    .line 80
    .line 81
    const-string v1, "OMX.MARVELL.VIDEO.HW.CODA7542DECODER"

    .line 82
    .line 83
    iget-object v2, p0, LE/q;->a:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-eqz v1, :cond_6

    .line 90
    .line 91
    invoke-virtual {p1, p2}, Lo/n;->b(Lo/n;)Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-nez v1, :cond_6

    .line 96
    .line 97
    or-int/lit8 v0, v0, 0x2

    .line 98
    .line 99
    :cond_6
    if-nez v0, :cond_8

    .line 100
    .line 101
    new-instance v1, Lv/h;

    .line 102
    .line 103
    invoke-virtual {p1, p2}, Lo/n;->b(Lo/n;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_7

    .line 108
    .line 109
    const/4 v0, 0x3

    .line 110
    :goto_1
    move v5, v0

    .line 111
    goto :goto_2

    .line 112
    :cond_7
    const/4 v0, 0x2

    .line 113
    goto :goto_1

    .line 114
    :goto_2
    const/4 v6, 0x0

    .line 115
    iget-object v2, p0, LE/q;->a:Ljava/lang/String;

    .line 116
    .line 117
    move-object v3, p1

    .line 118
    move-object v4, p2

    .line 119
    invoke-direct/range {v1 .. v6}, Lv/h;-><init>(Ljava/lang/String;Lo/n;Lo/n;II)V

    .line 120
    .line 121
    .line 122
    return-object v1

    .line 123
    :cond_8
    move-object v4, p1

    .line 124
    move-object v5, p2

    .line 125
    :cond_9
    move v7, v0

    .line 126
    goto/16 :goto_3

    .line 127
    .line 128
    :cond_a
    move-object v4, p1

    .line 129
    move-object v5, p2

    .line 130
    iget p1, v4, Lo/n;->C:I

    .line 131
    .line 132
    iget p2, v5, Lo/n;->C:I

    .line 133
    .line 134
    if-eq p1, p2, :cond_b

    .line 135
    .line 136
    or-int/lit16 v0, v0, 0x1000

    .line 137
    .line 138
    :cond_b
    iget p1, v4, Lo/n;->D:I

    .line 139
    .line 140
    iget p2, v5, Lo/n;->D:I

    .line 141
    .line 142
    if-eq p1, p2, :cond_c

    .line 143
    .line 144
    or-int/lit16 v0, v0, 0x2000

    .line 145
    .line 146
    :cond_c
    iget p1, v4, Lo/n;->E:I

    .line 147
    .line 148
    iget p2, v5, Lo/n;->E:I

    .line 149
    .line 150
    if-eq p1, p2, :cond_d

    .line 151
    .line 152
    or-int/lit16 v0, v0, 0x4000

    .line 153
    .line 154
    :cond_d
    iget-object p1, p0, LE/q;->b:Ljava/lang/String;

    .line 155
    .line 156
    if-nez v0, :cond_e

    .line 157
    .line 158
    const-string p2, "audio/mp4a-latm"

    .line 159
    .line 160
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result p2

    .line 164
    if-eqz p2, :cond_e

    .line 165
    .line 166
    invoke-static {v4}, LE/D;->d(Lo/n;)Landroid/util/Pair;

    .line 167
    .line 168
    .line 169
    move-result-object p2

    .line 170
    invoke-static {v5}, LE/D;->d(Lo/n;)Landroid/util/Pair;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    if-eqz p2, :cond_e

    .line 175
    .line 176
    if-eqz v1, :cond_e

    .line 177
    .line 178
    iget-object p2, p2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 179
    .line 180
    check-cast p2, Ljava/lang/Integer;

    .line 181
    .line 182
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 183
    .line 184
    .line 185
    move-result p2

    .line 186
    iget-object v1, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 187
    .line 188
    check-cast v1, Ljava/lang/Integer;

    .line 189
    .line 190
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    const/16 v2, 0x2a

    .line 195
    .line 196
    if-ne p2, v2, :cond_e

    .line 197
    .line 198
    if-ne v1, v2, :cond_e

    .line 199
    .line 200
    new-instance v2, Lv/h;

    .line 201
    .line 202
    const/4 v6, 0x3

    .line 203
    const/4 v7, 0x0

    .line 204
    iget-object v3, p0, LE/q;->a:Ljava/lang/String;

    .line 205
    .line 206
    invoke-direct/range {v2 .. v7}, Lv/h;-><init>(Ljava/lang/String;Lo/n;Lo/n;II)V

    .line 207
    .line 208
    .line 209
    return-object v2

    .line 210
    :cond_e
    invoke-virtual {v4, v5}, Lo/n;->b(Lo/n;)Z

    .line 211
    .line 212
    .line 213
    move-result p2

    .line 214
    if-nez p2, :cond_f

    .line 215
    .line 216
    or-int/lit8 v0, v0, 0x20

    .line 217
    .line 218
    :cond_f
    const-string p2, "audio/opus"

    .line 219
    .line 220
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result p1

    .line 224
    if-eqz p1, :cond_10

    .line 225
    .line 226
    or-int/lit8 p1, v0, 0x2

    .line 227
    .line 228
    move v0, p1

    .line 229
    :cond_10
    if-nez v0, :cond_9

    .line 230
    .line 231
    new-instance v2, Lv/h;

    .line 232
    .line 233
    const/4 v6, 0x1

    .line 234
    const/4 v7, 0x0

    .line 235
    iget-object v3, p0, LE/q;->a:Ljava/lang/String;

    .line 236
    .line 237
    invoke-direct/range {v2 .. v7}, Lv/h;-><init>(Ljava/lang/String;Lo/n;Lo/n;II)V

    .line 238
    .line 239
    .line 240
    return-object v2

    .line 241
    :goto_3
    new-instance v2, Lv/h;

    .line 242
    .line 243
    iget-object v3, p0, LE/q;->a:Ljava/lang/String;

    .line 244
    .line 245
    const/4 v6, 0x0

    .line 246
    invoke-direct/range {v2 .. v7}, Lv/h;-><init>(Ljava/lang/String;Lo/n;Lo/n;II)V

    .line 247
    .line 248
    .line 249
    return-object v2
.end method

.method public final c(Lo/n;Z)Z
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-static {v1}, LE/D;->d(Lo/n;)Landroid/util/Pair;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v3, v1, Lo/n;->n:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v4, 0x4

    .line 12
    iget-object v5, v0, LE/q;->c:Ljava/lang/String;

    .line 13
    .line 14
    const-string v6, "video/hevc"

    .line 15
    .line 16
    if-eqz v3, :cond_9

    .line 17
    .line 18
    const-string v9, "video/mv-hevc"

    .line 19
    .line 20
    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v10

    .line 24
    if-eqz v10, :cond_9

    .line 25
    .line 26
    invoke-static {v5}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v10

    .line 30
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v9

    .line 34
    if-eqz v9, :cond_1

    .line 35
    .line 36
    :cond_0
    :goto_0
    const/16 v17, 0x1

    .line 37
    .line 38
    goto/16 :goto_f

    .line 39
    .line 40
    :cond_1
    invoke-virtual {v10, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v9

    .line 44
    if-eqz v9, :cond_9

    .line 45
    .line 46
    iget-object v2, v1, Lo/n;->q:Ljava/util/List;

    .line 47
    .line 48
    const/4 v9, 0x0

    .line 49
    :goto_1
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    move-result v10

    .line 53
    if-ge v9, v10, :cond_7

    .line 54
    .line 55
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v10

    .line 59
    check-cast v10, [B

    .line 60
    .line 61
    array-length v12, v10

    .line 62
    const/4 v13, 0x3

    .line 63
    if-le v12, v13, :cond_6

    .line 64
    .line 65
    new-array v14, v13, [Z

    .line 66
    .line 67
    invoke-static {}, LS0/I;->i()LS0/F;

    .line 68
    .line 69
    .line 70
    move-result-object v15

    .line 71
    const/4 v7, 0x0

    .line 72
    :goto_2
    array-length v8, v10

    .line 73
    if-ge v7, v8, :cond_3

    .line 74
    .line 75
    array-length v8, v10

    .line 76
    invoke-static {v10, v7, v8, v14}, Ls/o;->b([BII[Z)I

    .line 77
    .line 78
    .line 79
    move-result v7

    .line 80
    array-length v8, v10

    .line 81
    if-eq v7, v8, :cond_2

    .line 82
    .line 83
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    .line 85
    .line 86
    move-result-object v8

    .line 87
    invoke-virtual {v15, v8}, LS0/C;->a(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    :cond_2
    add-int/lit8 v7, v7, 0x3

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_3
    invoke-virtual {v15}, LS0/F;->f()LS0/Z;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    const/4 v8, 0x0

    .line 98
    :goto_3
    iget v14, v7, LS0/Z;->m:I

    .line 99
    .line 100
    if-ge v8, v14, :cond_6

    .line 101
    .line 102
    invoke-virtual {v7, v8}, LS0/Z;->get(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v14

    .line 106
    check-cast v14, Ljava/lang/Integer;

    .line 107
    .line 108
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    .line 109
    .line 110
    .line 111
    move-result v14

    .line 112
    add-int/2addr v14, v13

    .line 113
    if-ge v14, v12, :cond_5

    .line 114
    .line 115
    new-instance v14, LT/K;

    .line 116
    .line 117
    invoke-virtual {v7, v8}, LS0/Z;->get(I)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v15

    .line 121
    check-cast v15, Ljava/lang/Integer;

    .line 122
    .line 123
    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    .line 124
    .line 125
    .line 126
    move-result v15

    .line 127
    add-int/2addr v15, v13

    .line 128
    invoke-direct {v14, v10, v15, v12}, LT/K;-><init>([BII)V

    .line 129
    .line 130
    .line 131
    invoke-static {v14}, Ls/o;->d(LT/K;)Lio/flutter/plugin/editing/l;

    .line 132
    .line 133
    .line 134
    move-result-object v15

    .line 135
    iget v11, v15, Lio/flutter/plugin/editing/l;->a:I

    .line 136
    .line 137
    const/16 v13, 0x21

    .line 138
    .line 139
    if-ne v11, v13, :cond_4

    .line 140
    .line 141
    iget v11, v15, Lio/flutter/plugin/editing/l;->b:I

    .line 142
    .line 143
    if-nez v11, :cond_4

    .line 144
    .line 145
    invoke-virtual {v14, v4}, LT/K;->t(I)V

    .line 146
    .line 147
    .line 148
    const/4 v11, 0x3

    .line 149
    invoke-virtual {v14, v11}, LT/K;->i(I)I

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    invoke-virtual {v14}, LT/K;->s()V

    .line 154
    .line 155
    .line 156
    const/4 v7, 0x1

    .line 157
    const/4 v13, 0x0

    .line 158
    invoke-static {v14, v7, v2, v13}, Ls/o;->e(LT/K;ZILs/h;)Ls/h;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    iget v7, v2, Ls/h;->a:I

    .line 163
    .line 164
    iget-boolean v8, v2, Ls/h;->b:Z

    .line 165
    .line 166
    iget v9, v2, Ls/h;->c:I

    .line 167
    .line 168
    iget v10, v2, Ls/h;->d:I

    .line 169
    .line 170
    iget-object v11, v2, Ls/h;->e:[I

    .line 171
    .line 172
    iget v2, v2, Ls/h;->f:I

    .line 173
    .line 174
    move/from16 v23, v2

    .line 175
    .line 176
    move/from16 v18, v7

    .line 177
    .line 178
    move/from16 v19, v8

    .line 179
    .line 180
    move/from16 v20, v9

    .line 181
    .line 182
    move/from16 v21, v10

    .line 183
    .line 184
    move-object/from16 v22, v11

    .line 185
    .line 186
    invoke-static/range {v18 .. v23}, Lr/a;->b(IZII[II)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    goto :goto_6

    .line 191
    :cond_4
    const/4 v11, 0x3

    .line 192
    :goto_4
    const/4 v13, 0x0

    .line 193
    goto :goto_5

    .line 194
    :cond_5
    move v11, v13

    .line 195
    goto :goto_4

    .line 196
    :goto_5
    add-int/lit8 v8, v8, 0x1

    .line 197
    .line 198
    move v13, v11

    .line 199
    goto :goto_3

    .line 200
    :cond_6
    add-int/lit8 v9, v9, 0x1

    .line 201
    .line 202
    goto/16 :goto_1

    .line 203
    .line 204
    :cond_7
    const/4 v13, 0x0

    .line 205
    move-object v2, v13

    .line 206
    :goto_6
    if-nez v2, :cond_8

    .line 207
    .line 208
    move-object v2, v13

    .line 209
    goto :goto_7

    .line 210
    :cond_8
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v7

    .line 214
    sget v8, Lr/w;->a:I

    .line 215
    .line 216
    const/4 v8, -0x1

    .line 217
    const-string v9, "\\."

    .line 218
    .line 219
    invoke-virtual {v7, v9, v8}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v7

    .line 223
    iget-object v8, v1, Lo/n;->B:Lo/f;

    .line 224
    .line 225
    invoke-static {v2, v7, v8}, Lr/a;->c(Ljava/lang/String;[Ljava/lang/String;Lo/f;)Landroid/util/Pair;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    :cond_9
    :goto_7
    if-nez v2, :cond_a

    .line 230
    .line 231
    goto/16 :goto_0

    .line 232
    .line 233
    :cond_a
    iget-object v7, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 234
    .line 235
    check-cast v7, Ljava/lang/Integer;

    .line 236
    .line 237
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 238
    .line 239
    .line 240
    move-result v7

    .line 241
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 242
    .line 243
    check-cast v2, Ljava/lang/Integer;

    .line 244
    .line 245
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 246
    .line 247
    .line 248
    move-result v2

    .line 249
    const-string v8, "video/dolby-vision"

    .line 250
    .line 251
    invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v3

    .line 255
    const/16 v8, 0x8

    .line 256
    .line 257
    const/4 v9, 0x2

    .line 258
    iget-object v10, v0, LE/q;->b:Ljava/lang/String;

    .line 259
    .line 260
    if-eqz v3, :cond_c

    .line 261
    .line 262
    const-string v3, "video/avc"

    .line 263
    .line 264
    invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    move-result v3

    .line 268
    if-eqz v3, :cond_b

    .line 269
    .line 270
    move v7, v8

    .line 271
    :goto_8
    const/4 v2, 0x0

    .line 272
    goto :goto_9

    .line 273
    :cond_b
    invoke-virtual {v6, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v3

    .line 277
    if-eqz v3, :cond_c

    .line 278
    .line 279
    move v7, v9

    .line 280
    goto :goto_8

    .line 281
    :cond_c
    :goto_9
    iget-boolean v3, v0, LE/q;->i:Z

    .line 282
    .line 283
    if-nez v3, :cond_d

    .line 284
    .line 285
    const/16 v3, 0x2a

    .line 286
    .line 287
    if-eq v7, v3, :cond_d

    .line 288
    .line 289
    goto/16 :goto_0

    .line 290
    .line 291
    :cond_d
    iget-object v3, v0, LE/q;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 292
    .line 293
    if-eqz v3, :cond_e

    .line 294
    .line 295
    iget-object v11, v3, Landroid/media/MediaCodecInfo$CodecCapabilities;->profileLevels:[Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 296
    .line 297
    if-nez v11, :cond_f

    .line 298
    .line 299
    :cond_e
    const/4 v11, 0x0

    .line 300
    new-array v12, v11, [Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 301
    .line 302
    move-object v11, v12

    .line 303
    :cond_f
    sget v12, Lr/w;->a:I

    .line 304
    .line 305
    const/16 v13, 0x17

    .line 306
    .line 307
    if-gt v12, v13, :cond_1b

    .line 308
    .line 309
    const-string v12, "video/x-vnd.on2.vp9"

    .line 310
    .line 311
    invoke-virtual {v12, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    move-result v12

    .line 315
    if-eqz v12, :cond_1b

    .line 316
    .line 317
    array-length v12, v11

    .line 318
    if-nez v12, :cond_1b

    .line 319
    .line 320
    if-eqz v3, :cond_10

    .line 321
    .line 322
    invoke-virtual {v3}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getVideoCapabilities()Landroid/media/MediaCodecInfo$VideoCapabilities;

    .line 323
    .line 324
    .line 325
    move-result-object v3

    .line 326
    if-eqz v3, :cond_10

    .line 327
    .line 328
    invoke-virtual {v3}, Landroid/media/MediaCodecInfo$VideoCapabilities;->getBitrateRange()Landroid/util/Range;

    .line 329
    .line 330
    .line 331
    move-result-object v3

    .line 332
    invoke-virtual {v3}, Landroid/util/Range;->getUpper()Ljava/lang/Comparable;

    .line 333
    .line 334
    .line 335
    move-result-object v3

    .line 336
    check-cast v3, Ljava/lang/Integer;

    .line 337
    .line 338
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 339
    .line 340
    .line 341
    move-result v11

    .line 342
    goto :goto_a

    .line 343
    :cond_10
    const/4 v11, 0x0

    .line 344
    :goto_a
    const v3, 0xaba9500

    .line 345
    .line 346
    .line 347
    if-lt v11, v3, :cond_11

    .line 348
    .line 349
    const/16 v4, 0x400

    .line 350
    .line 351
    goto :goto_b

    .line 352
    :cond_11
    const v3, 0x7270e00

    .line 353
    .line 354
    .line 355
    if-lt v11, v3, :cond_12

    .line 356
    .line 357
    const/16 v4, 0x200

    .line 358
    .line 359
    goto :goto_b

    .line 360
    :cond_12
    const v3, 0x3938700

    .line 361
    .line 362
    .line 363
    if-lt v11, v3, :cond_13

    .line 364
    .line 365
    const/16 v4, 0x100

    .line 366
    .line 367
    goto :goto_b

    .line 368
    :cond_13
    const v3, 0x1c9c380

    .line 369
    .line 370
    .line 371
    if-lt v11, v3, :cond_14

    .line 372
    .line 373
    const/16 v4, 0x80

    .line 374
    .line 375
    goto :goto_b

    .line 376
    :cond_14
    const v3, 0x112a880

    .line 377
    .line 378
    .line 379
    if-lt v11, v3, :cond_15

    .line 380
    .line 381
    const/16 v4, 0x40

    .line 382
    .line 383
    goto :goto_b

    .line 384
    :cond_15
    const v3, 0xb71b00

    .line 385
    .line 386
    .line 387
    if-lt v11, v3, :cond_16

    .line 388
    .line 389
    const/16 v4, 0x20

    .line 390
    .line 391
    goto :goto_b

    .line 392
    :cond_16
    const v3, 0x6ddd00

    .line 393
    .line 394
    .line 395
    if-lt v11, v3, :cond_17

    .line 396
    .line 397
    const/16 v4, 0x10

    .line 398
    .line 399
    goto :goto_b

    .line 400
    :cond_17
    const v3, 0x36ee80

    .line 401
    .line 402
    .line 403
    if-lt v11, v3, :cond_18

    .line 404
    .line 405
    move v4, v8

    .line 406
    goto :goto_b

    .line 407
    :cond_18
    const v3, 0x1b7740

    .line 408
    .line 409
    .line 410
    if-lt v11, v3, :cond_19

    .line 411
    .line 412
    goto :goto_b

    .line 413
    :cond_19
    const v3, 0xc3500

    .line 414
    .line 415
    .line 416
    if-lt v11, v3, :cond_1a

    .line 417
    .line 418
    move v4, v9

    .line 419
    goto :goto_b

    .line 420
    :cond_1a
    const/4 v4, 0x1

    .line 421
    :goto_b
    new-instance v3, Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 422
    .line 423
    invoke-direct {v3}, Landroid/media/MediaCodecInfo$CodecProfileLevel;-><init>()V

    .line 424
    .line 425
    .line 426
    const/4 v8, 0x1

    .line 427
    iput v8, v3, Landroid/media/MediaCodecInfo$CodecProfileLevel;->profile:I

    .line 428
    .line 429
    iput v4, v3, Landroid/media/MediaCodecInfo$CodecProfileLevel;->level:I

    .line 430
    .line 431
    filled-new-array {v3}, [Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 432
    .line 433
    .line 434
    move-result-object v11

    .line 435
    :cond_1b
    array-length v3, v11

    .line 436
    const/4 v4, 0x0

    .line 437
    :goto_c
    if-ge v4, v3, :cond_1e

    .line 438
    .line 439
    aget-object v8, v11, v4

    .line 440
    .line 441
    iget v12, v8, Landroid/media/MediaCodecInfo$CodecProfileLevel;->profile:I

    .line 442
    .line 443
    if-ne v12, v7, :cond_1c

    .line 444
    .line 445
    iget v8, v8, Landroid/media/MediaCodecInfo$CodecProfileLevel;->level:I

    .line 446
    .line 447
    if-ge v8, v2, :cond_1d

    .line 448
    .line 449
    if-nez p2, :cond_1c

    .line 450
    .line 451
    goto :goto_e

    .line 452
    :cond_1c
    :goto_d
    const/16 v17, 0x1

    .line 453
    .line 454
    goto :goto_10

    .line 455
    :cond_1d
    :goto_e
    invoke-virtual {v6, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 456
    .line 457
    .line 458
    move-result v8

    .line 459
    if-eqz v8, :cond_0

    .line 460
    .line 461
    if-ne v9, v7, :cond_0

    .line 462
    .line 463
    sget-object v8, Lr/w;->b:Ljava/lang/String;

    .line 464
    .line 465
    const-string v12, "sailfish"

    .line 466
    .line 467
    invoke-virtual {v12, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 468
    .line 469
    .line 470
    move-result v12

    .line 471
    if-nez v12, :cond_1c

    .line 472
    .line 473
    const-string v12, "marlin"

    .line 474
    .line 475
    invoke-virtual {v12, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 476
    .line 477
    .line 478
    move-result v8

    .line 479
    if-eqz v8, :cond_0

    .line 480
    .line 481
    goto :goto_d

    .line 482
    :goto_f
    return v17

    .line 483
    :goto_10
    add-int/lit8 v4, v4, 0x1

    .line 484
    .line 485
    goto :goto_c

    .line 486
    :cond_1e
    new-instance v2, Ljava/lang/StringBuilder;

    .line 487
    .line 488
    const-string v3, "codec.profileLevel, "

    .line 489
    .line 490
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 491
    .line 492
    .line 493
    iget-object v1, v1, Lo/n;->k:Ljava/lang/String;

    .line 494
    .line 495
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 496
    .line 497
    .line 498
    const-string v1, ", "

    .line 499
    .line 500
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 501
    .line 502
    .line 503
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 504
    .line 505
    .line 506
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 507
    .line 508
    .line 509
    move-result-object v1

    .line 510
    invoke-virtual {v0, v1}, LE/q;->g(Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    const/16 v16, 0x0

    .line 514
    .line 515
    return v16
.end method

.method public final d(Lo/n;)Z
    .locals 7

    .line 1
    iget-object v0, p1, Lo/n;->n:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, LE/q;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-static {p1}, LE/D;->b(Lo/n;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return v2

    .line 24
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 25
    invoke-virtual {p0, p1, v0}, LE/q;->c(Lo/n;Z)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-nez v3, :cond_2

    .line 30
    .line 31
    return v2

    .line 32
    :cond_2
    iget-boolean v3, p0, LE/q;->i:Z

    .line 33
    .line 34
    if-eqz v3, :cond_4

    .line 35
    .line 36
    iget v1, p1, Lo/n;->u:I

    .line 37
    .line 38
    if-lez v1, :cond_f

    .line 39
    .line 40
    iget v2, p1, Lo/n;->v:I

    .line 41
    .line 42
    if-gtz v2, :cond_3

    .line 43
    .line 44
    goto/16 :goto_3

    .line 45
    .line 46
    :cond_3
    iget p1, p1, Lo/n;->w:F

    .line 47
    .line 48
    float-to-double v3, p1

    .line 49
    invoke-virtual {p0, v1, v2, v3, v4}, LE/q;->f(IID)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    return p1

    .line 54
    :cond_4
    iget v3, p1, Lo/n;->D:I

    .line 55
    .line 56
    iget-object v4, p0, LE/q;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 57
    .line 58
    const/4 v5, -0x1

    .line 59
    if-eq v3, v5, :cond_7

    .line 60
    .line 61
    if-nez v4, :cond_5

    .line 62
    .line 63
    const-string p1, "sampleRate.caps"

    .line 64
    .line 65
    invoke-virtual {p0, p1}, LE/q;->g(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return v2

    .line 69
    :cond_5
    invoke-virtual {v4}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getAudioCapabilities()Landroid/media/MediaCodecInfo$AudioCapabilities;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    if-nez v6, :cond_6

    .line 74
    .line 75
    const-string p1, "sampleRate.aCaps"

    .line 76
    .line 77
    invoke-virtual {p0, p1}, LE/q;->g(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    return v2

    .line 81
    :cond_6
    invoke-virtual {v6, v3}, Landroid/media/MediaCodecInfo$AudioCapabilities;->isSampleRateSupported(I)Z

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    if-nez v6, :cond_7

    .line 86
    .line 87
    new-instance p1, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    const-string v0, "sampleRate.support, "

    .line 90
    .line 91
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {p0, p1}, LE/q;->g(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    return v2

    .line 105
    :cond_7
    iget p1, p1, Lo/n;->C:I

    .line 106
    .line 107
    if-eq p1, v5, :cond_f

    .line 108
    .line 109
    if-nez v4, :cond_8

    .line 110
    .line 111
    const-string p1, "channelCount.caps"

    .line 112
    .line 113
    invoke-virtual {p0, p1}, LE/q;->g(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    return v2

    .line 117
    :cond_8
    invoke-virtual {v4}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getAudioCapabilities()Landroid/media/MediaCodecInfo$AudioCapabilities;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    if-nez v3, :cond_9

    .line 122
    .line 123
    const-string p1, "channelCount.aCaps"

    .line 124
    .line 125
    invoke-virtual {p0, p1}, LE/q;->g(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    return v2

    .line 129
    :cond_9
    invoke-virtual {v3}, Landroid/media/MediaCodecInfo$AudioCapabilities;->getMaxInputChannelCount()I

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    if-gt v3, v0, :cond_e

    .line 134
    .line 135
    sget v4, Lr/w;->a:I

    .line 136
    .line 137
    const/16 v5, 0x1a

    .line 138
    .line 139
    if-lt v4, v5, :cond_a

    .line 140
    .line 141
    if-lez v3, :cond_a

    .line 142
    .line 143
    goto/16 :goto_2

    .line 144
    .line 145
    :cond_a
    const-string v4, "audio/mpeg"

    .line 146
    .line 147
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v4

    .line 151
    if-nez v4, :cond_e

    .line 152
    .line 153
    const-string v4, "audio/3gpp"

    .line 154
    .line 155
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    if-nez v4, :cond_e

    .line 160
    .line 161
    const-string v4, "audio/amr-wb"

    .line 162
    .line 163
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v4

    .line 167
    if-nez v4, :cond_e

    .line 168
    .line 169
    const-string v4, "audio/mp4a-latm"

    .line 170
    .line 171
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v4

    .line 175
    if-nez v4, :cond_e

    .line 176
    .line 177
    const-string v4, "audio/vorbis"

    .line 178
    .line 179
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v4

    .line 183
    if-nez v4, :cond_e

    .line 184
    .line 185
    const-string v4, "audio/opus"

    .line 186
    .line 187
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v4

    .line 191
    if-nez v4, :cond_e

    .line 192
    .line 193
    const-string v4, "audio/raw"

    .line 194
    .line 195
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v4

    .line 199
    if-nez v4, :cond_e

    .line 200
    .line 201
    const-string v4, "audio/flac"

    .line 202
    .line 203
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v4

    .line 207
    if-nez v4, :cond_e

    .line 208
    .line 209
    const-string v4, "audio/g711-alaw"

    .line 210
    .line 211
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v4

    .line 215
    if-nez v4, :cond_e

    .line 216
    .line 217
    const-string v4, "audio/g711-mlaw"

    .line 218
    .line 219
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result v4

    .line 223
    if-nez v4, :cond_e

    .line 224
    .line 225
    const-string v4, "audio/gsm"

    .line 226
    .line 227
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v4

    .line 231
    if-eqz v4, :cond_b

    .line 232
    .line 233
    goto :goto_2

    .line 234
    :cond_b
    const-string v4, "audio/ac3"

    .line 235
    .line 236
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v4

    .line 240
    if-eqz v4, :cond_c

    .line 241
    .line 242
    const/4 v1, 0x6

    .line 243
    goto :goto_1

    .line 244
    :cond_c
    const-string v4, "audio/eac3"

    .line 245
    .line 246
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    if-eqz v1, :cond_d

    .line 251
    .line 252
    const/16 v1, 0x10

    .line 253
    .line 254
    goto :goto_1

    .line 255
    :cond_d
    const/16 v1, 0x1e

    .line 256
    .line 257
    :goto_1
    new-instance v4, Ljava/lang/StringBuilder;

    .line 258
    .line 259
    const-string v5, "AssumedMaxChannelAdjustment: "

    .line 260
    .line 261
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    iget-object v5, p0, LE/q;->a:Ljava/lang/String;

    .line 265
    .line 266
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    const-string v5, ", ["

    .line 270
    .line 271
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    const-string v3, " to "

    .line 278
    .line 279
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    const-string v3, "]"

    .line 286
    .line 287
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    const-string v4, "MediaCodecInfo"

    .line 295
    .line 296
    invoke-static {v4, v3}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    move v3, v1

    .line 300
    :cond_e
    :goto_2
    if-ge v3, p1, :cond_f

    .line 301
    .line 302
    new-instance v0, Ljava/lang/StringBuilder;

    .line 303
    .line 304
    const-string v1, "channelCount.support, "

    .line 305
    .line 306
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    invoke-virtual {p0, p1}, LE/q;->g(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    return v2

    .line 320
    :cond_f
    :goto_3
    return v0
.end method

.method public final e(Lo/n;)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LE/q;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, LE/q;->e:Z

    .line 6
    .line 7
    return p1

    .line 8
    :cond_0
    invoke-static {p1}, LE/D;->d(Lo/n;)Landroid/util/Pair;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    iget-object p1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, Ljava/lang/Integer;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    const/16 v0, 0x2a

    .line 23
    .line 24
    if-ne p1, v0, :cond_1

    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    return p1

    .line 28
    :cond_1
    const/4 p1, 0x0

    .line 29
    return p1
.end method

.method public final f(IID)Z
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LE/q;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    const-string p1, "sizeAndRate.caps"

    .line 7
    .line 8
    invoke-virtual {p0, p1}, LE/q;->g(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    invoke-virtual {v1}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getVideoCapabilities()Landroid/media/MediaCodecInfo$VideoCapabilities;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    const-string p1, "sizeAndRate.vCaps"

    .line 19
    .line 20
    invoke-virtual {p0, p1}, LE/q;->g(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return v0

    .line 24
    :cond_1
    sget v2, Lr/w;->a:I

    .line 25
    .line 26
    const/16 v3, 0x1d

    .line 27
    .line 28
    const-string v4, "@"

    .line 29
    .line 30
    const-string v5, "x"

    .line 31
    .line 32
    const/4 v6, 0x1

    .line 33
    if-lt v2, v3, :cond_e

    .line 34
    .line 35
    const/4 v7, 0x2

    .line 36
    if-lt v2, v3, :cond_b

    .line 37
    .line 38
    sget-object v3, La/a;->j:Ljava/lang/Boolean;

    .line 39
    .line 40
    if-eqz v3, :cond_2

    .line 41
    .line 42
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_2

    .line 47
    .line 48
    goto/16 :goto_4

    .line 49
    .line 50
    :cond_2
    invoke-static {v1}, LE/r;->l(Landroid/media/MediaCodecInfo$VideoCapabilities;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    if-eqz v3, :cond_b

    .line 55
    .line 56
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 57
    .line 58
    .line 59
    move-result v8

    .line 60
    if-eqz v8, :cond_3

    .line 61
    .line 62
    goto :goto_4

    .line 63
    :cond_3
    invoke-static {}, LE/r;->m()V

    .line 64
    .line 65
    .line 66
    double-to-int v8, p3

    .line 67
    invoke-static {p1, p2, v8}, LE/r;->f(III)Landroid/media/MediaCodecInfo$VideoCapabilities$PerformancePoint;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    move v9, v0

    .line 72
    :goto_0
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 73
    .line 74
    .line 75
    move-result v10

    .line 76
    if-ge v9, v10, :cond_5

    .line 77
    .line 78
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v10

    .line 82
    invoke-static {v10}, LE/r;->g(Ljava/lang/Object;)Landroid/media/MediaCodecInfo$VideoCapabilities$PerformancePoint;

    .line 83
    .line 84
    .line 85
    move-result-object v10

    .line 86
    invoke-static {v10, v8}, LE/r;->r(Landroid/media/MediaCodecInfo$VideoCapabilities$PerformancePoint;Landroid/media/MediaCodecInfo$VideoCapabilities$PerformancePoint;)Z

    .line 87
    .line 88
    .line 89
    move-result v10

    .line 90
    if-eqz v10, :cond_4

    .line 91
    .line 92
    move v3, v7

    .line 93
    goto :goto_1

    .line 94
    :cond_4
    add-int/lit8 v9, v9, 0x1

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_5
    move v3, v6

    .line 98
    :goto_1
    if-ne v3, v6, :cond_c

    .line 99
    .line 100
    sget-object v8, La/a;->j:Ljava/lang/Boolean;

    .line 101
    .line 102
    if-nez v8, :cond_c

    .line 103
    .line 104
    const/16 v8, 0x23

    .line 105
    .line 106
    if-lt v2, v8, :cond_7

    .line 107
    .line 108
    :cond_6
    move v2, v0

    .line 109
    goto :goto_3

    .line 110
    :cond_7
    invoke-static {v0}, La/a;->y(Z)I

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    invoke-static {v6}, La/a;->y(Z)I

    .line 115
    .line 116
    .line 117
    move-result v8

    .line 118
    if-nez v2, :cond_9

    .line 119
    .line 120
    :cond_8
    :goto_2
    move v2, v6

    .line 121
    goto :goto_3

    .line 122
    :cond_9
    if-nez v8, :cond_a

    .line 123
    .line 124
    if-eq v2, v7, :cond_6

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_a
    if-ne v2, v7, :cond_8

    .line 128
    .line 129
    if-eq v8, v7, :cond_6

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :goto_3
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 133
    .line 134
    .line 135
    move-result-object v8

    .line 136
    sput-object v8, La/a;->j:Ljava/lang/Boolean;

    .line 137
    .line 138
    if-eqz v2, :cond_c

    .line 139
    .line 140
    :cond_b
    :goto_4
    move v3, v0

    .line 141
    :cond_c
    if-ne v3, v7, :cond_d

    .line 142
    .line 143
    goto/16 :goto_6

    .line 144
    .line 145
    :cond_d
    if-ne v3, v6, :cond_e

    .line 146
    .line 147
    new-instance v1, Ljava/lang/StringBuilder;

    .line 148
    .line 149
    const-string v2, "sizeAndRate.cover, "

    .line 150
    .line 151
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v1, p3, p4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-virtual {p0, p1}, LE/q;->g(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    return v0

    .line 177
    :cond_e
    invoke-static {v1, p1, p2, p3, p4}, LE/q;->a(Landroid/media/MediaCodecInfo$VideoCapabilities;IID)Z

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    if-nez v2, :cond_12

    .line 182
    .line 183
    if-ge p1, p2, :cond_11

    .line 184
    .line 185
    const-string v2, "OMX.MTK.VIDEO.DECODER.HEVC"

    .line 186
    .line 187
    iget-object v3, p0, LE/q;->a:Ljava/lang/String;

    .line 188
    .line 189
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    if-eqz v2, :cond_f

    .line 194
    .line 195
    const-string v2, "mcv5a"

    .line 196
    .line 197
    sget-object v7, Lr/w;->b:Ljava/lang/String;

    .line 198
    .line 199
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v2

    .line 203
    if-eqz v2, :cond_f

    .line 204
    .line 205
    goto :goto_5

    .line 206
    :cond_f
    invoke-static {v1, p2, p1, p3, p4}, LE/q;->a(Landroid/media/MediaCodecInfo$VideoCapabilities;IID)Z

    .line 207
    .line 208
    .line 209
    move-result v1

    .line 210
    if-nez v1, :cond_10

    .line 211
    .line 212
    goto :goto_5

    .line 213
    :cond_10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 214
    .line 215
    const-string v1, "sizeAndRate.rotated, "

    .line 216
    .line 217
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v0, p3, p4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    new-instance p2, Ljava/lang/StringBuilder;

    .line 240
    .line 241
    const-string p3, "AssumedSupport ["

    .line 242
    .line 243
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 247
    .line 248
    .line 249
    const-string p1, "] ["

    .line 250
    .line 251
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    const-string p3, ", "

    .line 258
    .line 259
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    iget-object p3, p0, LE/q;->b:Ljava/lang/String;

    .line 263
    .line 264
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    sget-object p1, Lr/w;->e:Ljava/lang/String;

    .line 271
    .line 272
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    const-string p1, "]"

    .line 276
    .line 277
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object p1

    .line 284
    const-string p2, "MediaCodecInfo"

    .line 285
    .line 286
    invoke-static {p2, p1}, Lr/k;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    return v6

    .line 290
    :cond_11
    :goto_5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 291
    .line 292
    const-string v2, "sizeAndRate.support, "

    .line 293
    .line 294
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 298
    .line 299
    .line 300
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 301
    .line 302
    .line 303
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 307
    .line 308
    .line 309
    invoke-virtual {v1, p3, p4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    invoke-virtual {p0, p1}, LE/q;->g(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    return v0

    .line 320
    :cond_12
    :goto_6
    return v6
.end method

.method public final g(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "NoSupport ["

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string p1, "] ["

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, LE/q;->a:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v1, ", "

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, LE/q;->b:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    sget-object p1, Lr/w;->e:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string p1, "]"

    .line 40
    .line 41
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const-string v0, "MediaCodecInfo"

    .line 49
    .line 50
    invoke-static {v0, p1}, Lr/k;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LE/q;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
