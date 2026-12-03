.class public final LZ/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT/o;


# instance fields
.field public final a:Lr/o;

.field public final b:Lr/o;

.field public final c:Lr/o;

.field public final d:Lr/o;

.field public final e:LZ/c;

.field public f:LT/q;

.field public g:I

.field public h:Z

.field public i:J

.field public j:I

.field public k:I

.field public l:I

.field public m:J

.field public n:Z

.field public o:LZ/a;

.field public p:LZ/e;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lr/o;

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    invoke-direct {v0, v1}, Lr/o;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LZ/b;->a:Lr/o;

    .line 11
    .line 12
    new-instance v0, Lr/o;

    .line 13
    .line 14
    const/16 v1, 0x9

    .line 15
    .line 16
    invoke-direct {v0, v1}, Lr/o;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, LZ/b;->b:Lr/o;

    .line 20
    .line 21
    new-instance v0, Lr/o;

    .line 22
    .line 23
    const/16 v1, 0xb

    .line 24
    .line 25
    invoke-direct {v0, v1}, Lr/o;-><init>(I)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, LZ/b;->c:Lr/o;

    .line 29
    .line 30
    new-instance v0, Lr/o;

    .line 31
    .line 32
    invoke-direct {v0}, Lr/o;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, LZ/b;->d:Lr/o;

    .line 36
    .line 37
    new-instance v0, LZ/c;

    .line 38
    .line 39
    new-instance v1, LT/n;

    .line 40
    .line 41
    invoke-direct {v1}, LT/n;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-direct {v0, v1}, LZ/d;-><init>(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    iput-wide v1, v0, LZ/c;->b:J

    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    new-array v2, v1, [J

    .line 56
    .line 57
    iput-object v2, v0, LZ/c;->c:[J

    .line 58
    .line 59
    new-array v1, v1, [J

    .line 60
    .line 61
    iput-object v1, v0, LZ/c;->d:[J

    .line 62
    .line 63
    iput-object v0, p0, LZ/b;->e:LZ/c;

    .line 64
    .line 65
    const/4 v0, 0x1

    .line 66
    iput v0, p0, LZ/b;->g:I

    .line 67
    .line 68
    return-void
.end method


# virtual methods
.method public final a(JJ)V
    .locals 0

    .line 1
    const-wide/16 p3, 0x0

    .line 2
    .line 3
    cmp-long p1, p1, p3

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    iput p1, p0, LZ/b;->g:I

    .line 10
    .line 11
    iput-boolean p2, p0, LZ/b;->h:Z

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x3

    .line 15
    iput p1, p0, LZ/b;->g:I

    .line 16
    .line 17
    :goto_0
    iput p2, p0, LZ/b;->j:I

    .line 18
    .line 19
    return-void
.end method

.method public final b(LT/p;)Lr/o;
    .locals 5

    .line 1
    iget v0, p0, LZ/b;->l:I

    .line 2
    .line 3
    iget-object v1, p0, LZ/b;->d:Lr/o;

    .line 4
    .line 5
    iget-object v2, v1, Lr/o;->a:[B

    .line 6
    .line 7
    array-length v3, v2

    .line 8
    const/4 v4, 0x0

    .line 9
    if-le v0, v3, :cond_0

    .line 10
    .line 11
    array-length v2, v2

    .line 12
    mul-int/lit8 v2, v2, 0x2

    .line 13
    .line 14
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    new-array v0, v0, [B

    .line 19
    .line 20
    invoke-virtual {v1, v0, v4}, Lr/o;->E([BI)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {v1, v4}, Lr/o;->G(I)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget v0, p0, LZ/b;->l:I

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Lr/o;->F(I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, v1, Lr/o;->a:[B

    .line 33
    .line 34
    iget v2, p0, LZ/b;->l:I

    .line 35
    .line 36
    invoke-interface {p1, v0, v4, v2}, LT/p;->readFully([BII)V

    .line 37
    .line 38
    .line 39
    return-object v1
.end method

.method public final c(LT/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ/b;->f:LT/q;

    .line 2
    .line 3
    return-void
.end method

.method public final g(LT/p;)Z
    .locals 4

    .line 1
    iget-object v0, p0, LZ/b;->a:Lr/o;

    .line 2
    .line 3
    iget-object v1, v0, Lr/o;->a:[B

    .line 4
    .line 5
    check-cast p1, LT/l;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x3

    .line 9
    invoke-virtual {p1, v1, v2, v3, v2}, LT/l;->x([BIIZ)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v2}, Lr/o;->G(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Lr/o;->x()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const v3, 0x464c56

    .line 20
    .line 21
    .line 22
    if-eq v1, v3, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v1, v0, Lr/o;->a:[B

    .line 26
    .line 27
    const/4 v3, 0x2

    .line 28
    invoke-virtual {p1, v1, v2, v3, v2}, LT/l;->x([BIIZ)Z

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v2}, Lr/o;->G(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Lr/o;->A()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    and-int/lit16 v1, v1, 0xfa

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iget-object v1, v0, Lr/o;->a:[B

    .line 44
    .line 45
    const/4 v3, 0x4

    .line 46
    invoke-virtual {p1, v1, v2, v3, v2}, LT/l;->x([BIIZ)Z

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v2}, Lr/o;->G(I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Lr/o;->h()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    iput v2, p1, LT/l;->o:I

    .line 57
    .line 58
    invoke-virtual {p1, v1, v2}, LT/l;->a(IZ)Z

    .line 59
    .line 60
    .line 61
    iget-object v1, v0, Lr/o;->a:[B

    .line 62
    .line 63
    invoke-virtual {p1, v1, v2, v3, v2}, LT/l;->x([BIIZ)Z

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v2}, Lr/o;->G(I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Lr/o;->h()I

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-nez p1, :cond_2

    .line 74
    .line 75
    const/4 p1, 0x1

    .line 76
    return p1

    .line 77
    :cond_2
    :goto_0
    return v2
.end method

.method public final i(LT/p;LT/s;)I
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LZ/b;->f:LT/q;

    .line 6
    .line 7
    invoke-static {v2}, Lr/k;->h(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    :goto_0
    iget v2, v0, LZ/b;->g:I

    .line 11
    .line 12
    const/16 v3, 0x9

    .line 13
    .line 14
    const/16 v4, 0x8

    .line 15
    .line 16
    const/4 v5, 0x2

    .line 17
    const/4 v6, 0x4

    .line 18
    const/4 v7, 0x1

    .line 19
    if-eq v2, v7, :cond_29

    .line 20
    .line 21
    const/4 v9, 0x3

    .line 22
    if-eq v2, v5, :cond_28

    .line 23
    .line 24
    if-eq v2, v9, :cond_26

    .line 25
    .line 26
    if-ne v2, v6, :cond_25

    .line 27
    .line 28
    iget-boolean v2, v0, LZ/b;->h:Z

    .line 29
    .line 30
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    iget-object v13, v0, LZ/b;->e:LZ/c;

    .line 36
    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    iget-wide v14, v0, LZ/b;->i:J

    .line 40
    .line 41
    iget-wide v11, v0, LZ/b;->m:J

    .line 42
    .line 43
    add-long/2addr v14, v11

    .line 44
    :goto_1
    move-wide/from16 v17, v14

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_1
    iget-wide v11, v13, LZ/c;->b:J

    .line 48
    .line 49
    cmp-long v2, v11, v9

    .line 50
    .line 51
    if-nez v2, :cond_2

    .line 52
    .line 53
    const-wide/16 v17, 0x0

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    iget-wide v14, v0, LZ/b;->m:J

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :goto_2
    iget v2, v0, LZ/b;->k:I

    .line 60
    .line 61
    if-ne v2, v4, :cond_e

    .line 62
    .line 63
    iget-object v4, v0, LZ/b;->o:LZ/a;

    .line 64
    .line 65
    if-eqz v4, :cond_e

    .line 66
    .line 67
    iget-boolean v2, v0, LZ/b;->n:Z

    .line 68
    .line 69
    if-nez v2, :cond_3

    .line 70
    .line 71
    iget-object v2, v0, LZ/b;->f:LT/q;

    .line 72
    .line 73
    new-instance v3, LT/t;

    .line 74
    .line 75
    invoke-direct {v3, v9, v10}, LT/t;-><init>(J)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v2, v3}, LT/q;->s(LT/C;)V

    .line 79
    .line 80
    .line 81
    iput-boolean v7, v0, LZ/b;->n:Z

    .line 82
    .line 83
    :cond_3
    iget-object v2, v0, LZ/b;->o:LZ/a;

    .line 84
    .line 85
    invoke-virtual/range {p0 .. p1}, LZ/b;->b(LT/p;)Lr/o;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    iget-object v4, v2, LZ/d;->a:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v4, LT/I;

    .line 92
    .line 93
    iget-boolean v11, v2, LZ/a;->b:Z

    .line 94
    .line 95
    const/4 v12, 0x1

    .line 96
    if-nez v11, :cond_9

    .line 97
    .line 98
    invoke-virtual {v3}, Lr/o;->u()I

    .line 99
    .line 100
    .line 101
    move-result v11

    .line 102
    shr-int/lit8 v14, v11, 0x4

    .line 103
    .line 104
    and-int/lit8 v14, v14, 0xf

    .line 105
    .line 106
    iput v14, v2, LZ/a;->d:I

    .line 107
    .line 108
    const/4 v15, 0x2

    .line 109
    if-ne v14, v15, :cond_4

    .line 110
    .line 111
    shr-int/lit8 v11, v11, 0x2

    .line 112
    .line 113
    and-int/lit8 v11, v11, 0x3

    .line 114
    .line 115
    sget-object v14, LZ/a;->e:[I

    .line 116
    .line 117
    aget v11, v14, v11

    .line 118
    .line 119
    new-instance v14, Lo/m;

    .line 120
    .line 121
    invoke-direct {v14}, Lo/m;-><init>()V

    .line 122
    .line 123
    .line 124
    const-string v15, "audio/mpeg"

    .line 125
    .line 126
    invoke-static {v15}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v15

    .line 130
    iput-object v15, v14, Lo/m;->m:Ljava/lang/String;

    .line 131
    .line 132
    iput v12, v14, Lo/m;->B:I

    .line 133
    .line 134
    iput v11, v14, Lo/m;->C:I

    .line 135
    .line 136
    invoke-static {v14, v4}, LB/z;->p(Lo/m;LT/I;)V

    .line 137
    .line 138
    .line 139
    iput-boolean v12, v2, LZ/a;->c:Z

    .line 140
    .line 141
    goto :goto_5

    .line 142
    :cond_4
    const/4 v11, 0x7

    .line 143
    if-eq v14, v11, :cond_7

    .line 144
    .line 145
    const/16 v15, 0x8

    .line 146
    .line 147
    if-ne v14, v15, :cond_5

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_5
    const/16 v4, 0xa

    .line 151
    .line 152
    if-ne v14, v4, :cond_6

    .line 153
    .line 154
    goto :goto_5

    .line 155
    :cond_6
    new-instance v1, LK/e;

    .line 156
    .line 157
    new-instance v3, Ljava/lang/StringBuilder;

    .line 158
    .line 159
    const-string v4, "Audio format not supported: "

    .line 160
    .line 161
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    iget v2, v2, LZ/a;->d:I

    .line 165
    .line 166
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    const/4 v3, 0x2

    .line 174
    invoke-direct {v1, v2, v3}, LK/e;-><init>(Ljava/lang/String;I)V

    .line 175
    .line 176
    .line 177
    throw v1

    .line 178
    :cond_7
    :goto_3
    if-ne v14, v11, :cond_8

    .line 179
    .line 180
    const-string v11, "audio/g711-alaw"

    .line 181
    .line 182
    goto :goto_4

    .line 183
    :cond_8
    const-string v11, "audio/g711-mlaw"

    .line 184
    .line 185
    :goto_4
    new-instance v14, Lo/m;

    .line 186
    .line 187
    invoke-direct {v14}, Lo/m;-><init>()V

    .line 188
    .line 189
    .line 190
    invoke-static {v11}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v11

    .line 194
    iput-object v11, v14, Lo/m;->m:Ljava/lang/String;

    .line 195
    .line 196
    iput v12, v14, Lo/m;->B:I

    .line 197
    .line 198
    const/16 v11, 0x1f40

    .line 199
    .line 200
    iput v11, v14, Lo/m;->C:I

    .line 201
    .line 202
    invoke-static {v14, v4}, LB/z;->p(Lo/m;LT/I;)V

    .line 203
    .line 204
    .line 205
    iput-boolean v12, v2, LZ/a;->c:Z

    .line 206
    .line 207
    :goto_5
    iput-boolean v12, v2, LZ/a;->b:Z

    .line 208
    .line 209
    goto :goto_6

    .line 210
    :cond_9
    invoke-virtual {v3, v12}, Lr/o;->H(I)V

    .line 211
    .line 212
    .line 213
    :goto_6
    iget-object v4, v2, LZ/d;->a:Ljava/lang/Object;

    .line 214
    .line 215
    check-cast v4, LT/I;

    .line 216
    .line 217
    iget v11, v2, LZ/a;->d:I

    .line 218
    .line 219
    const/4 v12, 0x2

    .line 220
    const/4 v14, 0x1

    .line 221
    const/4 v15, 0x0

    .line 222
    if-ne v11, v12, :cond_a

    .line 223
    .line 224
    invoke-virtual {v3}, Lr/o;->a()I

    .line 225
    .line 226
    .line 227
    move-result v11

    .line 228
    invoke-interface {v4, v3, v11, v15}, LT/I;->c(Lr/o;II)V

    .line 229
    .line 230
    .line 231
    iget-object v2, v2, LZ/d;->a:Ljava/lang/Object;

    .line 232
    .line 233
    move-object/from16 v16, v2

    .line 234
    .line 235
    check-cast v16, LT/I;

    .line 236
    .line 237
    const/16 v21, 0x0

    .line 238
    .line 239
    const/16 v22, 0x0

    .line 240
    .line 241
    const/16 v19, 0x1

    .line 242
    .line 243
    move/from16 v20, v11

    .line 244
    .line 245
    invoke-interface/range {v16 .. v22}, LT/I;->d(JIIILT/H;)V

    .line 246
    .line 247
    .line 248
    const/16 p2, 0x0

    .line 249
    .line 250
    goto :goto_7

    .line 251
    :cond_a
    invoke-virtual {v3}, Lr/o;->u()I

    .line 252
    .line 253
    .line 254
    move-result v11

    .line 255
    if-nez v11, :cond_c

    .line 256
    .line 257
    iget-boolean v12, v2, LZ/a;->c:Z

    .line 258
    .line 259
    if-nez v12, :cond_c

    .line 260
    .line 261
    invoke-virtual {v3}, Lr/o;->a()I

    .line 262
    .line 263
    .line 264
    move-result v11

    .line 265
    new-array v12, v11, [B

    .line 266
    .line 267
    invoke-virtual {v3, v12, v15, v11}, Lr/o;->f([BII)V

    .line 268
    .line 269
    .line 270
    new-instance v3, LT/K;

    .line 271
    .line 272
    invoke-direct {v3, v12, v11}, LT/K;-><init>([BI)V

    .line 273
    .line 274
    .line 275
    invoke-static {v3, v15}, LT/b;->p(LT/K;Z)LT/a;

    .line 276
    .line 277
    .line 278
    move-result-object v3

    .line 279
    new-instance v11, Lo/m;

    .line 280
    .line 281
    invoke-direct {v11}, Lo/m;-><init>()V

    .line 282
    .line 283
    .line 284
    const-string v16, "audio/mp4a-latm"

    .line 285
    .line 286
    const/16 p2, 0x0

    .line 287
    .line 288
    invoke-static/range {v16 .. v16}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v8

    .line 292
    iput-object v8, v11, Lo/m;->m:Ljava/lang/String;

    .line 293
    .line 294
    iget-object v8, v3, LT/a;->a:Ljava/lang/String;

    .line 295
    .line 296
    iput-object v8, v11, Lo/m;->j:Ljava/lang/String;

    .line 297
    .line 298
    iget v8, v3, LT/a;->c:I

    .line 299
    .line 300
    iput v8, v11, Lo/m;->B:I

    .line 301
    .line 302
    iget v3, v3, LT/a;->b:I

    .line 303
    .line 304
    iput v3, v11, Lo/m;->C:I

    .line 305
    .line 306
    invoke-static {v12}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 307
    .line 308
    .line 309
    move-result-object v3

    .line 310
    iput-object v3, v11, Lo/m;->p:Ljava/util/List;

    .line 311
    .line 312
    invoke-static {v11, v4}, LB/z;->p(Lo/m;LT/I;)V

    .line 313
    .line 314
    .line 315
    iput-boolean v14, v2, LZ/a;->c:Z

    .line 316
    .line 317
    :cond_b
    move v14, v15

    .line 318
    goto :goto_7

    .line 319
    :cond_c
    const/16 p2, 0x0

    .line 320
    .line 321
    iget v8, v2, LZ/a;->d:I

    .line 322
    .line 323
    const/16 v12, 0xa

    .line 324
    .line 325
    if-ne v8, v12, :cond_d

    .line 326
    .line 327
    if-ne v11, v14, :cond_b

    .line 328
    .line 329
    :cond_d
    invoke-virtual {v3}, Lr/o;->a()I

    .line 330
    .line 331
    .line 332
    move-result v8

    .line 333
    invoke-interface {v4, v3, v8, v15}, LT/I;->c(Lr/o;II)V

    .line 334
    .line 335
    .line 336
    iget-object v2, v2, LZ/d;->a:Ljava/lang/Object;

    .line 337
    .line 338
    move-object/from16 v16, v2

    .line 339
    .line 340
    check-cast v16, LT/I;

    .line 341
    .line 342
    const/16 v21, 0x0

    .line 343
    .line 344
    const/16 v22, 0x0

    .line 345
    .line 346
    const/16 v19, 0x1

    .line 347
    .line 348
    move/from16 v20, v8

    .line 349
    .line 350
    invoke-interface/range {v16 .. v22}, LT/I;->d(JIIILT/H;)V

    .line 351
    .line 352
    .line 353
    :goto_7
    move v2, v7

    .line 354
    move-wide/from16 v19, v9

    .line 355
    .line 356
    goto/16 :goto_10

    .line 357
    .line 358
    :cond_e
    const/16 p2, 0x0

    .line 359
    .line 360
    if-ne v2, v3, :cond_19

    .line 361
    .line 362
    iget-object v3, v0, LZ/b;->p:LZ/e;

    .line 363
    .line 364
    if-eqz v3, :cond_19

    .line 365
    .line 366
    iget-boolean v2, v0, LZ/b;->n:Z

    .line 367
    .line 368
    if-nez v2, :cond_f

    .line 369
    .line 370
    iget-object v2, v0, LZ/b;->f:LT/q;

    .line 371
    .line 372
    new-instance v3, LT/t;

    .line 373
    .line 374
    invoke-direct {v3, v9, v10}, LT/t;-><init>(J)V

    .line 375
    .line 376
    .line 377
    invoke-interface {v2, v3}, LT/q;->s(LT/C;)V

    .line 378
    .line 379
    .line 380
    iput-boolean v7, v0, LZ/b;->n:Z

    .line 381
    .line 382
    :cond_f
    iget-object v2, v0, LZ/b;->p:LZ/e;

    .line 383
    .line 384
    invoke-virtual/range {p0 .. p1}, LZ/b;->b(LT/p;)Lr/o;

    .line 385
    .line 386
    .line 387
    move-result-object v3

    .line 388
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 389
    .line 390
    .line 391
    invoke-virtual {v3}, Lr/o;->u()I

    .line 392
    .line 393
    .line 394
    move-result v4

    .line 395
    shr-int/lit8 v8, v4, 0x4

    .line 396
    .line 397
    and-int/lit8 v8, v8, 0xf

    .line 398
    .line 399
    and-int/lit8 v4, v4, 0xf

    .line 400
    .line 401
    const/4 v11, 0x7

    .line 402
    if-ne v4, v11, :cond_18

    .line 403
    .line 404
    iput v8, v2, LZ/e;->g:I

    .line 405
    .line 406
    const/4 v4, 0x5

    .line 407
    if-eq v8, v4, :cond_10

    .line 408
    .line 409
    const/4 v4, 0x1

    .line 410
    goto :goto_8

    .line 411
    :cond_10
    const/4 v4, 0x0

    .line 412
    :goto_8
    if-eqz v4, :cond_16

    .line 413
    .line 414
    iget-object v4, v2, LZ/e;->b:Lr/o;

    .line 415
    .line 416
    iget-object v8, v2, LZ/d;->a:Ljava/lang/Object;

    .line 417
    .line 418
    check-cast v8, LT/I;

    .line 419
    .line 420
    iget-object v11, v2, LZ/e;->c:Lr/o;

    .line 421
    .line 422
    invoke-virtual {v3}, Lr/o;->u()I

    .line 423
    .line 424
    .line 425
    move-result v12

    .line 426
    iget-object v14, v3, Lr/o;->a:[B

    .line 427
    .line 428
    iget v15, v3, Lr/o;->b:I

    .line 429
    .line 430
    move-wide/from16 v19, v9

    .line 431
    .line 432
    add-int/lit8 v9, v15, 0x1

    .line 433
    .line 434
    iput v9, v3, Lr/o;->b:I

    .line 435
    .line 436
    aget-byte v10, v14, v15

    .line 437
    .line 438
    and-int/lit16 v10, v10, 0xff

    .line 439
    .line 440
    shl-int/lit8 v10, v10, 0x18

    .line 441
    .line 442
    shr-int/lit8 v10, v10, 0x8

    .line 443
    .line 444
    add-int/lit8 v5, v15, 0x2

    .line 445
    .line 446
    iput v5, v3, Lr/o;->b:I

    .line 447
    .line 448
    aget-byte v9, v14, v9

    .line 449
    .line 450
    and-int/lit16 v9, v9, 0xff

    .line 451
    .line 452
    shl-int/lit8 v9, v9, 0x8

    .line 453
    .line 454
    or-int/2addr v9, v10

    .line 455
    add-int/lit8 v15, v15, 0x3

    .line 456
    .line 457
    iput v15, v3, Lr/o;->b:I

    .line 458
    .line 459
    aget-byte v5, v14, v5

    .line 460
    .line 461
    and-int/lit16 v5, v5, 0xff

    .line 462
    .line 463
    or-int/2addr v5, v9

    .line 464
    int-to-long v9, v5

    .line 465
    const-wide/16 v14, 0x3e8

    .line 466
    .line 467
    mul-long/2addr v9, v14

    .line 468
    add-long v22, v9, v17

    .line 469
    .line 470
    const/4 v5, 0x0

    .line 471
    const/4 v9, 0x1

    .line 472
    if-nez v12, :cond_11

    .line 473
    .line 474
    iget-boolean v10, v2, LZ/e;->e:Z

    .line 475
    .line 476
    if-nez v10, :cond_11

    .line 477
    .line 478
    new-instance v4, Lr/o;

    .line 479
    .line 480
    invoke-virtual {v3}, Lr/o;->a()I

    .line 481
    .line 482
    .line 483
    move-result v10

    .line 484
    new-array v10, v10, [B

    .line 485
    .line 486
    invoke-direct {v4, v10}, Lr/o;-><init>([B)V

    .line 487
    .line 488
    .line 489
    invoke-virtual {v3}, Lr/o;->a()I

    .line 490
    .line 491
    .line 492
    move-result v11

    .line 493
    invoke-virtual {v3, v10, v5, v11}, Lr/o;->f([BII)V

    .line 494
    .line 495
    .line 496
    invoke-static {v4}, LT/e;->a(Lr/o;)LT/e;

    .line 497
    .line 498
    .line 499
    move-result-object v3

    .line 500
    iget v4, v3, LT/e;->b:I

    .line 501
    .line 502
    iput v4, v2, LZ/e;->d:I

    .line 503
    .line 504
    new-instance v4, Lo/m;

    .line 505
    .line 506
    invoke-direct {v4}, Lo/m;-><init>()V

    .line 507
    .line 508
    .line 509
    const-string v10, "video/avc"

    .line 510
    .line 511
    invoke-static {v10}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v10

    .line 515
    iput-object v10, v4, Lo/m;->m:Ljava/lang/String;

    .line 516
    .line 517
    iget-object v10, v3, LT/e;->l:Ljava/lang/String;

    .line 518
    .line 519
    iput-object v10, v4, Lo/m;->j:Ljava/lang/String;

    .line 520
    .line 521
    iget v10, v3, LT/e;->c:I

    .line 522
    .line 523
    iput v10, v4, Lo/m;->t:I

    .line 524
    .line 525
    iget v10, v3, LT/e;->d:I

    .line 526
    .line 527
    iput v10, v4, Lo/m;->u:I

    .line 528
    .line 529
    iget v10, v3, LT/e;->k:F

    .line 530
    .line 531
    iput v10, v4, Lo/m;->x:F

    .line 532
    .line 533
    iget-object v3, v3, LT/e;->a:Ljava/util/ArrayList;

    .line 534
    .line 535
    iput-object v3, v4, Lo/m;->p:Ljava/util/List;

    .line 536
    .line 537
    invoke-static {v4, v8}, LB/z;->p(Lo/m;LT/I;)V

    .line 538
    .line 539
    .line 540
    iput-boolean v9, v2, LZ/e;->e:Z

    .line 541
    .line 542
    goto :goto_b

    .line 543
    :cond_11
    if-ne v12, v9, :cond_15

    .line 544
    .line 545
    iget-boolean v10, v2, LZ/e;->e:Z

    .line 546
    .line 547
    if-eqz v10, :cond_15

    .line 548
    .line 549
    iget v10, v2, LZ/e;->g:I

    .line 550
    .line 551
    if-ne v10, v9, :cond_12

    .line 552
    .line 553
    move/from16 v24, v9

    .line 554
    .line 555
    goto :goto_9

    .line 556
    :cond_12
    move/from16 v24, v5

    .line 557
    .line 558
    :goto_9
    iget-boolean v10, v2, LZ/e;->f:Z

    .line 559
    .line 560
    if-nez v10, :cond_13

    .line 561
    .line 562
    if-nez v24, :cond_13

    .line 563
    .line 564
    goto :goto_b

    .line 565
    :cond_13
    iget-object v10, v11, Lr/o;->a:[B

    .line 566
    .line 567
    aput-byte v5, v10, v5

    .line 568
    .line 569
    aput-byte v5, v10, v9

    .line 570
    .line 571
    const/4 v12, 0x2

    .line 572
    aput-byte v5, v10, v12

    .line 573
    .line 574
    iget v10, v2, LZ/e;->d:I

    .line 575
    .line 576
    const/4 v12, 0x4

    .line 577
    rsub-int/lit8 v10, v10, 0x4

    .line 578
    .line 579
    move/from16 v25, v5

    .line 580
    .line 581
    :goto_a
    invoke-virtual {v3}, Lr/o;->a()I

    .line 582
    .line 583
    .line 584
    move-result v14

    .line 585
    if-lez v14, :cond_14

    .line 586
    .line 587
    iget-object v14, v11, Lr/o;->a:[B

    .line 588
    .line 589
    iget v15, v2, LZ/e;->d:I

    .line 590
    .line 591
    invoke-virtual {v3, v14, v10, v15}, Lr/o;->f([BII)V

    .line 592
    .line 593
    .line 594
    invoke-virtual {v11, v5}, Lr/o;->G(I)V

    .line 595
    .line 596
    .line 597
    invoke-virtual {v11}, Lr/o;->y()I

    .line 598
    .line 599
    .line 600
    move-result v14

    .line 601
    invoke-virtual {v4, v5}, Lr/o;->G(I)V

    .line 602
    .line 603
    .line 604
    invoke-interface {v8, v4, v12, v5}, LT/I;->c(Lr/o;II)V

    .line 605
    .line 606
    .line 607
    add-int/lit8 v25, v25, 0x4

    .line 608
    .line 609
    invoke-interface {v8, v3, v14, v5}, LT/I;->c(Lr/o;II)V

    .line 610
    .line 611
    .line 612
    add-int v25, v25, v14

    .line 613
    .line 614
    goto :goto_a

    .line 615
    :cond_14
    iget-object v3, v2, LZ/d;->a:Ljava/lang/Object;

    .line 616
    .line 617
    move-object/from16 v21, v3

    .line 618
    .line 619
    check-cast v21, LT/I;

    .line 620
    .line 621
    const/16 v26, 0x0

    .line 622
    .line 623
    const/16 v27, 0x0

    .line 624
    .line 625
    invoke-interface/range {v21 .. v27}, LT/I;->d(JIIILT/H;)V

    .line 626
    .line 627
    .line 628
    iput-boolean v9, v2, LZ/e;->f:Z

    .line 629
    .line 630
    move v5, v9

    .line 631
    :cond_15
    :goto_b
    if-eqz v5, :cond_17

    .line 632
    .line 633
    move v2, v7

    .line 634
    goto :goto_c

    .line 635
    :cond_16
    move-wide/from16 v19, v9

    .line 636
    .line 637
    :cond_17
    move/from16 v2, p2

    .line 638
    .line 639
    :goto_c
    move v14, v2

    .line 640
    :goto_d
    move v2, v7

    .line 641
    goto/16 :goto_10

    .line 642
    .line 643
    :cond_18
    new-instance v1, LK/e;

    .line 644
    .line 645
    const-string v2, "Video format not supported: "

    .line 646
    .line 647
    invoke-static {v2, v4}, LB/z;->h(Ljava/lang/String;I)Ljava/lang/String;

    .line 648
    .line 649
    .line 650
    move-result-object v2

    .line 651
    const/4 v3, 0x2

    .line 652
    invoke-direct {v1, v2, v3}, LK/e;-><init>(Ljava/lang/String;I)V

    .line 653
    .line 654
    .line 655
    throw v1

    .line 656
    :cond_19
    move-wide/from16 v19, v9

    .line 657
    .line 658
    const/16 v3, 0x12

    .line 659
    .line 660
    if-ne v2, v3, :cond_22

    .line 661
    .line 662
    iget-boolean v2, v0, LZ/b;->n:Z

    .line 663
    .line 664
    if-nez v2, :cond_22

    .line 665
    .line 666
    invoke-virtual/range {p0 .. p1}, LZ/b;->b(LT/p;)Lr/o;

    .line 667
    .line 668
    .line 669
    move-result-object v2

    .line 670
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 671
    .line 672
    .line 673
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 674
    .line 675
    .line 676
    invoke-virtual {v2}, Lr/o;->u()I

    .line 677
    .line 678
    .line 679
    move-result v3

    .line 680
    const/4 v4, 0x2

    .line 681
    if-eq v3, v4, :cond_1a

    .line 682
    .line 683
    goto/16 :goto_f

    .line 684
    .line 685
    :cond_1a
    invoke-static {v2}, LZ/c;->f(Lr/o;)Ljava/lang/String;

    .line 686
    .line 687
    .line 688
    move-result-object v3

    .line 689
    const-string v4, "onMetaData"

    .line 690
    .line 691
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 692
    .line 693
    .line 694
    move-result v3

    .line 695
    if-nez v3, :cond_1b

    .line 696
    .line 697
    goto/16 :goto_f

    .line 698
    .line 699
    :cond_1b
    invoke-virtual {v2}, Lr/o;->a()I

    .line 700
    .line 701
    .line 702
    move-result v3

    .line 703
    if-nez v3, :cond_1c

    .line 704
    .line 705
    goto/16 :goto_f

    .line 706
    .line 707
    :cond_1c
    invoke-virtual {v2}, Lr/o;->u()I

    .line 708
    .line 709
    .line 710
    move-result v3

    .line 711
    const/16 v4, 0x8

    .line 712
    .line 713
    if-eq v3, v4, :cond_1d

    .line 714
    .line 715
    goto/16 :goto_f

    .line 716
    .line 717
    :cond_1d
    invoke-static {v2}, LZ/c;->e(Lr/o;)Ljava/util/HashMap;

    .line 718
    .line 719
    .line 720
    move-result-object v2

    .line 721
    const-string v3, "duration"

    .line 722
    .line 723
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 724
    .line 725
    .line 726
    move-result-object v3

    .line 727
    instance-of v4, v3, Ljava/lang/Double;

    .line 728
    .line 729
    const-wide v8, 0x412e848000000000L    # 1000000.0

    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    if-eqz v4, :cond_1e

    .line 735
    .line 736
    check-cast v3, Ljava/lang/Double;

    .line 737
    .line 738
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 739
    .line 740
    .line 741
    move-result-wide v3

    .line 742
    const-wide/16 v10, 0x0

    .line 743
    .line 744
    cmpl-double v5, v3, v10

    .line 745
    .line 746
    if-lez v5, :cond_1e

    .line 747
    .line 748
    mul-double/2addr v3, v8

    .line 749
    double-to-long v3, v3

    .line 750
    iput-wide v3, v13, LZ/c;->b:J

    .line 751
    .line 752
    :cond_1e
    const-string v3, "keyframes"

    .line 753
    .line 754
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 755
    .line 756
    .line 757
    move-result-object v2

    .line 758
    instance-of v3, v2, Ljava/util/Map;

    .line 759
    .line 760
    if-eqz v3, :cond_20

    .line 761
    .line 762
    check-cast v2, Ljava/util/Map;

    .line 763
    .line 764
    const-string v3, "filepositions"

    .line 765
    .line 766
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 767
    .line 768
    .line 769
    move-result-object v3

    .line 770
    const-string v4, "times"

    .line 771
    .line 772
    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 773
    .line 774
    .line 775
    move-result-object v2

    .line 776
    instance-of v4, v3, Ljava/util/List;

    .line 777
    .line 778
    if-eqz v4, :cond_20

    .line 779
    .line 780
    instance-of v4, v2, Ljava/util/List;

    .line 781
    .line 782
    if-eqz v4, :cond_20

    .line 783
    .line 784
    check-cast v3, Ljava/util/List;

    .line 785
    .line 786
    check-cast v2, Ljava/util/List;

    .line 787
    .line 788
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 789
    .line 790
    .line 791
    move-result v4

    .line 792
    new-array v5, v4, [J

    .line 793
    .line 794
    iput-object v5, v13, LZ/c;->c:[J

    .line 795
    .line 796
    new-array v5, v4, [J

    .line 797
    .line 798
    iput-object v5, v13, LZ/c;->d:[J

    .line 799
    .line 800
    const/4 v5, 0x0

    .line 801
    move v10, v5

    .line 802
    :goto_e
    if-ge v10, v4, :cond_20

    .line 803
    .line 804
    invoke-interface {v3, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 805
    .line 806
    .line 807
    move-result-object v11

    .line 808
    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 809
    .line 810
    .line 811
    move-result-object v12

    .line 812
    instance-of v14, v12, Ljava/lang/Double;

    .line 813
    .line 814
    if-eqz v14, :cond_1f

    .line 815
    .line 816
    instance-of v14, v11, Ljava/lang/Double;

    .line 817
    .line 818
    if-eqz v14, :cond_1f

    .line 819
    .line 820
    iget-object v14, v13, LZ/c;->c:[J

    .line 821
    .line 822
    check-cast v12, Ljava/lang/Double;

    .line 823
    .line 824
    invoke-virtual {v12}, Ljava/lang/Double;->doubleValue()D

    .line 825
    .line 826
    .line 827
    move-result-wide v17

    .line 828
    move-wide/from16 v21, v8

    .line 829
    .line 830
    mul-double v8, v17, v21

    .line 831
    .line 832
    double-to-long v8, v8

    .line 833
    aput-wide v8, v14, v10

    .line 834
    .line 835
    iget-object v8, v13, LZ/c;->d:[J

    .line 836
    .line 837
    check-cast v11, Ljava/lang/Double;

    .line 838
    .line 839
    invoke-virtual {v11}, Ljava/lang/Double;->longValue()J

    .line 840
    .line 841
    .line 842
    move-result-wide v11

    .line 843
    aput-wide v11, v8, v10

    .line 844
    .line 845
    add-int/lit8 v10, v10, 0x1

    .line 846
    .line 847
    move-wide/from16 v8, v21

    .line 848
    .line 849
    goto :goto_e

    .line 850
    :cond_1f
    new-array v2, v5, [J

    .line 851
    .line 852
    iput-object v2, v13, LZ/c;->c:[J

    .line 853
    .line 854
    new-array v2, v5, [J

    .line 855
    .line 856
    iput-object v2, v13, LZ/c;->d:[J

    .line 857
    .line 858
    :cond_20
    :goto_f
    iget-wide v2, v13, LZ/c;->b:J

    .line 859
    .line 860
    cmp-long v4, v2, v19

    .line 861
    .line 862
    if-eqz v4, :cond_21

    .line 863
    .line 864
    iget-object v4, v0, LZ/b;->f:LT/q;

    .line 865
    .line 866
    new-instance v5, LT/z;

    .line 867
    .line 868
    iget-object v8, v13, LZ/c;->d:[J

    .line 869
    .line 870
    iget-object v9, v13, LZ/c;->c:[J

    .line 871
    .line 872
    invoke-direct {v5, v2, v3, v8, v9}, LT/z;-><init>(J[J[J)V

    .line 873
    .line 874
    .line 875
    invoke-interface {v4, v5}, LT/q;->s(LT/C;)V

    .line 876
    .line 877
    .line 878
    iput-boolean v7, v0, LZ/b;->n:Z

    .line 879
    .line 880
    :cond_21
    move/from16 v14, p2

    .line 881
    .line 882
    goto/16 :goto_d

    .line 883
    .line 884
    :cond_22
    iget v2, v0, LZ/b;->l:I

    .line 885
    .line 886
    invoke-interface {v1, v2}, LT/p;->q(I)V

    .line 887
    .line 888
    .line 889
    move/from16 v2, p2

    .line 890
    .line 891
    move v14, v2

    .line 892
    :goto_10
    iget-boolean v3, v0, LZ/b;->h:Z

    .line 893
    .line 894
    if-nez v3, :cond_24

    .line 895
    .line 896
    if-eqz v14, :cond_24

    .line 897
    .line 898
    iput-boolean v7, v0, LZ/b;->h:Z

    .line 899
    .line 900
    iget-wide v3, v13, LZ/c;->b:J

    .line 901
    .line 902
    cmp-long v3, v3, v19

    .line 903
    .line 904
    if-nez v3, :cond_23

    .line 905
    .line 906
    iget-wide v3, v0, LZ/b;->m:J

    .line 907
    .line 908
    neg-long v11, v3

    .line 909
    goto :goto_11

    .line 910
    :cond_23
    const-wide/16 v11, 0x0

    .line 911
    .line 912
    :goto_11
    iput-wide v11, v0, LZ/b;->i:J

    .line 913
    .line 914
    :cond_24
    iput v6, v0, LZ/b;->j:I

    .line 915
    .line 916
    const/4 v3, 0x2

    .line 917
    iput v3, v0, LZ/b;->g:I

    .line 918
    .line 919
    if-eqz v2, :cond_0

    .line 920
    .line 921
    return p2

    .line 922
    :cond_25
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 923
    .line 924
    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 925
    .line 926
    .line 927
    throw v1

    .line 928
    :cond_26
    const/16 p2, 0x0

    .line 929
    .line 930
    iget-object v2, v0, LZ/b;->c:Lr/o;

    .line 931
    .line 932
    iget-object v3, v2, Lr/o;->a:[B

    .line 933
    .line 934
    const/16 v4, 0xb

    .line 935
    .line 936
    move/from16 v5, p2

    .line 937
    .line 938
    invoke-interface {v1, v3, v5, v4, v7}, LT/p;->g([BIIZ)Z

    .line 939
    .line 940
    .line 941
    move-result v3

    .line 942
    if-nez v3, :cond_27

    .line 943
    .line 944
    goto :goto_12

    .line 945
    :cond_27
    invoke-virtual {v2, v5}, Lr/o;->G(I)V

    .line 946
    .line 947
    .line 948
    invoke-virtual {v2}, Lr/o;->u()I

    .line 949
    .line 950
    .line 951
    move-result v3

    .line 952
    iput v3, v0, LZ/b;->k:I

    .line 953
    .line 954
    invoke-virtual {v2}, Lr/o;->x()I

    .line 955
    .line 956
    .line 957
    move-result v3

    .line 958
    iput v3, v0, LZ/b;->l:I

    .line 959
    .line 960
    invoke-virtual {v2}, Lr/o;->x()I

    .line 961
    .line 962
    .line 963
    move-result v3

    .line 964
    int-to-long v3, v3

    .line 965
    iput-wide v3, v0, LZ/b;->m:J

    .line 966
    .line 967
    invoke-virtual {v2}, Lr/o;->u()I

    .line 968
    .line 969
    .line 970
    move-result v3

    .line 971
    shl-int/lit8 v3, v3, 0x18

    .line 972
    .line 973
    int-to-long v3, v3

    .line 974
    iget-wide v7, v0, LZ/b;->m:J

    .line 975
    .line 976
    or-long/2addr v3, v7

    .line 977
    const-wide/16 v7, 0x3e8

    .line 978
    .line 979
    mul-long/2addr v3, v7

    .line 980
    iput-wide v3, v0, LZ/b;->m:J

    .line 981
    .line 982
    invoke-virtual {v2, v9}, Lr/o;->H(I)V

    .line 983
    .line 984
    .line 985
    iput v6, v0, LZ/b;->g:I

    .line 986
    .line 987
    goto/16 :goto_0

    .line 988
    .line 989
    :cond_28
    iget v2, v0, LZ/b;->j:I

    .line 990
    .line 991
    invoke-interface {v1, v2}, LT/p;->q(I)V

    .line 992
    .line 993
    .line 994
    const/4 v5, 0x0

    .line 995
    iput v5, v0, LZ/b;->j:I

    .line 996
    .line 997
    iput v9, v0, LZ/b;->g:I

    .line 998
    .line 999
    goto/16 :goto_0

    .line 1000
    .line 1001
    :cond_29
    const/4 v5, 0x0

    .line 1002
    iget-object v2, v0, LZ/b;->b:Lr/o;

    .line 1003
    .line 1004
    iget-object v8, v2, Lr/o;->a:[B

    .line 1005
    .line 1006
    invoke-interface {v1, v8, v5, v3, v7}, LT/p;->g([BIIZ)Z

    .line 1007
    .line 1008
    .line 1009
    move-result v8

    .line 1010
    if-nez v8, :cond_2a

    .line 1011
    .line 1012
    :goto_12
    const/4 v1, -0x1

    .line 1013
    return v1

    .line 1014
    :cond_2a
    invoke-virtual {v2, v5}, Lr/o;->G(I)V

    .line 1015
    .line 1016
    .line 1017
    invoke-virtual {v2, v6}, Lr/o;->H(I)V

    .line 1018
    .line 1019
    .line 1020
    invoke-virtual {v2}, Lr/o;->u()I

    .line 1021
    .line 1022
    .line 1023
    move-result v6

    .line 1024
    and-int/lit8 v8, v6, 0x4

    .line 1025
    .line 1026
    if-eqz v8, :cond_2b

    .line 1027
    .line 1028
    move v8, v7

    .line 1029
    goto :goto_13

    .line 1030
    :cond_2b
    move v8, v5

    .line 1031
    :goto_13
    and-int/lit8 v6, v6, 0x1

    .line 1032
    .line 1033
    if-eqz v6, :cond_2c

    .line 1034
    .line 1035
    move v5, v7

    .line 1036
    :cond_2c
    if-eqz v8, :cond_2d

    .line 1037
    .line 1038
    iget-object v6, v0, LZ/b;->o:LZ/a;

    .line 1039
    .line 1040
    if-nez v6, :cond_2d

    .line 1041
    .line 1042
    new-instance v6, LZ/a;

    .line 1043
    .line 1044
    iget-object v8, v0, LZ/b;->f:LT/q;

    .line 1045
    .line 1046
    invoke-interface {v8, v4, v7}, LT/q;->E(II)LT/I;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v4

    .line 1050
    invoke-direct {v6, v4}, LZ/d;-><init>(Ljava/lang/Object;)V

    .line 1051
    .line 1052
    .line 1053
    iput-object v6, v0, LZ/b;->o:LZ/a;

    .line 1054
    .line 1055
    :cond_2d
    if-eqz v5, :cond_2e

    .line 1056
    .line 1057
    iget-object v4, v0, LZ/b;->p:LZ/e;

    .line 1058
    .line 1059
    if-nez v4, :cond_2e

    .line 1060
    .line 1061
    new-instance v4, LZ/e;

    .line 1062
    .line 1063
    iget-object v5, v0, LZ/b;->f:LT/q;

    .line 1064
    .line 1065
    const/4 v6, 0x2

    .line 1066
    invoke-interface {v5, v3, v6}, LT/q;->E(II)LT/I;

    .line 1067
    .line 1068
    .line 1069
    move-result-object v3

    .line 1070
    invoke-direct {v4, v3}, LZ/e;-><init>(LT/I;)V

    .line 1071
    .line 1072
    .line 1073
    iput-object v4, v0, LZ/b;->p:LZ/e;

    .line 1074
    .line 1075
    :cond_2e
    iget-object v3, v0, LZ/b;->f:LT/q;

    .line 1076
    .line 1077
    invoke-interface {v3}, LT/q;->k()V

    .line 1078
    .line 1079
    .line 1080
    invoke-virtual {v2}, Lr/o;->h()I

    .line 1081
    .line 1082
    .line 1083
    move-result v2

    .line 1084
    add-int/lit8 v2, v2, -0x5

    .line 1085
    .line 1086
    iput v2, v0, LZ/b;->j:I

    .line 1087
    .line 1088
    const/4 v3, 0x2

    .line 1089
    iput v3, v0, LZ/b;->g:I

    .line 1090
    .line 1091
    goto/16 :goto_0
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method
