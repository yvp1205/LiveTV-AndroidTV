.class public Lq1/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh1/b;


# instance fields
.field public final j:Landroid/util/LongSparseArray;

.field public k:Lq1/r;

.field public final l:LT/L;

.field public m:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/util/LongSparseArray;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/util/LongSparseArray;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lq1/s;->j:Landroid/util/LongSparseArray;

    .line 10
    .line 11
    new-instance v0, LT/L;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lq1/s;->l:LT/L;

    .line 17
    .line 18
    const-wide/16 v0, 0x1

    .line 19
    .line 20
    iput-wide v0, p0, Lq1/s;->m:J

    .line 21
    .line 22
    return-void
.end method

.method public static e(Ll1/f;Lq1/s;)V
    .locals 5

    .line 1
    new-instance v0, LC/p;

    .line 2
    .line 3
    sget-object v1, Lq1/f;->d:Lq1/f;

    .line 4
    .line 5
    const-string v2, "dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.initialize"

    .line 6
    .line 7
    invoke-direct {v0, p0, v2, v1}, LC/p;-><init>(Ll1/f;Ljava/lang/String;Ll1/m;)V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    new-instance v3, Lq1/d;

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    invoke-direct {v3, p1, v4}, Lq1/d;-><init>(Lq1/s;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v3}, LC/p;->w(Ll1/b;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v0, v2}, LC/p;->w(Ll1/b;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    new-instance v0, LC/p;

    .line 27
    .line 28
    const-string v3, "dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.createForPlatformView"

    .line 29
    .line 30
    invoke-direct {v0, p0, v3, v1}, LC/p;-><init>(Ll1/f;Ljava/lang/String;Ll1/m;)V

    .line 31
    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    new-instance v3, Lq1/d;

    .line 36
    .line 37
    const/4 v4, 0x1

    .line 38
    invoke-direct {v3, p1, v4}, Lq1/d;-><init>(Lq1/s;I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v3}, LC/p;->w(Ll1/b;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    invoke-virtual {v0, v2}, LC/p;->w(Ll1/b;)V

    .line 46
    .line 47
    .line 48
    :goto_1
    new-instance v0, LC/p;

    .line 49
    .line 50
    const-string v3, "dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.createForTextureView"

    .line 51
    .line 52
    invoke-direct {v0, p0, v3, v1}, LC/p;-><init>(Ll1/f;Ljava/lang/String;Ll1/m;)V

    .line 53
    .line 54
    .line 55
    if-eqz p1, :cond_2

    .line 56
    .line 57
    new-instance v3, Lq1/d;

    .line 58
    .line 59
    const/4 v4, 0x2

    .line 60
    invoke-direct {v3, p1, v4}, Lq1/d;-><init>(Lq1/s;I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v3}, LC/p;->w(Ll1/b;)V

    .line 64
    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_2
    invoke-virtual {v0, v2}, LC/p;->w(Ll1/b;)V

    .line 68
    .line 69
    .line 70
    :goto_2
    new-instance v0, LC/p;

    .line 71
    .line 72
    const-string v3, "dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.dispose"

    .line 73
    .line 74
    invoke-direct {v0, p0, v3, v1}, LC/p;-><init>(Ll1/f;Ljava/lang/String;Ll1/m;)V

    .line 75
    .line 76
    .line 77
    if-eqz p1, :cond_3

    .line 78
    .line 79
    new-instance v3, Lq1/d;

    .line 80
    .line 81
    const/4 v4, 0x3

    .line 82
    invoke-direct {v3, p1, v4}, Lq1/d;-><init>(Lq1/s;I)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v3}, LC/p;->w(Ll1/b;)V

    .line 86
    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_3
    invoke-virtual {v0, v2}, LC/p;->w(Ll1/b;)V

    .line 90
    .line 91
    .line 92
    :goto_3
    new-instance v0, LC/p;

    .line 93
    .line 94
    const-string v3, "dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.setMixWithOthers"

    .line 95
    .line 96
    invoke-direct {v0, p0, v3, v1}, LC/p;-><init>(Ll1/f;Ljava/lang/String;Ll1/m;)V

    .line 97
    .line 98
    .line 99
    if-eqz p1, :cond_4

    .line 100
    .line 101
    new-instance v3, Lq1/d;

    .line 102
    .line 103
    const/4 v4, 0x4

    .line 104
    invoke-direct {v3, p1, v4}, Lq1/d;-><init>(Lq1/s;I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v3}, LC/p;->w(Ll1/b;)V

    .line 108
    .line 109
    .line 110
    goto :goto_4

    .line 111
    :cond_4
    invoke-virtual {v0, v2}, LC/p;->w(Ll1/b;)V

    .line 112
    .line 113
    .line 114
    :goto_4
    new-instance v0, LC/p;

    .line 115
    .line 116
    const-string v3, "dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.getLookupKeyForAsset"

    .line 117
    .line 118
    invoke-direct {v0, p0, v3, v1}, LC/p;-><init>(Ll1/f;Ljava/lang/String;Ll1/m;)V

    .line 119
    .line 120
    .line 121
    if-eqz p1, :cond_5

    .line 122
    .line 123
    new-instance p0, Lq1/d;

    .line 124
    .line 125
    const/4 v1, 0x5

    .line 126
    invoke-direct {p0, p1, v1}, Lq1/d;-><init>(Lq1/s;I)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0, p0}, LC/p;->w(Ll1/b;)V

    .line 130
    .line 131
    .line 132
    return-void

    .line 133
    :cond_5
    invoke-virtual {v0, v2}, LC/p;->w(Ll1/b;)V

    .line 134
    .line 135
    .line 136
    return-void
