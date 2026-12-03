.class public final Lz0/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz0/h;


# instance fields
.field public final a:LC/p;

.field public b:Ljava/lang/String;

.field public c:LT/I;

.field public d:Lz0/q;

.field public e:Z

.field public final f:[Z

.field public final g:Lv/G;

.field public final h:Lv/G;

.field public final i:Lv/G;

.field public final j:Lv/G;

.field public final k:Lv/G;

.field public l:J

.field public m:J

.field public final n:Lr/o;


# direct methods
.method public constructor <init>(LC/p;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz0/r;->a:LC/p;

    .line 5
    .line 6
    const/4 p1, 0x3

    .line 7
    new-array p1, p1, [Z

    .line 8
    .line 9
    iput-object p1, p0, Lz0/r;->f:[Z

    .line 10
    .line 11
    new-instance p1, Lv/G;

    .line 12
    .line 13
    const/16 v0, 0x20

    .line 14
    .line 15
    invoke-direct {p1, v0}, Lv/G;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lz0/r;->g:Lv/G;

    .line 19
    .line 20
    new-instance p1, Lv/G;

    .line 21
    .line 22
    const/16 v0, 0x21

    .line 23
    .line 24
    invoke-direct {p1, v0}, Lv/G;-><init>(I)V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lz0/r;->h:Lv/G;

    .line 28
    .line 29
    new-instance p1, Lv/G;

    .line 30
    .line 31
    const/16 v0, 0x22

    .line 32
    .line 33
    invoke-direct {p1, v0}, Lv/G;-><init>(I)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Lz0/r;->i:Lv/G;

    .line 37
    .line 38
    new-instance p1, Lv/G;

    .line 39
    .line 40
    const/16 v0, 0x27

    .line 41
    .line 42
    invoke-direct {p1, v0}, Lv/G;-><init>(I)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Lz0/r;->j:Lv/G;

    .line 46
    .line 47
    new-instance p1, Lv/G;

    .line 48
    .line 49
    const/16 v0, 0x28

    .line 50
    .line 51
    invoke-direct {p1, v0}, Lv/G;-><init>(I)V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Lz0/r;->k:Lv/G;

    .line 55
    .line 56
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    iput-wide v0, p0, Lz0/r;->m:J

    .line 62
    .line 63
    new-instance p1, Lr/o;

    .line 64
    .line 65
    invoke-direct {p1}, Lr/o;-><init>()V

    .line 66
    .line 67
    .line 68
    iput-object p1, p0, Lz0/r;->n:Lr/o;

    .line 69
    .line 70
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lz0/r;->l:J

    .line 4
    .line 5
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    iput-wide v0, p0, Lz0/r;->m:J

    .line 11
    .line 12
    iget-object v0, p0, Lz0/r;->f:[Z

    .line 13
    .line 14
    invoke-static {v0}, Ls/o;->a([Z)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lz0/r;->g:Lv/G;

    .line 18
    .line 19
    invoke-virtual {v0}, Lv/G;->d()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lz0/r;->h:Lv/G;

    .line 23
    .line 24
    invoke-virtual {v0}, Lv/G;->d()V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lz0/r;->i:Lv/G;

    .line 28
    .line 29
    invoke-virtual {v0}, Lv/G;->d()V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lz0/r;->j:Lv/G;

    .line 33
    .line 34
    invoke-virtual {v0}, Lv/G;->d()V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lz0/r;->k:Lv/G;

    .line 38
    .line 39
    invoke-virtual {v0}, Lv/G;->d()V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lz0/r;->a:LC/p;

    .line 43
    .line 44
    iget-object v0, v0, LC/p;->l:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Ls/r;

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    invoke-virtual {v0, v1}, Ls/r;->b(I)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lz0/r;->d:Lz0/q;

    .line 53
    .line 54
    if-eqz v0, :cond_0

    .line 55
    .line 56
    iput-boolean v1, v0, Lz0/q;->f:Z

    .line 57
    .line 58
    iput-boolean v1, v0, Lz0/q;->g:Z

    .line 59
    .line 60
    iput-boolean v1, v0, Lz0/q;->h:Z

    .line 61
    .line 62
    iput-boolean v1, v0, Lz0/q;->i:Z

    .line 63
    .line 64
    iput-boolean v1, v0, Lz0/q;->j:Z

    .line 65
    .line 66
    :cond_0
    return-void
.end method

.method public final b([BII)V
    .locals 3

    .line 1
    iget-object v0, p0, Lz0/r;->d:Lz0/q;

    .line 2
    .line 3
    iget-boolean v1, v0, Lz0/q;->f:Z

    .line 4
    .line 5
    if-eqz v1, :cond_2

    .line 6
    .line 7
    add-int/lit8 v1, p2, 0x2

    .line 8
    .line 9
    iget v2, v0, Lz0/q;->d:I

    .line 10
    .line 11
    sub-int/2addr v1, v2

    .line 12
    if-ge v1, p3, :cond_1

    .line 13
    .line 14
    aget-byte v1, p1, v1

    .line 15
    .line 16
    and-int/lit16 v1, v1, 0x80

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v1, v2

    .line 24
    :goto_0
    iput-boolean v1, v0, Lz0/q;->g:Z

    .line 25
    .line 26
    iput-boolean v2, v0, Lz0/q;->f:Z

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    sub-int v1, p3, p2

    .line 30
    .line 31
    add-int/2addr v1, v2

    .line 32
    iput v1, v0, Lz0/q;->d:I

    .line 33
    .line 34
    :cond_2
    :goto_1
    iget-boolean v0, p0, Lz0/r;->e:Z

    .line 35
    .line 36
    if-nez v0, :cond_3

    .line 37
    .line 38
    iget-object v0, p0, Lz0/r;->g:Lv/G;

    .line 39
    .line 40
    invoke-virtual {v0, p1, p2, p3}, Lv/G;->a([BII)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lz0/r;->h:Lv/G;

    .line 44
    .line 45
    invoke-virtual {v0, p1, p2, p3}, Lv/G;->a([BII)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lz0/r;->i:Lv/G;

    .line 49
    .line 50
    invoke-virtual {v0, p1, p2, p3}, Lv/G;->a([BII)V

    .line 51
    .line 52
    .line 53
    :cond_3
    iget-object v0, p0, Lz0/r;->j:Lv/G;

    .line 54
    .line 55
    invoke-virtual {v0, p1, p2, p3}, Lv/G;->a([BII)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lz0/r;->k:Lv/G;

    .line 59
    .line 60
    invoke-virtual {v0, p1, p2, p3}, Lv/G;->a([BII)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final c(Lr/o;)V
    .locals 35

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lz0/r;->c:LT/I;

    .line 6
    .line 7
    invoke-static {v2}, Lr/k;->h(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    sget v2, Lr/w;->a:I

    .line 11
    .line 12
    :goto_0
    invoke-virtual {v1}, Lr/o;->a()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-lez v2, :cond_19

    .line 17
    .line 18
    iget v2, v1, Lr/o;->b:I

    .line 19
    .line 20
    iget v3, v1, Lr/o;->c:I

    .line 21
    .line 22
    iget-object v4, v1, Lr/o;->a:[B

    .line 23
    .line 24
    iget-wide v5, v0, Lz0/r;->l:J

    .line 25
    .line 26
    invoke-virtual {v1}, Lr/o;->a()I

    .line 27
    .line 28
    .line 29
    move-result v7

    .line 30
    int-to-long v7, v7

    .line 31
    add-long/2addr v5, v7

    .line 32
    iput-wide v5, v0, Lz0/r;->l:J

    .line 33
    .line 34
    iget-object v5, v0, Lz0/r;->c:LT/I;

    .line 35
    .line 36
    invoke-virtual {v1}, Lr/o;->a()I

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    const/4 v7, 0x0

    .line 41
    invoke-interface {v5, v1, v6, v7}, LT/I;->c(Lr/o;II)V

    .line 42
    .line 43
    .line 44
    :goto_1
    if-ge v2, v3, :cond_18

    .line 45
    .line 46
    iget-object v5, v0, Lz0/r;->f:[Z

    .line 47
    .line 48
    invoke-static {v4, v2, v3, v5}, Ls/o;->b([BII[Z)I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-ne v5, v3, :cond_0

    .line 53
    .line 54
    invoke-virtual {v0, v4, v2, v3}, Lz0/r;->b([BII)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_0
    add-int/lit8 v6, v5, 0x3

    .line 59
    .line 60
    aget-byte v8, v4, v6

    .line 61
    .line 62
    and-int/lit8 v8, v8, 0x7e

    .line 63
    .line 64
    const/4 v9, 0x1

    .line 65
    shr-int/2addr v8, v9

    .line 66
    sub-int v10, v5, v2

    .line 67
    .line 68
    if-lez v10, :cond_1

    .line 69
    .line 70
    invoke-virtual {v0, v4, v2, v5}, Lz0/r;->b([BII)V

    .line 71
    .line 72
    .line 73
    :cond_1
    sub-int v2, v3, v5

    .line 74
    .line 75
    iget-wide v11, v0, Lz0/r;->l:J

    .line 76
    .line 77
    int-to-long v13, v2

    .line 78
    sub-long/2addr v11, v13

    .line 79
    if-gez v10, :cond_2

    .line 80
    .line 81
    neg-int v5, v10

    .line 82
    goto :goto_2

    .line 83
    :cond_2
    move v5, v7

    .line 84
    :goto_2
    iget-wide v13, v0, Lz0/r;->m:J

    .line 85
    .line 86
    iget-object v10, v0, Lz0/r;->a:LC/p;

    .line 87
    .line 88
    iget-object v10, v10, LC/p;->l:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v10, Ls/r;

    .line 91
    .line 92
    iget-object v15, v0, Lz0/r;->d:Lz0/q;

    .line 93
    .line 94
    iget-boolean v9, v0, Lz0/r;->e:Z

    .line 95
    .line 96
    iget-boolean v7, v15, Lz0/q;->j:Z

    .line 97
    .line 98
    if-eqz v7, :cond_4

    .line 99
    .line 100
    iget-boolean v7, v15, Lz0/q;->g:Z

    .line 101
    .line 102
    if-eqz v7, :cond_4

    .line 103
    .line 104
    iget-boolean v7, v15, Lz0/q;->c:Z

    .line 105
    .line 106
    iput-boolean v7, v15, Lz0/q;->m:Z

    .line 107
    .line 108
    const/4 v7, 0x0

    .line 109
    iput-boolean v7, v15, Lz0/q;->j:Z

    .line 110
    .line 111
    :cond_3
    move v7, v3

    .line 112
    move-object v9, v4

    .line 113
    goto :goto_4

    .line 114
    :cond_4
    iget-boolean v7, v15, Lz0/q;->h:Z

    .line 115
    .line 116
    if-nez v7, :cond_5

    .line 117
    .line 118
    iget-boolean v7, v15, Lz0/q;->g:Z

    .line 119
    .line 120
    if-eqz v7, :cond_3

    .line 121
    .line 122
    :cond_5
    if-eqz v9, :cond_6

    .line 123
    .line 124
    iget-boolean v7, v15, Lz0/q;->i:Z

    .line 125
    .line 126
    if-eqz v7, :cond_6

    .line 127
    .line 128
    move v7, v3

    .line 129
    move-object v9, v4

    .line 130
    iget-wide v3, v15, Lz0/q;->b:J

    .line 131
    .line 132
    sub-long v3, v11, v3

    .line 133
    .line 134
    long-to-int v3, v3

    .line 135
    add-int/2addr v3, v2

    .line 136
    invoke-virtual {v15, v3}, Lz0/q;->a(I)V

    .line 137
    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_6
    move v7, v3

    .line 141
    move-object v9, v4

    .line 142
    :goto_3
    iget-wide v3, v15, Lz0/q;->b:J

    .line 143
    .line 144
    iput-wide v3, v15, Lz0/q;->k:J

    .line 145
    .line 146
    iget-wide v3, v15, Lz0/q;->e:J

    .line 147
    .line 148
    iput-wide v3, v15, Lz0/q;->l:J

    .line 149
    .line 150
    iget-boolean v3, v15, Lz0/q;->c:Z

    .line 151
    .line 152
    iput-boolean v3, v15, Lz0/q;->m:Z

    .line 153
    .line 154
    const/4 v3, 0x1

    .line 155
    iput-boolean v3, v15, Lz0/q;->i:Z

    .line 156
    .line 157
    :goto_4
    iget-boolean v3, v0, Lz0/r;->e:Z

    .line 158
    .line 159
    iget-object v4, v0, Lz0/r;->g:Lv/G;

    .line 160
    .line 161
    iget-object v15, v0, Lz0/r;->h:Lv/G;

    .line 162
    .line 163
    iget-object v1, v0, Lz0/r;->i:Lv/G;

    .line 164
    .line 165
    if-nez v3, :cond_a

    .line 166
    .line 167
    invoke-virtual {v4, v5}, Lv/G;->b(I)Z

    .line 168
    .line 169
    .line 170
    invoke-virtual {v15, v5}, Lv/G;->b(I)Z

    .line 171
    .line 172
    .line 173
    invoke-virtual {v1, v5}, Lv/G;->b(I)Z

    .line 174
    .line 175
    .line 176
    iget-boolean v3, v4, Lv/G;->c:Z

    .line 177
    .line 178
    if-eqz v3, :cond_a

    .line 179
    .line 180
    iget-boolean v3, v15, Lv/G;->c:Z

    .line 181
    .line 182
    if-eqz v3, :cond_a

    .line 183
    .line 184
    iget-boolean v3, v1, Lv/G;->c:Z

    .line 185
    .line 186
    if-eqz v3, :cond_a

    .line 187
    .line 188
    iget-object v3, v0, Lz0/r;->b:Ljava/lang/String;

    .line 189
    .line 190
    move/from16 v16, v6

    .line 191
    .line 192
    iget v6, v4, Lv/G;->d:I

    .line 193
    .line 194
    move/from16 v17, v7

    .line 195
    .line 196
    iget v7, v15, Lv/G;->d:I

    .line 197
    .line 198
    add-int/2addr v7, v6

    .line 199
    move/from16 v18, v7

    .line 200
    .line 201
    iget v7, v1, Lv/G;->d:I

    .line 202
    .line 203
    add-int v7, v18, v7

    .line 204
    .line 205
    new-array v7, v7, [B

    .line 206
    .line 207
    move-object/from16 v18, v9

    .line 208
    .line 209
    iget-object v9, v4, Lv/G;->e:Ljava/lang/Object;

    .line 210
    .line 211
    check-cast v9, [B

    .line 212
    .line 213
    move/from16 v19, v2

    .line 214
    .line 215
    const/4 v2, 0x0

    .line 216
    invoke-static {v9, v2, v7, v2, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 217
    .line 218
    .line 219
    iget-object v6, v15, Lv/G;->e:Ljava/lang/Object;

    .line 220
    .line 221
    check-cast v6, [B

    .line 222
    .line 223
    iget v9, v4, Lv/G;->d:I

    .line 224
    .line 225
    move/from16 v20, v8

    .line 226
    .line 227
    iget v8, v15, Lv/G;->d:I

    .line 228
    .line 229
    invoke-static {v6, v2, v7, v9, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 230
    .line 231
    .line 232
    iget-object v6, v1, Lv/G;->e:Ljava/lang/Object;

    .line 233
    .line 234
    check-cast v6, [B

    .line 235
    .line 236
    iget v8, v4, Lv/G;->d:I

    .line 237
    .line 238
    iget v9, v15, Lv/G;->d:I

    .line 239
    .line 240
    add-int/2addr v8, v9

    .line 241
    iget v9, v1, Lv/G;->d:I

    .line 242
    .line 243
    invoke-static {v6, v2, v7, v8, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 244
    .line 245
    .line 246
    iget-object v2, v15, Lv/G;->e:Ljava/lang/Object;

    .line 247
    .line 248
    check-cast v2, [B

    .line 249
    .line 250
    iget v6, v15, Lv/G;->d:I

    .line 251
    .line 252
    const/4 v8, 0x3

    .line 253
    const/4 v9, 0x0

    .line 254
    invoke-static {v2, v8, v6, v9}, Ls/o;->g([BIILL/T;)Ls/k;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    iget-object v6, v2, Ls/k;->a:Ls/h;

    .line 259
    .line 260
    if-eqz v6, :cond_7

    .line 261
    .line 262
    iget v8, v6, Ls/h;->a:I

    .line 263
    .line 264
    iget-boolean v9, v6, Ls/h;->b:Z

    .line 265
    .line 266
    move-object/from16 v27, v7

    .line 267
    .line 268
    iget v7, v6, Ls/h;->c:I

    .line 269
    .line 270
    move/from16 v23, v7

    .line 271
    .line 272
    iget v7, v6, Ls/h;->d:I

    .line 273
    .line 274
    move/from16 v24, v7

    .line 275
    .line 276
    iget-object v7, v6, Ls/h;->e:[I

    .line 277
    .line 278
    iget v6, v6, Ls/h;->f:I

    .line 279
    .line 280
    move/from16 v26, v6

    .line 281
    .line 282
    move-object/from16 v25, v7

    .line 283
    .line 284
    move/from16 v21, v8

    .line 285
    .line 286
    move/from16 v22, v9

    .line 287
    .line 288
    invoke-static/range {v21 .. v26}, Lr/a;->b(IZII[II)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v9

    .line 292
    goto :goto_5

    .line 293
    :cond_7
    move-object/from16 v27, v7

    .line 294
    .line 295
    :goto_5
    new-instance v6, Lo/m;

    .line 296
    .line 297
    invoke-direct {v6}, Lo/m;-><init>()V

    .line 298
    .line 299
    .line 300
    iput-object v3, v6, Lo/m;->a:Ljava/lang/String;

    .line 301
    .line 302
    const-string v3, "video/hevc"

    .line 303
    .line 304
    invoke-static {v3}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v3

    .line 308
    iput-object v3, v6, Lo/m;->m:Ljava/lang/String;

    .line 309
    .line 310
    iput-object v9, v6, Lo/m;->j:Ljava/lang/String;

    .line 311
    .line 312
    iget v3, v2, Ls/k;->d:I

    .line 313
    .line 314
    iput v3, v6, Lo/m;->t:I

    .line 315
    .line 316
    iget v3, v2, Ls/k;->e:I

    .line 317
    .line 318
    iput v3, v6, Lo/m;->u:I

    .line 319
    .line 320
    iget v3, v2, Ls/k;->h:I

    .line 321
    .line 322
    iget v7, v2, Ls/k;->i:I

    .line 323
    .line 324
    iget v8, v2, Ls/k;->j:I

    .line 325
    .line 326
    iget v9, v2, Ls/k;->b:I

    .line 327
    .line 328
    add-int/lit8 v32, v9, 0x8

    .line 329
    .line 330
    iget v9, v2, Ls/k;->c:I

    .line 331
    .line 332
    add-int/lit8 v33, v9, 0x8

    .line 333
    .line 334
    new-instance v28, Lo/f;

    .line 335
    .line 336
    const/16 v34, 0x0

    .line 337
    .line 338
    move/from16 v29, v3

    .line 339
    .line 340
    move/from16 v30, v7

    .line 341
    .line 342
    move/from16 v31, v8

    .line 343
    .line 344
    invoke-direct/range {v28 .. v34}, Lo/f;-><init>(IIIII[B)V

    .line 345
    .line 346
    .line 347
    move-object/from16 v3, v28

    .line 348
    .line 349
    iput-object v3, v6, Lo/m;->A:Lo/f;

    .line 350
    .line 351
    iget v3, v2, Ls/k;->f:F

    .line 352
    .line 353
    iput v3, v6, Lo/m;->x:F

    .line 354
    .line 355
    iget v2, v2, Ls/k;->g:I

    .line 356
    .line 357
    iput v2, v6, Lo/m;->o:I

    .line 358
    .line 359
    invoke-static/range {v27 .. v27}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 360
    .line 361
    .line 362
    move-result-object v2

    .line 363
    iput-object v2, v6, Lo/m;->p:Ljava/util/List;

    .line 364
    .line 365
    new-instance v2, Lo/n;

    .line 366
    .line 367
    invoke-direct {v2, v6}, Lo/n;-><init>(Lo/m;)V

    .line 368
    .line 369
    .line 370
    iget-object v3, v0, Lz0/r;->c:LT/I;

    .line 371
    .line 372
    invoke-interface {v3, v2}, LT/I;->a(Lo/n;)V

    .line 373
    .line 374
    .line 375
    const/4 v3, -0x1

    .line 376
    iget v2, v2, Lo/n;->p:I

    .line 377
    .line 378
    if-eq v2, v3, :cond_9

    .line 379
    .line 380
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 381
    .line 382
    .line 383
    if-ltz v2, :cond_8

    .line 384
    .line 385
    const/4 v3, 0x1

    .line 386
    goto :goto_6

    .line 387
    :cond_8
    const/4 v3, 0x0

    .line 388
    :goto_6
    invoke-static {v3}, Lr/k;->g(Z)V

    .line 389
    .line 390
    .line 391
    iput v2, v10, Ls/r;->e:I

    .line 392
    .line 393
    invoke-virtual {v10, v2}, Ls/r;->b(I)V

    .line 394
    .line 395
    .line 396
    const/4 v3, 0x1

    .line 397
    iput-boolean v3, v0, Lz0/r;->e:Z

    .line 398
    .line 399
    goto :goto_7

    .line 400
    :cond_9
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 401
    .line 402
    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 403
    .line 404
    .line 405
    throw v1

    .line 406
    :cond_a
    move/from16 v19, v2

    .line 407
    .line 408
    move/from16 v16, v6

    .line 409
    .line 410
    move/from16 v17, v7

    .line 411
    .line 412
    move/from16 v20, v8

    .line 413
    .line 414
    move-object/from16 v18, v9

    .line 415
    .line 416
    :goto_7
    iget-object v2, v0, Lz0/r;->j:Lv/G;

    .line 417
    .line 418
    invoke-virtual {v2, v5}, Lv/G;->b(I)Z

    .line 419
    .line 420
    .line 421
    move-result v3

    .line 422
    const/4 v6, 0x5

    .line 423
    iget-object v7, v0, Lz0/r;->n:Lr/o;

    .line 424
    .line 425
    if-eqz v3, :cond_b

    .line 426
    .line 427
    iget-object v3, v2, Lv/G;->e:Ljava/lang/Object;

    .line 428
    .line 429
    check-cast v3, [B

    .line 430
    .line 431
    iget v8, v2, Lv/G;->d:I

    .line 432
    .line 433
    invoke-static {v3, v8}, Ls/o;->k([BI)I

    .line 434
    .line 435
    .line 436
    move-result v3

    .line 437
    iget-object v8, v2, Lv/G;->e:Ljava/lang/Object;

    .line 438
    .line 439
    check-cast v8, [B

    .line 440
    .line 441
    invoke-virtual {v7, v8, v3}, Lr/o;->E([BI)V

    .line 442
    .line 443
    .line 444
    invoke-virtual {v7, v6}, Lr/o;->H(I)V

    .line 445
    .line 446
    .line 447
    invoke-virtual {v10, v13, v14, v7}, Ls/r;->a(JLr/o;)V

    .line 448
    .line 449
    .line 450
    :cond_b
    iget-object v3, v0, Lz0/r;->k:Lv/G;

    .line 451
    .line 452
    invoke-virtual {v3, v5}, Lv/G;->b(I)Z

    .line 453
    .line 454
    .line 455
    move-result v5

    .line 456
    if-eqz v5, :cond_c

    .line 457
    .line 458
    iget-object v5, v3, Lv/G;->e:Ljava/lang/Object;

    .line 459
    .line 460
    check-cast v5, [B

    .line 461
    .line 462
    iget v8, v3, Lv/G;->d:I

    .line 463
    .line 464
    invoke-static {v5, v8}, Ls/o;->k([BI)I

    .line 465
    .line 466
    .line 467
    move-result v5

    .line 468
    iget-object v8, v3, Lv/G;->e:Ljava/lang/Object;

    .line 469
    .line 470
    check-cast v8, [B

    .line 471
    .line 472
    invoke-virtual {v7, v8, v5}, Lr/o;->E([BI)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {v7, v6}, Lr/o;->H(I)V

    .line 476
    .line 477
    .line 478
    invoke-virtual {v10, v13, v14, v7}, Ls/r;->a(JLr/o;)V

    .line 479
    .line 480
    .line 481
    :cond_c
    iget-wide v5, v0, Lz0/r;->m:J

    .line 482
    .line 483
    iget-object v7, v0, Lz0/r;->d:Lz0/q;

    .line 484
    .line 485
    iget-boolean v8, v0, Lz0/r;->e:Z

    .line 486
    .line 487
    const/4 v9, 0x0

    .line 488
    iput-boolean v9, v7, Lz0/q;->g:Z

    .line 489
    .line 490
    iput-boolean v9, v7, Lz0/q;->h:Z

    .line 491
    .line 492
    iput-wide v5, v7, Lz0/q;->e:J

    .line 493
    .line 494
    iput v9, v7, Lz0/q;->d:I

    .line 495
    .line 496
    iput-wide v11, v7, Lz0/q;->b:J

    .line 497
    .line 498
    const/16 v5, 0x20

    .line 499
    .line 500
    move/from16 v6, v20

    .line 501
    .line 502
    if-lt v6, v5, :cond_d

    .line 503
    .line 504
    const/16 v9, 0x28

    .line 505
    .line 506
    if-ne v6, v9, :cond_e

    .line 507
    .line 508
    :cond_d
    const/4 v8, 0x1

    .line 509
    const/4 v9, 0x0

    .line 510
    goto :goto_9

    .line 511
    :cond_e
    iget-boolean v9, v7, Lz0/q;->i:Z

    .line 512
    .line 513
    if-eqz v9, :cond_10

    .line 514
    .line 515
    iget-boolean v9, v7, Lz0/q;->j:Z

    .line 516
    .line 517
    if-nez v9, :cond_10

    .line 518
    .line 519
    if-eqz v8, :cond_f

    .line 520
    .line 521
    move/from16 v8, v19

    .line 522
    .line 523
    invoke-virtual {v7, v8}, Lz0/q;->a(I)V

    .line 524
    .line 525
    .line 526
    :cond_f
    const/4 v9, 0x0

    .line 527
    iput-boolean v9, v7, Lz0/q;->i:Z

    .line 528
    .line 529
    goto :goto_8

    .line 530
    :cond_10
    const/4 v9, 0x0

    .line 531
    :goto_8
    if-gt v5, v6, :cond_11

    .line 532
    .line 533
    const/16 v5, 0x23

    .line 534
    .line 535
    if-le v6, v5, :cond_12

    .line 536
    .line 537
    :cond_11
    const/16 v5, 0x27

    .line 538
    .line 539
    if-ne v6, v5, :cond_13

    .line 540
    .line 541
    :cond_12
    iget-boolean v5, v7, Lz0/q;->j:Z

    .line 542
    .line 543
    const/4 v8, 0x1

    .line 544
    xor-int/2addr v5, v8

    .line 545
    iput-boolean v5, v7, Lz0/q;->h:Z

    .line 546
    .line 547
    iput-boolean v8, v7, Lz0/q;->j:Z

    .line 548
    .line 549
    goto :goto_9

    .line 550
    :cond_13
    const/4 v8, 0x1

    .line 551
    :goto_9
    const/16 v5, 0x10

    .line 552
    .line 553
    if-lt v6, v5, :cond_14

    .line 554
    .line 555
    const/16 v5, 0x15

    .line 556
    .line 557
    if-gt v6, v5, :cond_14

    .line 558
    .line 559
    move v5, v8

    .line 560
    goto :goto_a

    .line 561
    :cond_14
    move v5, v9

    .line 562
    :goto_a
    iput-boolean v5, v7, Lz0/q;->c:Z

    .line 563
    .line 564
    if-nez v5, :cond_16

    .line 565
    .line 566
    const/16 v5, 0x9

    .line 567
    .line 568
    if-gt v6, v5, :cond_15

    .line 569
    .line 570
    goto :goto_b

    .line 571
    :cond_15
    move v8, v9

    .line 572
    :cond_16
    :goto_b
    iput-boolean v8, v7, Lz0/q;->f:Z

    .line 573
    .line 574
    iget-boolean v5, v0, Lz0/r;->e:Z

    .line 575
    .line 576
    if-nez v5, :cond_17

    .line 577
    .line 578
    invoke-virtual {v4, v6}, Lv/G;->e(I)V

    .line 579
    .line 580
    .line 581
    invoke-virtual {v15, v6}, Lv/G;->e(I)V

    .line 582
    .line 583
    .line 584
    invoke-virtual {v1, v6}, Lv/G;->e(I)V

    .line 585
    .line 586
    .line 587
    :cond_17
    invoke-virtual {v2, v6}, Lv/G;->e(I)V

    .line 588
    .line 589
    .line 590
    invoke-virtual {v3, v6}, Lv/G;->e(I)V

    .line 591
    .line 592
    .line 593
    move-object/from16 v1, p1

    .line 594
    .line 595
    move v7, v9

    .line 596
    move/from16 v2, v16

    .line 597
    .line 598
    move/from16 v3, v17

    .line 599
    .line 600
    move-object/from16 v4, v18

    .line 601
    .line 602
    goto/16 :goto_1

    .line 603
    .line 604
    :cond_18
    move-object/from16 v1, p1

    .line 605
    .line 606
    goto/16 :goto_0

    .line 607
    .line 608
    :cond_19
    return-void
.end method

.method public final d(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lz0/r;->c:LT/I;

    .line 2
    .line 3
    invoke-static {v0}, Lr/k;->h(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget v0, Lr/w;->a:I

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lz0/r;->a:LC/p;

    .line 11
    .line 12
    iget-object p1, p1, LC/p;->l:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p1, Ls/r;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p1, v0}, Ls/r;->b(I)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lz0/r;->d:Lz0/q;

    .line 21
    .line 22
    iget-wide v1, p0, Lz0/r;->l:J

    .line 23
    .line 24
    iget-boolean v3, p1, Lz0/q;->c:Z

    .line 25
    .line 26
    iput-boolean v3, p1, Lz0/q;->m:Z

    .line 27
    .line 28
    iget-wide v3, p1, Lz0/q;->b:J

    .line 29
    .line 30
    sub-long v3, v1, v3

    .line 31
    .line 32
    long-to-int v3, v3

    .line 33
    invoke-virtual {p1, v3}, Lz0/q;->a(I)V

    .line 34
    .line 35
    .line 36
    iget-wide v3, p1, Lz0/q;->b:J

    .line 37
    .line 38
    iput-wide v3, p1, Lz0/q;->k:J

    .line 39
    .line 40
    iput-wide v1, p1, Lz0/q;->b:J

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Lz0/q;->a(I)V

    .line 43
    .line 44
    .line 45
    iput-boolean v0, p1, Lz0/q;->i:Z

    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method public final e(JI)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lz0/r;->m:J

    .line 2
    .line 3
    return-void
.end method

.method public final f(LT/q;Lz0/E;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Lz0/E;->a()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Lz0/E;->b()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p2, Lz0/E;->e:Ljava/lang/String;

    .line 8
    .line 9
    iput-object v0, p0, Lz0/r;->b:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p2}, Lz0/E;->b()V

    .line 12
    .line 13
    .line 14
    iget v0, p2, Lz0/E;->d:I

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    invoke-interface {p1, v0, v1}, LT/q;->E(II)LT/I;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lz0/r;->c:LT/I;

    .line 22
    .line 23
    new-instance v1, Lz0/q;

    .line 24
    .line 25
    invoke-direct {v1, v0}, Lz0/q;-><init>(LT/I;)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lz0/r;->d:Lz0/q;

    .line 29
    .line 30
    iget-object v0, p0, Lz0/r;->a:LC/p;

    .line 31
    .line 32
    invoke-virtual {v0, p1, p2}, LC/p;->i(LT/q;Lz0/E;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
