.class public final Lo0/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT/o;


# instance fields
.field public a:LT/q;

.field public b:Lo0/i;

.field public c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final a(JJ)V
    .locals 6

    .line 1
    iget-object v0, p0, Lo0/d;->b:Lo0/i;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, v0, Lo0/i;->a:Lo0/e;

    .line 6
    .line 7
    iget-object v2, v1, Lo0/e;->m:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Lo0/f;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    iput v3, v2, Lo0/f;->a:I

    .line 13
    .line 14
    const-wide/16 v4, 0x0

    .line 15
    .line 16
    iput-wide v4, v2, Lo0/f;->b:J

    .line 17
    .line 18
    iput v3, v2, Lo0/f;->c:I

    .line 19
    .line 20
    iput v3, v2, Lo0/f;->d:I

    .line 21
    .line 22
    iput v3, v2, Lo0/f;->e:I

    .line 23
    .line 24
    iget-object v2, v1, Lo0/e;->n:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v2, Lr/o;

    .line 27
    .line 28
    invoke-virtual {v2, v3}, Lr/o;->D(I)V

    .line 29
    .line 30
    .line 31
    const/4 v2, -0x1

    .line 32
    iput v2, v1, Lo0/e;->j:I

    .line 33
    .line 34
    iput-boolean v3, v1, Lo0/e;->l:Z

    .line 35
    .line 36
    cmp-long p1, p1, v4

    .line 37
    .line 38
    if-nez p1, :cond_0

    .line 39
    .line 40
    iget-boolean p1, v0, Lo0/i;->l:Z

    .line 41
    .line 42
    xor-int/lit8 p1, p1, 0x1

    .line 43
    .line 44
    invoke-virtual {v0, p1}, Lo0/i;->d(Z)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_0
    iget p1, v0, Lo0/i;->h:I

    .line 49
    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    iget p1, v0, Lo0/i;->i:I

    .line 53
    .line 54
    int-to-long p1, p1

    .line 55
    mul-long/2addr p1, p3

    .line 56
    const-wide/32 p3, 0xf4240

    .line 57
    .line 58
    .line 59
    div-long/2addr p1, p3

    .line 60
    iput-wide p1, v0, Lo0/i;->e:J

    .line 61
    .line 62
    iget-object p3, v0, Lo0/i;->d:Lo0/g;

    .line 63
    .line 64
    sget p4, Lr/w;->a:I

    .line 65
    .line 66
    invoke-interface {p3, p1, p2}, Lo0/g;->f(J)V

    .line 67
    .line 68
    .line 69
    const/4 p1, 0x2

    .line 70
    iput p1, v0, Lo0/i;->h:I

    .line 71
    .line 72
    :cond_1
    return-void
.end method