.end method

.method public static f(Lq1/e;)LZ/d;
    .locals 5

    .line 1
    iget-object v0, p0, Lq1/e;->a:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "asset:"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    const-string p0, "asset:///"

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    new-instance p0, Lq1/c;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {p0, v0, v1}, Lq1/c;-><init>(Ljava/lang/String;I)V

    .line 23
    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 27
    .line 28
    const-string v0, "assetUrl must start with \'asset:///\'"

    .line 29
    .line 30
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    const-string v1, "rtsp:"

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    const-string p0, "rtsp://"

    .line 43
    .line 44
    invoke-virtual {v0, p0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-eqz p0, :cond_2

    .line 49
    .line 50
    new-instance p0, Lq1/c;

    .line 51
    .line 52
    const/4 v1, 0x1

    .line 53
    invoke-direct {p0, v0, v1}, Lq1/c;-><init>(Ljava/lang/String;I)V

    .line 54
    .line 55
    .line 56
    return-object p0

    .line 57
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 58
    .line 59
    const-string v0, "rtspUrl must start with \'rtsp://\'"

    .line 60
    .line 61
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0

    .line 65
    :cond_3
    iget-object v1, p0, Lq1/e;->b:Lq1/g;

    .line 66
    .line 67
    const/4 v2, 0x1

    .line 68
    if-eqz v1, :cond_7

    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_6

    .line 75
    .line 76
    if-eq v1, v2, :cond_5

    .line 77
    .line 78
    const/4 v3, 0x2

    .line 79
    if-eq v1, v3, :cond_4

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_4
    move v2, v3

    .line 83
    goto :goto_0

    .line 84
    :cond_5
    const/4 v2, 0x4

    .line 85
    goto :goto_0

    .line 86
    :cond_6
    const/4 v2, 0x3

    .line 87
    :cond_7
    :goto_0
    iget-object v1, p0, Lq1/e;->c:Ljava/util/Map;

    .line 88
    .line 89
    iget-object p0, p0, Lq1/e;->d:Ljava/lang/String;

    .line 90
    .line 91
    new-instance v3, Lq1/b;

    .line 92
    .line 93
    new-instance v4, Ljava/util/HashMap;

    .line 94
    .line 95
    invoke-direct {v4, v1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 96
    .line 97
    .line 98
    invoke-direct {v3, v0, v2, v4, p0}, Lq1/b;-><init>(Ljava/lang/String;ILjava/util/HashMap;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    return-object v3
.end method


# virtual methods
.method public final a(Lq1/e;)Ljava/lang/Long;
    .locals 13

    .line 1
    invoke-static {p1}, Lq1/s;->f(Lq1/e;)LZ/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-wide v0, p0, Lq1/s;->m:J

    .line 6
    .line 7
    const-wide/16 v2, 0x1

    .line 8
    .line 9
    add-long/2addr v2, v0

    .line 10
    iput-wide v2, p0, Lq1/s;->m:J

    .line 11
    .line 12
    iget-object v2, p0, Lq1/s;->k:Lq1/r;

    .line 13
    .line 14
    iget-object v3, v2, Lq1/r;->j:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v3, Landroid/content/Context;

    .line 17
    .line 18
    new-instance v4, Ll1/i;

    .line 19
    .line 20
    iget-object v2, v2, Lq1/r;->k:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v2, Ll1/f;

    .line 23
    .line 24
    new-instance v5, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    const-string v6, "flutter.io/videoPlayer/videoEvents"

    .line 27
    .line 28
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v5, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    invoke-direct {v4, v2, v5}, Ll1/i;-><init>(Ll1/f;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    new-instance v2, Lq1/n;

    .line 42
    .line 43
    invoke-direct {v2}, Lq1/n;-><init>()V

    .line 44
    .line 45
    .line 46
    new-instance v5, Lq1/p;

    .line 47
    .line 48
    invoke-direct {v5, v2}, Lq1/p;-><init>(Lq1/n;)V

    .line 49
    .line 50
    .line 51
    new-instance v6, LC/p;

    .line 52
    .line 53
    invoke-direct {v6, v4, v5}, LC/p;-><init>(Ll1/i;Lq1/p;)V

    .line 54
    .line 55
    .line 56
    iget-object v5, v4, Ll1/i;->a:Ll1/f;

    .line 57
    .line 58
    iget-object v4, v4, Ll1/i;->b:Ljava/lang/String;

    .line 59
    .line 60
    invoke-interface {v5, v4, v6}, Ll1/f;->e(Ljava/lang/String;Ll1/d;)V

    .line 61
    .line 62
    .line 63
    new-instance v8, Lq1/p;

    .line 64
    .line 65
    invoke-direct {v8, v2}, Lq1/p;-><init>(Lq1/n;)V

    .line 66
    .line 67
    .line 68
    new-instance v7, Lr1/e;

    .line 69
    .line 70
    invoke-virtual {p1}, LZ/d;->a()Lo/w;

    .line 71
    .line 72
    .line 73
    move-result-object v9

    .line 74
    new-instance v12, Lr1/d;

    .line 75
    .line 76
    const/4 v2, 0x0

    .line 77
    invoke-direct {v12, v3, p1, v2}, Lr1/d;-><init>(Landroid/content/Context;LZ/d;I)V

    .line 78
    .line 79
    .line 80
    const/4 v11, 0x0

    .line 81
    iget-object v10, p0, Lq1/s;->l:LT/L;

    .line 82
    .line 83
    invoke-direct/range {v7 .. v12}, Lq1/o;-><init>(Lq1/p;Lo/w;LT/L;Lio/flutter/view/TextureRegistry$SurfaceProducer;Lr1/d;)V

    .line 84
    .line 85
    .line 86
    iget-object p1, p0, Lq1/s;->k:Lq1/r;

    .line 87
    .line 88
    iget-object p1, p1, Lq1/r;->k:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast p1, Ll1/f;

    .line 91
    .line 92
    invoke-static {v0, v1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-static {p1, v2, v7}, Lq1/o;->e(Ll1/f;Ljava/lang/String;Lq1/o;)V

    .line 97
    .line 98
    .line 99
    new-instance v3, LL/F;

    .line 100
    .line 101
    const/4 v4, 0x3

    .line 102
    invoke-direct {v3, v4, p1, v2}, LL/F;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    iput-object v3, v7, Lq1/o;->c:LL/F;

    .line 106
    .line 107
    iget-object p1, p0, Lq1/s;->j:Landroid/util/LongSparseArray;

    .line 108
    .line 109
    invoke-virtual {p1, v0, v1, v7}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    return-object p1
.end method

.method public final b(Lq1/e;)Lq1/j;
    .locals 10

    .line 1
    invoke-static {p1}, Lq1/s;->f(Lq1/e;)LZ/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-wide v0, p0, Lq1/s;->m:J

    .line 6
    .line 7
    const-wide/16 v2, 0x1

    .line 8
    .line 9
    add-long/2addr v2, v0

    .line 10
    iput-wide v2, p0, Lq1/s;->m:J

    .line 11
    .line 12
    iget-object v2, p0, Lq1/s;->k:Lq1/r;

    .line 13
    .line 14
    iget-object v2, v2, Lq1/r;->n:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Lio/flutter/embedding/engine/renderer/j;

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    invoke-virtual {v2, v3}, Lio/flutter/embedding/engine/renderer/j;->d(I)Lio/flutter/view/TextureRegistry$SurfaceProducer;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    iget-object v2, p0, Lq1/s;->k:Lq1/r;

    .line 27
    .line 28
    iget-object v4, v2, Lq1/r;->j:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v4, Landroid/content/Context;

    .line 31
    .line 32
    new-instance v5, Ll1/i;

    .line 33
    .line 34
    iget-object v2, v2, Lq1/r;->k:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v2, Ll1/f;

    .line 37
    .line 38
    new-instance v6, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v7, "flutter.io/videoPlayer/videoEvents"

    .line 41
    .line 42
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v6, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    invoke-direct {v5, v2, v6}, Ll1/i;-><init>(Ll1/f;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    new-instance v2, Lq1/n;

    .line 56
    .line 57
    invoke-direct {v2}, Lq1/n;-><init>()V

    .line 58
    .line 59
    .line 60
    new-instance v6, Lq1/p;

    .line 61
    .line 62
    invoke-direct {v6, v2}, Lq1/p;-><init>(Lq1/n;)V

    .line 63
    .line 64
    .line 65
    new-instance v7, LC/p;

    .line 66
    .line 67
    invoke-direct {v7, v5, v6}, LC/p;-><init>(Ll1/i;Lq1/p;)V

    .line 68
    .line 69
    .line 70
    iget-object v6, v5, Ll1/i;->a:Ll1/f;

    .line 71
    .line 72
    iget-object v5, v5, Ll1/i;->b:Ljava/lang/String;

    .line 73
    .line 74
    invoke-interface {v6, v5, v7}, Ll1/f;->e(Ljava/lang/String;Ll1/d;)V

    .line 75
    .line 76
    .line 77
    new-instance v5, Lq1/p;

    .line 78
    .line 79
    invoke-direct {v5, v2}, Lq1/p;-><init>(Lq1/n;)V

    .line 80
    .line 81
    .line 82
    move-object v2, v4

    .line 83
    new-instance v4, Ls1/b;

    .line 84
    .line 85
    invoke-virtual {p1}, LZ/d;->a()Lo/w;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    new-instance v9, Lr1/d;

    .line 90
    .line 91
    const/4 v7, 0x1

    .line 92
    invoke-direct {v9, v2, p1, v7}, Lr1/d;-><init>(Landroid/content/Context;LZ/d;I)V

    .line 93
    .line 94
    .line 95
    iget-object v7, p0, Lq1/s;->l:LT/L;

    .line 96
    .line 97
    invoke-direct/range {v4 .. v9}, Lq1/o;-><init>(Lq1/p;Lo/w;LT/L;Lio/flutter/view/TextureRegistry$SurfaceProducer;Lr1/d;)V

    .line 98
    .line 99
    .line 100
    iput-boolean v3, v4, Ls1/b;->e:Z

    .line 101
    .line 102
    invoke-interface {v8, v4}, Lio/flutter/view/TextureRegistry$SurfaceProducer;->setCallback(Lio/flutter/view/z;)V

    .line 103
    .line 104
    .line 105
    invoke-interface {v8}, Lio/flutter/view/TextureRegistry$SurfaceProducer;->getSurface()Landroid/view/Surface;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    iget-object v2, v4, Lq1/o;->d:Lv/p;

    .line 110
    .line 111
    check-cast v2, Lv/D;

    .line 112
    .line 113
    invoke-virtual {v2, p1}, Lv/D;->y(Landroid/view/Surface;)V

    .line 114
    .line 115
    .line 116
    if-nez p1, :cond_0

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_0
    const/4 v3, 0x0

    .line 120
    :goto_0
    iput-boolean v3, v4, Ls1/b;->e:Z

    .line 121
    .line 122
    iget-object p1, p0, Lq1/s;->k:Lq1/r;

    .line 123
    .line 124
    iget-object p1, p1, Lq1/r;->k:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast p1, Ll1/f;

    .line 127
    .line 128
    invoke-static {v0, v1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-static {p1, v2, v4}, Lq1/o;->e(Ll1/f;Ljava/lang/String;Lq1/o;)V

    .line 133
    .line 134
    .line 135
    new-instance v3, LL/F;

    .line 136
    .line 137
    const/4 v5, 0x3

    .line 138
    invoke-direct {v3, v5, p1, v2}, LL/F;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    iput-object v3, v4, Lq1/o;->c:LL/F;

    .line 142
    .line 143
    iget-object p1, p0, Lq1/s;->j:Landroid/util/LongSparseArray;

    .line 144
    .line 145
    invoke-virtual {p1, v0, v1, v4}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-interface {v8}, Lio/flutter/view/TextureRegistry$SurfaceProducer;->id()J

    .line 153
    .line 154
    .line 155
    move-result-wide v0

    .line 156
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    new-instance v1, Lq1/j;

    .line 161
    .line 162
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 163
    .line 164
    .line 165
    iput-object p1, v1, Lq1/j;->a:Ljava/lang/Long;

    .line 166
    .line 167
    iput-object v0, v1, Lq1/j;->b:Ljava/lang/Long;

    .line 168
    .line 169
    return-object v1
.end method

.method public final c(Ljava/lang/Long;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object v2, p0, Lq1/s;->j:Landroid/util/LongSparseArray;

    .line 6
    .line 7
    invoke-virtual {v2, v0, v1}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    check-cast v3, Lq1/o;

    .line 12
    .line 13
    if-nez v3, :cond_1

    .line 14
    .line 15
    new-instance p1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v3, "No player found with playerId <"

    .line 18
    .line 19
    invoke-direct {p1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, ">"

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v2}, Landroid/util/LongSparseArray;->size()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_0

    .line 39
    .line 40
    new-instance v0, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string p1, " and no active players created by the plugin."

    .line 49
    .line 50
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw v0

    .line 63
    :cond_1
    invoke-virtual {v3}, Lq1/o;->b()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 67
    .line 68
    .line 69
    move-result-wide v0

    .line 70
    invoke-virtual {v2, v0, v1}, Landroid/util/LongSparseArray;->remove(J)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public final d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lq1/s;->k:Lq1/r;

    .line 4
    .line 5
    iget-object p2, p2, Lq1/r;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p2, Lq1/q;

    .line 8
    .line 9
    iget-object p2, p2, Lq1/q;->a:Lf1/c;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object p2, p2, Lf1/c;->e:LC/p;

    .line 17
    .line 18
    iget-object p2, p2, LC/p;->j:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p2, Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    sget-object p2, Ljava/io/File;->separator:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :cond_0
    iget-object v0, p0, Lq1/s;->k:Lq1/r;

    .line 39
    .line 40
    iget-object v0, v0, Lq1/r;->m:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, Lq1/q;

    .line 43
    .line 44
    iget-object v0, v0, Lq1/q;->a:Lf1/c;

    .line 45
    .line 46
    new-instance v1, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    const-string v2, "packages"

    .line 49
    .line 50
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sget-object v2, Ljava/io/File;->separator:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    new-instance p2, Ljava/lang/StringBuilder;

    .line 72
    .line 73
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 74
    .line 75
    .line 76
    iget-object v0, v0, Lf1/c;->e:LC/p;

    .line 77
    .line 78
    iget-object v0, v0, LC/p;->j:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v0, Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    return-object p1
.end method

.method public final onAttachedToEngine(Lh1/a;)V
    .locals 7

    .line 1
    invoke-static {}, LC/d;->X()LC/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lq1/r;

    .line 6
    .line 7
    iget-object v2, p1, Lh1/a;->a:Landroid/content/Context;

    .line 8
    .line 9
    iget-object v3, p1, Lh1/a;->c:Ll1/f;

    .line 10
    .line 11
    iget-object v0, v0, LC/d;->k:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lf1/c;

    .line 14
    .line 15
    new-instance v4, Lq1/q;

    .line 16
    .line 17
    invoke-direct {v4, v0}, Lq1/q;-><init>(Lf1/c;)V

    .line 18
    .line 19
    .line 20
    new-instance v5, Lq1/q;

    .line 21
    .line 22
    invoke-direct {v5, v0}, Lq1/q;-><init>(Lf1/c;)V

    .line 23
    .line 24
    .line 25
    iget-object v6, p1, Lh1/a;->d:Lio/flutter/embedding/engine/renderer/j;

    .line 26
    .line 27
    invoke-direct/range {v1 .. v6}, Lq1/r;-><init>(Landroid/content/Context;Ll1/f;Lq1/q;Lq1/q;Lio/flutter/embedding/engine/renderer/j;)V

    .line 28
    .line 29
    .line 30
    iput-object v1, p0, Lq1/s;->k:Lq1/r;

    .line 31
    .line 32
    invoke-static {v3, p0}, Lq1/s;->e(Ll1/f;Lq1/s;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p1, Lh1/a;->e:Lio/flutter/plugin/platform/n;

    .line 36
    .line 37
    new-instance v0, Lr1/b;

    .line 38
    .line 39
    iget-object v1, p0, Lq1/s;->j:Landroid/util/LongSparseArray;

    .line 40
    .line 41
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    new-instance v2, LE/w;

    .line 45
    .line 46
    const/16 v3, 0xa

    .line 47
    .line 48
    invoke-direct {v2, v1, v3}, LE/w;-><init>(Ljava/lang/Object;I)V

    .line 49
    .line 50
    .line 51
    invoke-direct {v0, v2}, Lr1/b;-><init>(LE/w;)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p1, Lio/flutter/plugin/platform/n;->k:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast p1, Ljava/util/HashMap;

    .line 57
    .line 58
    const-string v1, "plugins.flutter.dev/video_player_android"

    .line 59
    .line 60
    invoke-virtual {p1, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_0

    .line 65
    .line 66
    return-void

    .line 67
    :cond_0
    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public final onDetachedFromEngine(Lh1/a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lq1/s;->k:Lq1/r;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "VideoPlayerPlugin"

    .line 6
    .line 7
    const-string v1, "Detached from the engine before registering to it."

    .line 8
    .line 9
    invoke-static {v0, v1}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lq1/s;->k:Lq1/r;

    .line 13
    .line 14
    iget-object p1, p1, Lh1/a;->c:Ll1/f;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-static {p1, v0}, Lq1/s;->e(Ll1/f;Lq1/s;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lq1/s;->k:Lq1/r;

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    :goto_0
    iget-object v0, p0, Lq1/s;->j:Landroid/util/LongSparseArray;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/util/LongSparseArray;->size()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-ge p1, v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0, p1}, Landroid/util/LongSparseArray;->valueAt(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lq1/o;

    .line 39
    .line 40
    invoke-virtual {v0}, Lq1/o;->b()V

    .line 41
    .line 42
    .line 43
    add-int/lit8 p1, p1, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-virtual {v0}, Landroid/util/LongSparseArray;->clear()V

    .line 47
    .line 48
    .line 49
    return-void
.end method
