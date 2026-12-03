.class public final Lz0/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT/o;


# instance fields
.field public final a:Lr/t;

.field public final b:Landroid/util/SparseArray;

.field public final c:Lr/o;

.field public final d:Lz0/x;

.field public e:Z

.field public f:Z

.field public g:Z

.field public h:J

.field public i:LY/b;

.field public j:LT/q;

.field public k:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    new-instance v0, Lr/t;

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    invoke-direct {v0, v1, v2}, Lr/t;-><init>(J)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lz0/z;->a:Lr/t;

    .line 12
    .line 13
    new-instance v0, Lr/o;

    .line 14
    .line 15
    const/16 v1, 0x1000

    .line 16
    .line 17
    invoke-direct {v0, v1}, Lr/o;-><init>(I)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lz0/z;->c:Lr/o;

    .line 21
    .line 22
    new-instance v0, Landroid/util/SparseArray;

    .line 23
    .line 24
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lz0/z;->b:Landroid/util/SparseArray;

    .line 28
    .line 29
    new-instance v0, Lz0/x;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-direct {v0, v1}, Lz0/x;-><init>(I)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lz0/z;->d:Lz0/x;

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final a(JJ)V
    .locals 7

    .line 1
    iget-object p1, p0, Lz0/z;->b:Landroid/util/SparseArray;

    .line 2
    .line 3
    iget-object p2, p0, Lz0/z;->a:Lr/t;

    .line 4
    .line 5
    monitor-enter p2

    .line 6
    :try_start_0
    iget-wide v0, p2, Lr/t;->b:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    monitor-exit p2

    .line 9
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    cmp-long v0, v0, v2

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    const/4 v4, 0x0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    move v0, v1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move v0, v4

    .line 23
    :goto_0
    if-nez v0, :cond_2

    .line 24
    .line 25
    invoke-virtual {p2}, Lr/t;->d()J

    .line 26
    .line 27
    .line 28
    move-result-wide v5

    .line 29
    cmp-long v0, v5, v2

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    const-wide/16 v2, 0x0

    .line 34
    .line 35
    cmp-long v0, v5, v2

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    cmp-long v0, v5, p3

    .line 40
    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    move v1, v4

    .line 45
    :goto_1
    move v0, v1

    .line 46
    :cond_2
    if-eqz v0, :cond_3

    .line 47
    .line 48
    invoke-virtual {p2, p3, p4}, Lr/t;->f(J)V

    .line 49
    .line 50
    .line 51
    :cond_3
    iget-object p2, p0, Lz0/z;->i:LY/b;

    .line 52
    .line 53
    if-eqz p2, :cond_4

    .line 54
    .line 55
    invoke-virtual {p2, p3, p4}, LY/b;->d(J)V

    .line 56
    .line 57
    .line 58
    :cond_4
    move p2, v4

    .line 59
    :goto_2
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 60
    .line 61
    .line 62
    move-result p3

    .line 63
    if-ge p2, p3, :cond_5

    .line 64
    .line 65
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    check-cast p3, Lz0/y;

    .line 70
    .line 71
    iput-boolean v4, p3, Lz0/y;->f:Z

    .line 72
    .line 73
    iget-object p3, p3, Lz0/y;->a:Lz0/h;

    .line 74
    .line 75
    invoke-interface {p3}, Lz0/h;->a()V

    .line 76
    .line 77
    .line 78
    add-int/lit8 p2, p2, 0x1

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_5
    return-void

    .line 82
    :catchall_0
    move-exception p1

    .line 83
    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 84
    throw p1
.end method