.method public final b(LT/p;)Z
    .locals 8

    .line 1
    new-instance v0, Lo0/f;

    .line 2
    .line 3
    invoke-direct {v0}, Lo0/f;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, p1, v1}, Lo0/f;->a(LT/p;Z)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    if-eqz v2, :cond_3

    .line 13
    .line 14
    iget v2, v0, Lo0/f;->a:I

    .line 15
    .line 16
    const/4 v4, 0x2

    .line 17
    and-int/2addr v2, v4

    .line 18
    if-eq v2, v4, :cond_0

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_0
    iget v0, v0, Lo0/f;->e:I

    .line 22
    .line 23
    const/16 v2, 0x8

    .line 24
    .line 25
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    new-instance v2, Lr/o;

    .line 30
    .line 31
    invoke-direct {v2, v0}, Lr/o;-><init>(I)V

    .line 32
    .line 33
    .line 34
    iget-object v4, v2, Lr/o;->a:[B

    .line 35
    .line 36
    invoke-interface {p1, v4, v3, v0}, LT/p;->B([BII)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v3}, Lr/o;->G(I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2}, Lr/o;->a()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    const/4 v0, 0x5

    .line 47
    if-lt p1, v0, :cond_1

    .line 48
    .line 49
    invoke-virtual {v2}, Lr/o;->u()I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    const/16 v0, 0x7f

    .line 54
    .line 55
    if-ne p1, v0, :cond_1

    .line 56
    .line 57
    invoke-virtual {v2}, Lr/o;->w()J

    .line 58
    .line 59
    .line 60
    move-result-wide v4

    .line 61
    const-wide/32 v6, 0x464c4143

    .line 62
    .line 63
    .line 64
    cmp-long p1, v4, v6

    .line 65
    .line 66
    if-nez p1, :cond_1

    .line 67
    .line 68
    new-instance p1, Lo0/c;

    .line 69
    .line 70
    invoke-direct {p1}, Lo0/i;-><init>()V

    .line 71
    .line 72
    .line 73
    iput-object p1, p0, Lo0/d;->b:Lo0/i;

    .line 74
    .line 75
    return v1

    .line 76
    :cond_1
    invoke-virtual {v2, v3}, Lr/o;->G(I)V

    .line 77
    .line 78
    .line 79
    :try_start_0
    invoke-static {v1, v2, v1}, LT/b;->z(ILr/o;Z)Z

    .line 80
    .line 81
    .line 82
    move-result p1
    :try_end_0
    .catch Lo/D; {:try_start_0 .. :try_end_0} :catch_0

    .line 83
    goto :goto_0

    .line 84
    :catch_0
    move p1, v3

    .line 85
    :goto_0
    if-eqz p1, :cond_2

    .line 86
    .line 87
    new-instance p1, Lo0/k;

    .line 88
    .line 89
    invoke-direct {p1}, Lo0/i;-><init>()V

    .line 90
    .line 91
    .line 92
    iput-object p1, p0, Lo0/d;->b:Lo0/i;

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_2
    invoke-virtual {v2, v3}, Lr/o;->G(I)V

    .line 96
    .line 97
    .line 98
    sget-object p1, Lo0/h;->o:[B

    .line 99
    .line 100
    invoke-static {v2, p1}, Lo0/h;->e(Lr/o;[B)Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-eqz p1, :cond_3

    .line 105
    .line 106
    new-instance p1, Lo0/h;

    .line 107
    .line 108
    invoke-direct {p1}, Lo0/i;-><init>()V

    .line 109
    .line 110
    .line 111
    iput-object p1, p0, Lo0/d;->b:Lo0/i;

    .line 112
    .line 113
    :goto_1
    return v1

    .line 114
    :cond_3
    :goto_2
    return v3
.end method

.method public final c(LT/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo0/d;->a:LT/q;

    .line 2
    .line 3
    return-void
.end method

.method public final g(LT/p;)Z
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Lo0/d;->b(LT/p;)Z

    .line 2
    .line 3
    .line 4
    move-result p1
    :try_end_0
    .catch Lo/D; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return p1

    .line 6
    :catch_0
    const/4 p1, 0x0

    .line 7
    return p1
.end method

.method public final i(LT/p;LT/s;)I
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lo0/d;->a:LT/q;

    .line 6
    .line 7
    invoke-static {v2}, Lr/k;->h(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, v0, Lo0/d;->b:Lo0/i;

    .line 11
    .line 12
    if-nez v2, :cond_1

    .line 13
    .line 14
    invoke-virtual/range {p0 .. p1}, Lo0/d;->b(LT/p;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-interface {v1}, LT/p;->o()V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const-string v1, "Failed to determine bitstream type"

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-static {v2, v1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    throw v1

    .line 32
    :cond_1
    :goto_0
    iget-boolean v2, v0, Lo0/d;->c:Z

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    const/4 v4, 0x1

    .line 36
    if-nez v2, :cond_2

    .line 37
    .line 38
    iget-object v2, v0, Lo0/d;->a:LT/q;

    .line 39
    .line 40
    invoke-interface {v2, v3, v4}, LT/q;->E(II)LT/I;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    iget-object v5, v0, Lo0/d;->a:LT/q;

    .line 45
    .line 46
    invoke-interface {v5}, LT/q;->k()V

    .line 47
    .line 48
    .line 49
    iget-object v5, v0, Lo0/d;->b:Lo0/i;

    .line 50
    .line 51
    iget-object v6, v0, Lo0/d;->a:LT/q;

    .line 52
    .line 53
    iput-object v6, v5, Lo0/i;->c:LT/q;

    .line 54
    .line 55
    iput-object v2, v5, Lo0/i;->b:LT/I;

    .line 56
    .line 57
    invoke-virtual {v5, v4}, Lo0/i;->d(Z)V

    .line 58
    .line 59
    .line 60
    iput-boolean v4, v0, Lo0/d;->c:Z

    .line 61
    .line 62
    :cond_2
    iget-object v8, v0, Lo0/d;->b:Lo0/i;

    .line 63
    .line 64
    iget-object v2, v8, Lo0/i;->a:Lo0/e;

    .line 65
    .line 66
    iget-object v5, v8, Lo0/i;->b:LT/I;

    .line 67
    .line 68
    invoke-static {v5}, Lr/k;->h(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    sget v5, Lr/w;->a:I

    .line 72
    .line 73
    iget v5, v8, Lo0/i;->h:I

    .line 74
    .line 75
    const/4 v6, 0x2

    .line 76
    const-wide/16 v9, -0x1

    .line 77
    .line 78
    const/4 v7, -0x1

    .line 79
    const/4 v11, 0x3

    .line 80
    if-eqz v5, :cond_c

    .line 81
    .line 82
    if-eq v5, v4, :cond_b

    .line 83
    .line 84
    if-eq v5, v6, :cond_4

    .line 85
    .line 86
    if-ne v5, v11, :cond_3

    .line 87
    .line 88
    return v7

    .line 89
    :cond_3
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 90
    .line 91
    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 92
    .line 93
    .line 94
    throw v1

    .line 95
    :cond_4
    iget-object v5, v8, Lo0/i;->d:Lo0/g;

    .line 96
    .line 97
    invoke-interface {v5, v1}, Lo0/g;->e(LT/p;)J

    .line 98
    .line 99
    .line 100
    move-result-wide v5

    .line 101
    const-wide/16 v12, 0x0

    .line 102
    .line 103
    cmp-long v14, v5, v12

    .line 104
    .line 105
    if-ltz v14, :cond_5

    .line 106
    .line 107
    move-object/from16 v14, p2

    .line 108
    .line 109
    iput-wide v5, v14, LT/s;->a:J

    .line 110
    .line 111
    return v4

    .line 112
    :cond_5
    cmp-long v14, v5, v9

    .line 113
    .line 114
    if-gez v14, :cond_6

    .line 115
    .line 116
    const-wide/16 v14, 0x2

    .line 117
    .line 118
    add-long/2addr v5, v14

    .line 119
    neg-long v5, v5

    .line 120
    invoke-virtual {v8, v5, v6}, Lo0/i;->a(J)V

    .line 121
    .line 122
    .line 123
    :cond_6
    iget-boolean v5, v8, Lo0/i;->l:Z

    .line 124
    .line 125
    if-nez v5, :cond_7

    .line 126
    .line 127
    iget-object v5, v8, Lo0/i;->d:Lo0/g;

    .line 128
    .line 129
    invoke-interface {v5}, Lo0/g;->b()LT/C;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    invoke-static {v5}, Lr/k;->h(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    iget-object v6, v8, Lo0/i;->c:LT/q;

    .line 137
    .line 138
    invoke-interface {v6, v5}, LT/q;->s(LT/C;)V

    .line 139
    .line 140
    .line 141
    iput-boolean v4, v8, Lo0/i;->l:Z

    .line 142
    .line 143
    :cond_7
    iget-wide v4, v8, Lo0/i;->k:J

    .line 144
    .line 145
    cmp-long v4, v4, v12

    .line 146
    .line 147
    if-gtz v4, :cond_9

    .line 148
    .line 149
    invoke-virtual {v2, v1}, Lo0/e;->b(LT/p;)Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-eqz v1, :cond_8

    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_8
    iput v11, v8, Lo0/i;->h:I

    .line 157
    .line 158
    return v7

    .line 159
    :cond_9
    :goto_1
    iput-wide v12, v8, Lo0/i;->k:J

    .line 160
    .line 161
    iget-object v1, v2, Lo0/e;->n:Ljava/lang/Object;

    .line 162
    .line 163
    check-cast v1, Lr/o;

    .line 164
    .line 165
    invoke-virtual {v8, v1}, Lo0/i;->b(Lr/o;)J

    .line 166
    .line 167
    .line 168
    move-result-wide v4

    .line 169
    cmp-long v2, v4, v12

    .line 170
    .line 171
    if-ltz v2, :cond_a

    .line 172
    .line 173
    iget-wide v6, v8, Lo0/i;->g:J

    .line 174
    .line 175
    add-long v11, v6, v4

    .line 176
    .line 177
    iget-wide v13, v8, Lo0/i;->e:J

    .line 178
    .line 179
    cmp-long v2, v11, v13

    .line 180
    .line 181
    if-ltz v2, :cond_a

    .line 182
    .line 183
    const-wide/32 v11, 0xf4240

    .line 184
    .line 185
    .line 186
    mul-long/2addr v6, v11

    .line 187
    iget v2, v8, Lo0/i;->i:I

    .line 188
    .line 189
    int-to-long v11, v2

    .line 190
    div-long v14, v6, v11

    .line 191
    .line 192
    iget-object v2, v8, Lo0/i;->b:LT/I;

    .line 193
    .line 194
    iget v6, v1, Lr/o;->c:I

    .line 195
    .line 196
    invoke-interface {v2, v1, v6, v3}, LT/I;->c(Lr/o;II)V

    .line 197
    .line 198
    .line 199
    iget-object v13, v8, Lo0/i;->b:LT/I;

    .line 200
    .line 201
    iget v1, v1, Lr/o;->c:I

    .line 202
    .line 203
    const/16 v18, 0x0

    .line 204
    .line 205
    const/16 v19, 0x0

    .line 206
    .line 207
    const/16 v16, 0x1

    .line 208
    .line 209
    move/from16 v17, v1

    .line 210
    .line 211
    invoke-interface/range {v13 .. v19}, LT/I;->d(JIIILT/H;)V

    .line 212
    .line 213
    .line 214
    iput-wide v9, v8, Lo0/i;->e:J

    .line 215
    .line 216
    :cond_a
    iget-wide v1, v8, Lo0/i;->g:J

    .line 217
    .line 218
    add-long/2addr v1, v4

    .line 219
    iput-wide v1, v8, Lo0/i;->g:J

    .line 220
    .line 221
    return v3

    .line 222
    :cond_b
    iget-wide v4, v8, Lo0/i;->f:J

    .line 223
    .line 224
    long-to-int v2, v4

    .line 225
    invoke-interface {v1, v2}, LT/p;->q(I)V

    .line 226
    .line 227
    .line 228
    iput v6, v8, Lo0/i;->h:I

    .line 229
    .line 230
    return v3

    .line 231
    :cond_c
    :goto_2
    invoke-virtual {v2, v1}, Lo0/e;->b(LT/p;)Z

    .line 232
    .line 233
    .line 234
    move-result v5

    .line 235
    iget-object v12, v2, Lo0/e;->n:Ljava/lang/Object;

    .line 236
    .line 237
    check-cast v12, Lr/o;

    .line 238
    .line 239
    if-nez v5, :cond_d

    .line 240
    .line 241
    iput v11, v8, Lo0/i;->h:I

    .line 242
    .line 243
    return v7

    .line 244
    :cond_d
    invoke-interface {v1}, LT/p;->getPosition()J

    .line 245
    .line 246
    .line 247
    move-result-wide v13

    .line 248
    move-wide v15, v9

    .line 249
    iget-wide v9, v8, Lo0/i;->f:J

    .line 250
    .line 251
    sub-long/2addr v13, v9

    .line 252
    iput-wide v13, v8, Lo0/i;->k:J

    .line 253
    .line 254
    iget-object v5, v8, Lo0/i;->j:Ll1/n;

    .line 255
    .line 256
    invoke-virtual {v8, v12, v9, v10, v5}, Lo0/i;->c(Lr/o;JLl1/n;)Z

    .line 257
    .line 258
    .line 259
    move-result v5

    .line 260
    if-eqz v5, :cond_e

    .line 261
    .line 262
    invoke-interface {v1}, LT/p;->getPosition()J

    .line 263
    .line 264
    .line 265
    move-result-wide v9

    .line 266
    iput-wide v9, v8, Lo0/i;->f:J

    .line 267
    .line 268
    move-wide v9, v15

    .line 269
    goto :goto_2

    .line 270
    :cond_e
    iget-object v5, v8, Lo0/i;->j:Ll1/n;

    .line 271
    .line 272
    iget-object v5, v5, Ll1/n;->j:Ljava/lang/Object;

    .line 273
    .line 274
    check-cast v5, Lo/n;

    .line 275
    .line 276
    iget v7, v5, Lo/n;->D:I

    .line 277
    .line 278
    iput v7, v8, Lo0/i;->i:I

    .line 279
    .line 280
    iget-boolean v7, v8, Lo0/i;->m:Z

    .line 281
    .line 282
    if-nez v7, :cond_f

    .line 283
    .line 284
    iget-object v7, v8, Lo0/i;->b:LT/I;

    .line 285
    .line 286
    invoke-interface {v7, v5}, LT/I;->a(Lo/n;)V

    .line 287
    .line 288
    .line 289
    iput-boolean v4, v8, Lo0/i;->m:Z

    .line 290
    .line 291
    :cond_f
    iget-object v5, v8, Lo0/i;->j:Ll1/n;

    .line 292
    .line 293
    iget-object v5, v5, Ll1/n;->k:Ljava/lang/Object;

    .line 294
    .line 295
    check-cast v5, LL/X;

    .line 296
    .line 297
    if-eqz v5, :cond_10

    .line 298
    .line 299
    iput-object v5, v8, Lo0/i;->d:Lo0/g;

    .line 300
    .line 301
    :goto_3
    move-object v1, v12

    .line 302
    goto :goto_5

    .line 303
    :cond_10
    invoke-interface {v1}, LT/p;->getLength()J

    .line 304
    .line 305
    .line 306
    move-result-wide v9

    .line 307
    cmp-long v5, v9, v15

    .line 308
    .line 309
    if-nez v5, :cond_11

    .line 310
    .line 311
    new-instance v1, Lk1/c;

    .line 312
    .line 313
    invoke-direct {v1, v6}, Lk1/c;-><init>(I)V

    .line 314
    .line 315
    .line 316
    iput-object v1, v8, Lo0/i;->d:Lo0/g;

    .line 317
    .line 318
    goto :goto_3

    .line 319
    :cond_11
    iget-object v2, v2, Lo0/e;->m:Ljava/lang/Object;

    .line 320
    .line 321
    check-cast v2, Lo0/f;

    .line 322
    .line 323
    iget v5, v2, Lo0/f;->a:I

    .line 324
    .line 325
    and-int/lit8 v5, v5, 0x4

    .line 326
    .line 327
    if-eqz v5, :cond_12

    .line 328
    .line 329
    move/from16 v17, v4

    .line 330
    .line 331
    goto :goto_4

    .line 332
    :cond_12
    move/from16 v17, v3

    .line 333
    .line 334
    :goto_4
    new-instance v7, Lo0/b;

    .line 335
    .line 336
    iget-wide v9, v8, Lo0/i;->f:J

    .line 337
    .line 338
    invoke-interface {v1}, LT/p;->getLength()J

    .line 339
    .line 340
    .line 341
    move-result-wide v4

    .line 342
    iget v1, v2, Lo0/f;->d:I

    .line 343
    .line 344
    iget v11, v2, Lo0/f;->e:I

    .line 345
    .line 346
    add-int/2addr v1, v11

    .line 347
    int-to-long v13, v1

    .line 348
    iget-wide v1, v2, Lo0/f;->b:J

    .line 349
    .line 350
    move-wide v15, v1

    .line 351
    move-object v1, v12

    .line 352
    move-wide v11, v4

    .line 353
    invoke-direct/range {v7 .. v17}, Lo0/b;-><init>(Lo0/i;JJJJZ)V

    .line 354
    .line 355
    .line 356
    iput-object v7, v8, Lo0/i;->d:Lo0/g;

    .line 357
    .line 358
    :goto_5
    iput v6, v8, Lo0/i;->h:I

    .line 359
    .line 360
    iget-object v2, v1, Lr/o;->a:[B

    .line 361
    .line 362
    array-length v4, v2

    .line 363
    const v5, 0xfe01

    .line 364
    .line 365
    .line 366
    if-ne v4, v5, :cond_13

    .line 367
    .line 368
    return v3

    .line 369
    :cond_13
    iget v4, v1, Lr/o;->c:I

    .line 370
    .line 371
    invoke-static {v5, v4}, Ljava/lang/Math;->max(II)I

    .line 372
    .line 373
    .line 374
    move-result v4

    .line 375
    invoke-static {v2, v4}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 376
    .line 377
    .line 378
    move-result-object v2

    .line 379
    iget v4, v1, Lr/o;->c:I

    .line 380
    .line 381
    invoke-virtual {v1, v2, v4}, Lr/o;->E([BI)V

    .line 382
    .line 383
    .line 384
    return v3
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method