.method public final c(LT/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz0/z;->j:LT/q;

    .line 2
    .line 3
    return-void
.end method

.method public final g(LT/p;)Z
    .locals 9

    .line 1
    const/16 v0, 0xe

    .line 2
    .line 3
    new-array v1, v0, [B

    .line 4
    .line 5
    check-cast p1, LT/l;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {p1, v1, v2, v0, v2}, LT/l;->x([BIIZ)Z

    .line 9
    .line 10
    .line 11
    aget-byte v0, v1, v2

    .line 12
    .line 13
    and-int/lit16 v0, v0, 0xff

    .line 14
    .line 15
    shl-int/lit8 v0, v0, 0x18

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    aget-byte v4, v1, v3

    .line 19
    .line 20
    and-int/lit16 v4, v4, 0xff

    .line 21
    .line 22
    shl-int/lit8 v4, v4, 0x10

    .line 23
    .line 24
    or-int/2addr v0, v4

    .line 25
    const/4 v4, 0x2

    .line 26
    aget-byte v5, v1, v4

    .line 27
    .line 28
    and-int/lit16 v5, v5, 0xff

    .line 29
    .line 30
    const/16 v6, 0x8

    .line 31
    .line 32
    shl-int/2addr v5, v6

    .line 33
    or-int/2addr v0, v5

    .line 34
    const/4 v5, 0x3

    .line 35
    aget-byte v7, v1, v5

    .line 36
    .line 37
    and-int/lit16 v7, v7, 0xff

    .line 38
    .line 39
    or-int/2addr v0, v7

    .line 40
    const/16 v7, 0x1ba

    .line 41
    .line 42
    if-eq v7, v0, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 v0, 0x4

    .line 46
    aget-byte v7, v1, v0

    .line 47
    .line 48
    and-int/lit16 v7, v7, 0xc4

    .line 49
    .line 50
    const/16 v8, 0x44

    .line 51
    .line 52
    if-eq v7, v8, :cond_1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    const/4 v7, 0x6

    .line 56
    aget-byte v7, v1, v7

    .line 57
    .line 58
    and-int/2addr v7, v0

    .line 59
    if-eq v7, v0, :cond_2

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    aget-byte v7, v1, v6

    .line 63
    .line 64
    and-int/2addr v7, v0

    .line 65
    if-eq v7, v0, :cond_3

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    const/16 v0, 0x9

    .line 69
    .line 70
    aget-byte v0, v1, v0

    .line 71
    .line 72
    and-int/2addr v0, v3

    .line 73
    if-eq v0, v3, :cond_4

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_4
    const/16 v0, 0xc

    .line 77
    .line 78
    aget-byte v0, v1, v0

    .line 79
    .line 80
    and-int/2addr v0, v5

    .line 81
    if-eq v0, v5, :cond_5

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_5
    const/16 v0, 0xd

    .line 85
    .line 86
    aget-byte v0, v1, v0

    .line 87
    .line 88
    and-int/lit8 v0, v0, 0x7

    .line 89
    .line 90
    invoke-virtual {p1, v0, v2}, LT/l;->a(IZ)Z

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, v1, v2, v5, v2}, LT/l;->x([BIIZ)Z

    .line 94
    .line 95
    .line 96
    aget-byte p1, v1, v2

    .line 97
    .line 98
    and-int/lit16 p1, p1, 0xff

    .line 99
    .line 100
    shl-int/lit8 p1, p1, 0x10

    .line 101
    .line 102
    aget-byte v0, v1, v3

    .line 103
    .line 104
    and-int/lit16 v0, v0, 0xff

    .line 105
    .line 106
    shl-int/2addr v0, v6

    .line 107
    or-int/2addr p1, v0

    .line 108
    aget-byte v0, v1, v4

    .line 109
    .line 110
    and-int/lit16 v0, v0, 0xff

    .line 111
    .line 112
    or-int/2addr p1, v0

    .line 113
    if-ne v3, p1, :cond_6

    .line 114
    .line 115
    return v3

    .line 116
    :cond_6
    :goto_0
    return v2
.end method

.method public final i(LT/p;LT/s;)I
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, Lz0/z;->j:LT/q;

    .line 8
    .line 9
    invoke-static {v3}, Lr/k;->h(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v1}, LT/p;->getLength()J

    .line 13
    .line 14
    .line 15
    move-result-wide v13

    .line 16
    const-wide/16 v18, -0x1

    .line 17
    .line 18
    cmp-long v3, v13, v18

    .line 19
    .line 20
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    const/16 v7, 0x1ba

    .line 26
    .line 27
    iget-object v8, v0, Lz0/z;->d:Lz0/x;

    .line 28
    .line 29
    const/4 v9, 0x4

    .line 30
    const/4 v10, 0x1

    .line 31
    const/4 v11, 0x0

    .line 32
    if-eqz v3, :cond_a

    .line 33
    .line 34
    iget-boolean v12, v8, Lz0/x;->d:Z

    .line 35
    .line 36
    if-nez v12, :cond_a

    .line 37
    .line 38
    iget-object v3, v8, Lz0/x;->b:Lr/t;

    .line 39
    .line 40
    iget-object v12, v8, Lz0/x;->c:Lr/o;

    .line 41
    .line 42
    iget-boolean v13, v8, Lz0/x;->f:Z

    .line 43
    .line 44
    const-wide/16 v14, 0x4e20

    .line 45
    .line 46
    if-nez v13, :cond_3

    .line 47
    .line 48
    invoke-interface {v1}, LT/p;->getLength()J

    .line 49
    .line 50
    .line 51
    move-result-wide v3

    .line 52
    invoke-static {v14, v15, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 53
    .line 54
    .line 55
    move-result-wide v13

    .line 56
    long-to-int v13, v13

    .line 57
    int-to-long v14, v13

    .line 58
    sub-long/2addr v3, v14

    .line 59
    invoke-interface {v1}, LT/p;->getPosition()J

    .line 60
    .line 61
    .line 62
    move-result-wide v14

    .line 63
    cmp-long v14, v14, v3

    .line 64
    .line 65
    if-eqz v14, :cond_0

    .line 66
    .line 67
    iput-wide v3, v2, LT/s;->a:J

    .line 68
    .line 69
    return v10

    .line 70
    :cond_0
    invoke-virtual {v12, v13}, Lr/o;->D(I)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v1}, LT/p;->o()V

    .line 74
    .line 75
    .line 76
    iget-object v2, v12, Lr/o;->a:[B

    .line 77
    .line 78
    invoke-interface {v1, v2, v11, v13}, LT/p;->B([BII)V

    .line 79
    .line 80
    .line 81
    iget v1, v12, Lr/o;->b:I

    .line 82
    .line 83
    iget v2, v12, Lr/o;->c:I

    .line 84
    .line 85
    sub-int/2addr v2, v9

    .line 86
    :goto_0
    if-lt v2, v1, :cond_2

    .line 87
    .line 88
    iget-object v3, v12, Lr/o;->a:[B

    .line 89
    .line 90
    invoke-static {v3, v2}, Lz0/x;->b([BI)I

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    if-ne v3, v7, :cond_1

    .line 95
    .line 96
    add-int/lit8 v3, v2, 0x4

    .line 97
    .line 98
    invoke-virtual {v12, v3}, Lr/o;->G(I)V

    .line 99
    .line 100
    .line 101
    invoke-static {v12}, Lz0/x;->c(Lr/o;)J

    .line 102
    .line 103
    .line 104
    move-result-wide v3

    .line 105
    cmp-long v9, v3, v5

    .line 106
    .line 107
    if-eqz v9, :cond_1

    .line 108
    .line 109
    move-wide v5, v3

    .line 110
    goto :goto_1

    .line 111
    :cond_1
    add-int/lit8 v2, v2, -0x1

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_2
    :goto_1
    iput-wide v5, v8, Lz0/x;->h:J

    .line 115
    .line 116
    iput-boolean v10, v8, Lz0/x;->f:Z

    .line 117
    .line 118
    return v11

    .line 119
    :cond_3
    move-wide/from16 v20, v5

    .line 120
    .line 121
    const/16 v16, 0x3

    .line 122
    .line 123
    iget-wide v4, v8, Lz0/x;->h:J

    .line 124
    .line 125
    cmp-long v4, v4, v20

    .line 126
    .line 127
    if-nez v4, :cond_4

    .line 128
    .line 129
    invoke-virtual {v8, v1}, Lz0/x;->a(LT/p;)V

    .line 130
    .line 131
    .line 132
    return v11

    .line 133
    :cond_4
    iget-boolean v4, v8, Lz0/x;->e:Z

    .line 134
    .line 135
    if-nez v4, :cond_8

    .line 136
    .line 137
    invoke-interface {v1}, LT/p;->getLength()J

    .line 138
    .line 139
    .line 140
    move-result-wide v3

    .line 141
    invoke-static {v14, v15, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 142
    .line 143
    .line 144
    move-result-wide v3

    .line 145
    long-to-int v3, v3

    .line 146
    invoke-interface {v1}, LT/p;->getPosition()J

    .line 147
    .line 148
    .line 149
    move-result-wide v4

    .line 150
    int-to-long v13, v11

    .line 151
    cmp-long v4, v4, v13

    .line 152
    .line 153
    if-eqz v4, :cond_5

    .line 154
    .line 155
    iput-wide v13, v2, LT/s;->a:J

    .line 156
    .line 157
    return v10

    .line 158
    :cond_5
    invoke-virtual {v12, v3}, Lr/o;->D(I)V

    .line 159
    .line 160
    .line 161
    invoke-interface {v1}, LT/p;->o()V

    .line 162
    .line 163
    .line 164
    iget-object v2, v12, Lr/o;->a:[B

    .line 165
    .line 166
    invoke-interface {v1, v2, v11, v3}, LT/p;->B([BII)V

    .line 167
    .line 168
    .line 169
    iget v1, v12, Lr/o;->b:I

    .line 170
    .line 171
    iget v2, v12, Lr/o;->c:I

    .line 172
    .line 173
    :goto_2
    add-int/lit8 v3, v2, -0x3

    .line 174
    .line 175
    if-ge v1, v3, :cond_7

    .line 176
    .line 177
    iget-object v3, v12, Lr/o;->a:[B

    .line 178
    .line 179
    invoke-static {v3, v1}, Lz0/x;->b([BI)I

    .line 180
    .line 181
    .line 182
    move-result v3

    .line 183
    if-ne v3, v7, :cond_6

    .line 184
    .line 185
    add-int/lit8 v3, v1, 0x4

    .line 186
    .line 187
    invoke-virtual {v12, v3}, Lr/o;->G(I)V

    .line 188
    .line 189
    .line 190
    invoke-static {v12}, Lz0/x;->c(Lr/o;)J

    .line 191
    .line 192
    .line 193
    move-result-wide v3

    .line 194
    cmp-long v5, v3, v20

    .line 195
    .line 196
    if-eqz v5, :cond_6

    .line 197
    .line 198
    move-wide v5, v3

    .line 199
    goto :goto_3

    .line 200
    :cond_6
    add-int/lit8 v1, v1, 0x1

    .line 201
    .line 202
    goto :goto_2

    .line 203
    :cond_7
    move-wide/from16 v5, v20

    .line 204
    .line 205
    :goto_3
    iput-wide v5, v8, Lz0/x;->g:J

    .line 206
    .line 207
    iput-boolean v10, v8, Lz0/x;->e:Z

    .line 208
    .line 209
    return v11

    .line 210
    :cond_8
    iget-wide v4, v8, Lz0/x;->g:J

    .line 211
    .line 212
    cmp-long v2, v4, v20

    .line 213
    .line 214
    if-nez v2, :cond_9

    .line 215
    .line 216
    invoke-virtual {v8, v1}, Lz0/x;->a(LT/p;)V

    .line 217
    .line 218
    .line 219
    return v11

    .line 220
    :cond_9
    invoke-virtual {v3, v4, v5}, Lr/t;->b(J)J

    .line 221
    .line 222
    .line 223
    move-result-wide v4

    .line 224
    iget-wide v6, v8, Lz0/x;->h:J

    .line 225
    .line 226
    invoke-virtual {v3, v6, v7}, Lr/t;->c(J)J

    .line 227
    .line 228
    .line 229
    move-result-wide v2

    .line 230
    sub-long/2addr v2, v4

    .line 231
    iput-wide v2, v8, Lz0/x;->i:J

    .line 232
    .line 233
    invoke-virtual {v8, v1}, Lz0/x;->a(LT/p;)V

    .line 234
    .line 235
    .line 236
    return v11

    .line 237
    :cond_a
    move-wide/from16 v20, v5

    .line 238
    .line 239
    const/16 v16, 0x3

    .line 240
    .line 241
    iget-boolean v4, v0, Lz0/z;->k:Z

    .line 242
    .line 243
    if-nez v4, :cond_c

    .line 244
    .line 245
    iput-boolean v10, v0, Lz0/z;->k:Z

    .line 246
    .line 247
    iget-wide v4, v8, Lz0/x;->i:J

    .line 248
    .line 249
    cmp-long v6, v4, v20

    .line 250
    .line 251
    if-eqz v6, :cond_b

    .line 252
    .line 253
    move-wide v5, v4

    .line 254
    new-instance v4, LY/b;

    .line 255
    .line 256
    iget-object v8, v8, Lz0/x;->b:Lr/t;

    .line 257
    .line 258
    move-wide/from16 v20, v5

    .line 259
    .line 260
    new-instance v5, LB/k;

    .line 261
    .line 262
    const/16 v6, 0x13

    .line 263
    .line 264
    invoke-direct {v5, v6}, LB/k;-><init>(I)V

    .line 265
    .line 266
    .line 267
    new-instance v6, Ll1/n;

    .line 268
    .line 269
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 270
    .line 271
    .line 272
    iput-object v8, v6, Ll1/n;->j:Ljava/lang/Object;

    .line 273
    .line 274
    new-instance v8, Lr/o;

    .line 275
    .line 276
    invoke-direct {v8}, Lr/o;-><init>()V

    .line 277
    .line 278
    .line 279
    iput-object v8, v6, Ll1/n;->k:Ljava/lang/Object;

    .line 280
    .line 281
    const-wide/16 v22, 0x1

    .line 282
    .line 283
    add-long v22, v20, v22

    .line 284
    .line 285
    move/from16 v8, v16

    .line 286
    .line 287
    const-wide/16 v15, 0xbc

    .line 288
    .line 289
    const/16 v17, 0x3e8

    .line 290
    .line 291
    move/from16 v24, v11

    .line 292
    .line 293
    const-wide/16 v11, 0x0

    .line 294
    .line 295
    move/from16 v25, v3

    .line 296
    .line 297
    move v3, v9

    .line 298
    move-wide/from16 v7, v20

    .line 299
    .line 300
    move-wide/from16 v9, v22

    .line 301
    .line 302
    invoke-direct/range {v4 .. v17}, LY/b;-><init>(LT/h;LT/j;JJJJJI)V

    .line 303
    .line 304
    .line 305
    iput-object v4, v0, Lz0/z;->i:LY/b;

    .line 306
    .line 307
    iget-object v5, v0, Lz0/z;->j:LT/q;

    .line 308
    .line 309
    iget-object v4, v4, LY/b;->a:LT/f;

    .line 310
    .line 311
    invoke-interface {v5, v4}, LT/q;->s(LT/C;)V

    .line 312
    .line 313
    .line 314
    goto :goto_4

    .line 315
    :cond_b
    move/from16 v25, v3

    .line 316
    .line 317
    move-wide v5, v4

    .line 318
    move v3, v9

    .line 319
    iget-object v4, v0, Lz0/z;->j:LT/q;

    .line 320
    .line 321
    new-instance v7, LT/t;

    .line 322
    .line 323
    invoke-direct {v7, v5, v6}, LT/t;-><init>(J)V

    .line 324
    .line 325
    .line 326
    invoke-interface {v4, v7}, LT/q;->s(LT/C;)V

    .line 327
    .line 328
    .line 329
    goto :goto_4

    .line 330
    :cond_c
    move/from16 v25, v3

    .line 331
    .line 332
    move v3, v9

    .line 333
    :goto_4
    iget-object v4, v0, Lz0/z;->i:LY/b;

    .line 334
    .line 335
    if-eqz v4, :cond_d

    .line 336
    .line 337
    iget-object v5, v4, LY/b;->c:LT/g;

    .line 338
    .line 339
    if-eqz v5, :cond_d

    .line 340
    .line 341
    invoke-virtual {v4, v1, v2}, LY/b;->b(LT/p;LT/s;)I

    .line 342
    .line 343
    .line 344
    move-result v1

    .line 345
    return v1

    .line 346
    :cond_d
    invoke-interface {v1}, LT/p;->o()V

    .line 347
    .line 348
    .line 349
    if-eqz v25, :cond_e

    .line 350
    .line 351
    invoke-interface {v1}, LT/p;->z()J

    .line 352
    .line 353
    .line 354
    move-result-wide v4

    .line 355
    sub-long/2addr v13, v4

    .line 356
    goto :goto_5

    .line 357
    :cond_e
    move-wide/from16 v13, v18

    .line 358
    .line 359
    :goto_5
    cmp-long v2, v13, v18

    .line 360
    .line 361
    if-eqz v2, :cond_f

    .line 362
    .line 363
    const-wide/16 v4, 0x4

    .line 364
    .line 365
    cmp-long v2, v13, v4

    .line 366
    .line 367
    if-gez v2, :cond_f

    .line 368
    .line 369
    goto :goto_6

    .line 370
    :cond_f
    iget-object v2, v0, Lz0/z;->c:Lr/o;

    .line 371
    .line 372
    iget-object v4, v2, Lr/o;->a:[B

    .line 373
    .line 374
    const/4 v5, 0x1

    .line 375
    const/4 v6, 0x0

    .line 376
    invoke-interface {v1, v4, v6, v3, v5}, LT/p;->x([BIIZ)Z

    .line 377
    .line 378
    .line 379
    move-result v4

    .line 380
    if-nez v4, :cond_10

    .line 381
    .line 382
    goto :goto_6

    .line 383
    :cond_10
    invoke-virtual {v2, v6}, Lr/o;->G(I)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v2}, Lr/o;->h()I

    .line 387
    .line 388
    .line 389
    move-result v4

    .line 390
    const/16 v7, 0x1b9

    .line 391
    .line 392
    if-ne v4, v7, :cond_11

    .line 393
    .line 394
    :goto_6
    const/4 v1, -0x1

    .line 395
    return v1

    .line 396
    :cond_11
    const/16 v7, 0x1ba

    .line 397
    .line 398
    if-ne v4, v7, :cond_12

    .line 399
    .line 400
    iget-object v3, v2, Lr/o;->a:[B

    .line 401
    .line 402
    const/16 v4, 0xa

    .line 403
    .line 404
    invoke-interface {v1, v3, v6, v4}, LT/p;->B([BII)V

    .line 405
    .line 406
    .line 407
    const/16 v3, 0x9

    .line 408
    .line 409
    invoke-virtual {v2, v3}, Lr/o;->G(I)V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v2}, Lr/o;->u()I

    .line 413
    .line 414
    .line 415
    move-result v2

    .line 416
    and-int/lit8 v2, v2, 0x7

    .line 417
    .line 418
    add-int/lit8 v2, v2, 0xe

    .line 419
    .line 420
    invoke-interface {v1, v2}, LT/p;->q(I)V

    .line 421
    .line 422
    .line 423
    return v6

    .line 424
    :cond_12
    const/16 v7, 0x1bb

    .line 425
    .line 426
    const/4 v8, 0x2

    .line 427
    const/4 v9, 0x6

    .line 428
    if-ne v4, v7, :cond_13

    .line 429
    .line 430
    iget-object v3, v2, Lr/o;->a:[B

    .line 431
    .line 432
    invoke-interface {v1, v3, v6, v8}, LT/p;->B([BII)V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v2, v6}, Lr/o;->G(I)V

    .line 436
    .line 437
    .line 438
    invoke-virtual {v2}, Lr/o;->A()I

    .line 439
    .line 440
    .line 441
    move-result v2

    .line 442
    add-int/2addr v2, v9

    .line 443
    invoke-interface {v1, v2}, LT/p;->q(I)V

    .line 444
    .line 445
    .line 446
    return v6

    .line 447
    :cond_13
    and-int/lit16 v7, v4, -0x100

    .line 448
    .line 449
    const/16 v10, 0x8

    .line 450
    .line 451
    shr-int/2addr v7, v10

    .line 452
    if-eq v7, v5, :cond_14

    .line 453
    .line 454
    invoke-interface {v1, v5}, LT/p;->q(I)V

    .line 455
    .line 456
    .line 457
    return v6

    .line 458
    :cond_14
    and-int/lit16 v7, v4, 0xff

    .line 459
    .line 460
    iget-object v11, v0, Lz0/z;->b:Landroid/util/SparseArray;

    .line 461
    .line 462
    invoke-virtual {v11, v7}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object v12

    .line 466
    check-cast v12, Lz0/y;

    .line 467
    .line 468
    iget-boolean v13, v0, Lz0/z;->e:Z

    .line 469
    .line 470
    if-nez v13, :cond_1a

    .line 471
    .line 472
    if-nez v12, :cond_18

    .line 473
    .line 474
    const/16 v13, 0xbd

    .line 475
    .line 476
    if-ne v7, v13, :cond_15

    .line 477
    .line 478
    new-instance v4, Lz0/b;

    .line 479
    .line 480
    invoke-direct {v4}, Lz0/b;-><init>()V

    .line 481
    .line 482
    .line 483
    iput-boolean v5, v0, Lz0/z;->f:Z

    .line 484
    .line 485
    invoke-interface {v1}, LT/p;->getPosition()J

    .line 486
    .line 487
    .line 488
    move-result-wide v13

    .line 489
    iput-wide v13, v0, Lz0/z;->h:J

    .line 490
    .line 491
    goto :goto_7

    .line 492
    :cond_15
    and-int/lit16 v13, v4, 0xe0

    .line 493
    .line 494
    const/16 v14, 0xc0

    .line 495
    .line 496
    const/4 v15, 0x0

    .line 497
    if-ne v13, v14, :cond_16

    .line 498
    .line 499
    new-instance v4, Lz0/t;

    .line 500
    .line 501
    invoke-direct {v4, v15, v6}, Lz0/t;-><init>(Ljava/lang/String;I)V

    .line 502
    .line 503
    .line 504
    iput-boolean v5, v0, Lz0/z;->f:Z

    .line 505
    .line 506
    invoke-interface {v1}, LT/p;->getPosition()J

    .line 507
    .line 508
    .line 509
    move-result-wide v13

    .line 510
    iput-wide v13, v0, Lz0/z;->h:J

    .line 511
    .line 512
    goto :goto_7

    .line 513
    :cond_16
    and-int/lit16 v4, v4, 0xf0

    .line 514
    .line 515
    const/16 v13, 0xe0

    .line 516
    .line 517
    if-ne v4, v13, :cond_17

    .line 518
    .line 519
    new-instance v4, Lz0/j;

    .line 520
    .line 521
    invoke-direct {v4, v15}, Lz0/j;-><init>(Ll1/n;)V

    .line 522
    .line 523
    .line 524
    iput-boolean v5, v0, Lz0/z;->g:Z

    .line 525
    .line 526
    invoke-interface {v1}, LT/p;->getPosition()J

    .line 527
    .line 528
    .line 529
    move-result-wide v13

    .line 530
    iput-wide v13, v0, Lz0/z;->h:J

    .line 531
    .line 532
    goto :goto_7

    .line 533
    :cond_17
    move-object v4, v15

    .line 534
    :goto_7
    if-eqz v4, :cond_18

    .line 535
    .line 536
    new-instance v12, Lz0/E;

    .line 537
    .line 538
    const/16 v13, 0x100

    .line 539
    .line 540
    invoke-direct {v12, v7, v13}, Lz0/E;-><init>(II)V

    .line 541
    .line 542
    .line 543
    iget-object v13, v0, Lz0/z;->j:LT/q;

    .line 544
    .line 545
    invoke-interface {v4, v13, v12}, Lz0/h;->f(LT/q;Lz0/E;)V

    .line 546
    .line 547
    .line 548
    new-instance v12, Lz0/y;

    .line 549
    .line 550
    iget-object v13, v0, Lz0/z;->a:Lr/t;

    .line 551
    .line 552
    invoke-direct {v12, v4, v13}, Lz0/y;-><init>(Lz0/h;Lr/t;)V

    .line 553
    .line 554
    .line 555
    invoke-virtual {v11, v7, v12}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 556
    .line 557
    .line 558
    :cond_18
    iget-boolean v4, v0, Lz0/z;->f:Z

    .line 559
    .line 560
    if-eqz v4, :cond_19

    .line 561
    .line 562
    iget-boolean v4, v0, Lz0/z;->g:Z

    .line 563
    .line 564
    if-eqz v4, :cond_19

    .line 565
    .line 566
    iget-wide v13, v0, Lz0/z;->h:J

    .line 567
    .line 568
    const-wide/16 v15, 0x2000

    .line 569
    .line 570
    add-long/2addr v13, v15

    .line 571
    goto :goto_8

    .line 572
    :cond_19
    const-wide/32 v13, 0x100000

    .line 573
    .line 574
    .line 575
    :goto_8
    invoke-interface {v1}, LT/p;->getPosition()J

    .line 576
    .line 577
    .line 578
    move-result-wide v15

    .line 579
    cmp-long v4, v15, v13

    .line 580
    .line 581
    if-lez v4, :cond_1a

    .line 582
    .line 583
    iput-boolean v5, v0, Lz0/z;->e:Z

    .line 584
    .line 585
    iget-object v4, v0, Lz0/z;->j:LT/q;

    .line 586
    .line 587
    invoke-interface {v4}, LT/q;->k()V

    .line 588
    .line 589
    .line 590
    :cond_1a
    iget-object v4, v2, Lr/o;->a:[B

    .line 591
    .line 592
    invoke-interface {v1, v4, v6, v8}, LT/p;->B([BII)V

    .line 593
    .line 594
    .line 595
    invoke-virtual {v2, v6}, Lr/o;->G(I)V

    .line 596
    .line 597
    .line 598
    invoke-virtual {v2}, Lr/o;->A()I

    .line 599
    .line 600
    .line 601
    move-result v4

    .line 602
    add-int/2addr v4, v9

    .line 603
    if-nez v12, :cond_1b

    .line 604
    .line 605
    invoke-interface {v1, v4}, LT/p;->q(I)V

    .line 606
    .line 607
    .line 608
    return v6

    .line 609
    :cond_1b
    invoke-virtual {v2, v4}, Lr/o;->D(I)V

    .line 610
    .line 611
    .line 612
    iget-object v7, v2, Lr/o;->a:[B

    .line 613
    .line 614
    invoke-interface {v1, v7, v6, v4}, LT/p;->readFully([BII)V

    .line 615
    .line 616
    .line 617
    invoke-virtual {v2, v9}, Lr/o;->G(I)V

    .line 618
    .line 619
    .line 620
    iget-object v1, v12, Lz0/y;->a:Lz0/h;

    .line 621
    .line 622
    iget-object v4, v12, Lz0/y;->c:LT/K;

    .line 623
    .line 624
    iget-object v7, v4, LT/K;->b:[B

    .line 625
    .line 626
    const/4 v8, 0x3

    .line 627
    invoke-virtual {v2, v7, v6, v8}, Lr/o;->f([BII)V

    .line 628
    .line 629
    .line 630
    invoke-virtual {v4, v6}, LT/K;->q(I)V

    .line 631
    .line 632
    .line 633
    invoke-virtual {v4, v10}, LT/K;->t(I)V

    .line 634
    .line 635
    .line 636
    invoke-virtual {v4}, LT/K;->h()Z

    .line 637
    .line 638
    .line 639
    move-result v7

    .line 640
    iput-boolean v7, v12, Lz0/y;->d:Z

    .line 641
    .line 642
    invoke-virtual {v4}, LT/K;->h()Z

    .line 643
    .line 644
    .line 645
    move-result v7

    .line 646
    iput-boolean v7, v12, Lz0/y;->e:Z

    .line 647
    .line 648
    invoke-virtual {v4, v9}, LT/K;->t(I)V

    .line 649
    .line 650
    .line 651
    invoke-virtual {v4, v10}, LT/K;->i(I)I

    .line 652
    .line 653
    .line 654
    move-result v7

    .line 655
    iget-object v8, v4, LT/K;->b:[B

    .line 656
    .line 657
    invoke-virtual {v2, v8, v6, v7}, Lr/o;->f([BII)V

    .line 658
    .line 659
    .line 660
    invoke-virtual {v4, v6}, LT/K;->q(I)V

    .line 661
    .line 662
    .line 663
    iget-object v7, v12, Lz0/y;->b:Lr/t;

    .line 664
    .line 665
    const-wide/16 v8, 0x0

    .line 666
    .line 667
    iput-wide v8, v12, Lz0/y;->g:J

    .line 668
    .line 669
    iget-boolean v8, v12, Lz0/y;->d:Z

    .line 670
    .line 671
    if-eqz v8, :cond_1d

    .line 672
    .line 673
    invoke-virtual {v4, v3}, LT/K;->t(I)V

    .line 674
    .line 675
    .line 676
    const/4 v8, 0x3

    .line 677
    invoke-virtual {v4, v8}, LT/K;->i(I)I

    .line 678
    .line 679
    .line 680
    move-result v9

    .line 681
    int-to-long v8, v9

    .line 682
    const/16 v10, 0x1e

    .line 683
    .line 684
    shl-long/2addr v8, v10

    .line 685
    invoke-virtual {v4, v5}, LT/K;->t(I)V

    .line 686
    .line 687
    .line 688
    const/16 v11, 0xf

    .line 689
    .line 690
    invoke-virtual {v4, v11}, LT/K;->i(I)I

    .line 691
    .line 692
    .line 693
    move-result v13

    .line 694
    shl-int/2addr v13, v11

    .line 695
    int-to-long v13, v13

    .line 696
    or-long/2addr v8, v13

    .line 697
    invoke-virtual {v4, v5}, LT/K;->t(I)V

    .line 698
    .line 699
    .line 700
    invoke-virtual {v4, v11}, LT/K;->i(I)I

    .line 701
    .line 702
    .line 703
    move-result v13

    .line 704
    int-to-long v13, v13

    .line 705
    or-long/2addr v8, v13

    .line 706
    invoke-virtual {v4, v5}, LT/K;->t(I)V

    .line 707
    .line 708
    .line 709
    iget-boolean v13, v12, Lz0/y;->f:Z

    .line 710
    .line 711
    if-nez v13, :cond_1c

    .line 712
    .line 713
    iget-boolean v13, v12, Lz0/y;->e:Z

    .line 714
    .line 715
    if-eqz v13, :cond_1c

    .line 716
    .line 717
    invoke-virtual {v4, v3}, LT/K;->t(I)V

    .line 718
    .line 719
    .line 720
    const/4 v13, 0x3

    .line 721
    invoke-virtual {v4, v13}, LT/K;->i(I)I

    .line 722
    .line 723
    .line 724
    move-result v13

    .line 725
    int-to-long v13, v13

    .line 726
    shl-long/2addr v13, v10

    .line 727
    invoke-virtual {v4, v5}, LT/K;->t(I)V

    .line 728
    .line 729
    .line 730
    invoke-virtual {v4, v11}, LT/K;->i(I)I

    .line 731
    .line 732
    .line 733
    move-result v10

    .line 734
    shl-int/2addr v10, v11

    .line 735
    move-object v15, v7

    .line 736
    int-to-long v6, v10

    .line 737
    or-long/2addr v6, v13

    .line 738
    invoke-virtual {v4, v5}, LT/K;->t(I)V

    .line 739
    .line 740
    .line 741
    invoke-virtual {v4, v11}, LT/K;->i(I)I

    .line 742
    .line 743
    .line 744
    move-result v10

    .line 745
    int-to-long v10, v10

    .line 746
    or-long/2addr v6, v10

    .line 747
    invoke-virtual {v4, v5}, LT/K;->t(I)V

    .line 748
    .line 749
    .line 750
    invoke-virtual {v15, v6, v7}, Lr/t;->b(J)J

    .line 751
    .line 752
    .line 753
    iput-boolean v5, v12, Lz0/y;->f:Z

    .line 754
    .line 755
    goto :goto_9

    .line 756
    :cond_1c
    move-object v15, v7

    .line 757
    :goto_9
    invoke-virtual {v15, v8, v9}, Lr/t;->b(J)J

    .line 758
    .line 759
    .line 760
    move-result-wide v4

    .line 761
    iput-wide v4, v12, Lz0/y;->g:J

    .line 762
    .line 763
    :cond_1d
    iget-wide v4, v12, Lz0/y;->g:J

    .line 764
    .line 765
    invoke-interface {v1, v4, v5, v3}, Lz0/h;->e(JI)V

    .line 766
    .line 767
    .line 768
    invoke-interface {v1, v2}, Lz0/h;->c(Lr/o;)V

    .line 769
    .line 770
    .line 771
    const/4 v6, 0x0

    .line 772
    invoke-interface {v1, v6}, Lz0/h;->d(Z)V

    .line 773
    .line 774
    .line 775
    iget-object v1, v2, Lr/o;->a:[B

    .line 776
    .line 777
    array-length v1, v1

    .line 778
    invoke-virtual {v2, v1}, Lr/o;->F(I)V

    .line 779
    .line 780
    .line 781
    return v6
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method
