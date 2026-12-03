.class public final LR/p;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final o:LC0/d;


# instance fields
.field public final a:LR/l;

.field public final b:LR/r;

.field public final c:LR/v;

.field public final d:LR/o;

.field public final e:LS0/Z;

.field public final f:LC/d;

.field public final g:Lr/q;

.field public final h:Ljava/util/concurrent/CopyOnWriteArraySet;

.field public i:Lo/n;

.field public j:Lv/B;

.field public k:Lr/s;

.field public l:Landroid/util/Pair;

.field public m:I

.field public n:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LC0/d;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, LC0/d;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LR/p;->o:LC0/d;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LR/j;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, LR/j;->a:Landroid/content/Context;

    .line 5
    .line 6
    new-instance v1, LR/l;

    .line 7
    .line 8
    invoke-direct {v1, p0, v0}, LR/l;-><init>(LR/p;Landroid/content/Context;)V

    .line 9
    .line 10
    .line 11
    iput-object v1, p0, LR/p;->a:LR/l;

    .line 12
    .line 13
    iget-object v0, p1, LR/j;->g:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lr/q;

    .line 16
    .line 17
    iput-object v0, p0, LR/p;->g:Lr/q;

    .line 18
    .line 19
    iget-object v2, p1, LR/j;->c:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v2, LR/r;

    .line 22
    .line 23
    iput-object v2, p0, LR/p;->b:LR/r;

    .line 24
    .line 25
    iput-object v0, v2, LR/r;->k:Lr/q;

    .line 26
    .line 27
    new-instance v0, LR/v;

    .line 28
    .line 29
    new-instance v3, LA/c;

    .line 30
    .line 31
    const/16 v4, 0x15

    .line 32
    .line 33
    invoke-direct {v3, p0, v4}, LA/c;-><init>(Ljava/lang/Object;I)V

    .line 34
    .line 35
    .line 36
    invoke-direct {v0, v3, v2}, LR/v;-><init>(LA/c;LR/r;)V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, LR/p;->c:LR/v;

    .line 40
    .line 41
    iget-object v3, p1, LR/j;->e:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v3, LR/o;

    .line 44
    .line 45
    invoke-static {v3}, Lr/k;->h(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iput-object v3, p0, LR/p;->d:LR/o;

    .line 49
    .line 50
    iget-object p1, p1, LR/j;->f:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p1, LS0/Z;

    .line 53
    .line 54
    iput-object p1, p0, LR/p;->e:LS0/Z;

    .line 55
    .line 56
    new-instance p1, LC/d;

    .line 57
    .line 58
    invoke-direct {p1, v2, v0}, LC/d;-><init>(LR/r;LR/v;)V

    .line 59
    .line 60
    .line 61
    iput-object p1, p0, LR/p;->f:LC/d;

    .line 62
    .line 63
    new-instance p1, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 64
    .line 65
    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 66
    .line 67
    .line 68
    iput-object p1, p0, LR/p;->h:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 69
    .line 70
    const/4 v0, 0x0

    .line 71
    iput v0, p0, LR/p;->n:I

    .line 72
    .line 73
    invoke-virtual {p1, v1}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public static a(LR/p;JJ)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v0, v0, LR/p;->c:LR/v;

    .line 4
    .line 5
    iget-object v1, v0, LR/v;->a:LA/c;

    .line 6
    .line 7
    iget-object v1, v1, LA/c;->k:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, LR/p;

    .line 10
    .line 11
    iget-object v2, v0, LR/v;->b:LR/r;

    .line 12
    .line 13
    iget-object v3, v0, LR/v;->f:Le/f;

    .line 14
    .line 15
    iget v4, v3, Le/f;->b:I

    .line 16
    .line 17
    if-nez v4, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    if-eqz v4, :cond_c

    .line 21
    .line 22
    iget-object v4, v3, Le/f;->d:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v4, [J

    .line 25
    .line 26
    iget v5, v3, Le/f;->a:I

    .line 27
    .line 28
    aget-wide v7, v4, v5

    .line 29
    .line 30
    iget-object v4, v0, LR/v;->e:Ln0/d;

    .line 31
    .line 32
    invoke-virtual {v4, v7, v8}, Ln0/d;->e(J)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    check-cast v4, Ljava/lang/Long;

    .line 37
    .line 38
    const/4 v5, 0x2

    .line 39
    if-eqz v4, :cond_1

    .line 40
    .line 41
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 42
    .line 43
    .line 44
    move-result-wide v9

    .line 45
    iget-wide v11, v0, LR/v;->i:J

    .line 46
    .line 47
    cmp-long v6, v9, v11

    .line 48
    .line 49
    if-eqz v6, :cond_1

    .line 50
    .line 51
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 52
    .line 53
    .line 54
    move-result-wide v9

    .line 55
    iput-wide v9, v0, LR/v;->i:J

    .line 56
    .line 57
    invoke-virtual {v2, v5}, LR/r;->d(I)V

    .line 58
    .line 59
    .line 60
    :cond_1
    iget-object v6, v0, LR/v;->b:LR/r;

    .line 61
    .line 62
    iget-wide v13, v0, LR/v;->i:J

    .line 63
    .line 64
    const/4 v15, 0x0

    .line 65
    iget-object v4, v0, LR/v;->c:LR/q;

    .line 66
    .line 67
    move-wide/from16 v9, p1

    .line 68
    .line 69
    move-wide/from16 v11, p3

    .line 70
    .line 71
    move-object/from16 v16, v4

    .line 72
    .line 73
    invoke-virtual/range {v6 .. v16}, LR/r;->a(JJJJZLR/q;)I

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    const/4 v6, 0x3

    .line 78
    const/4 v9, 0x0

    .line 79
    const/4 v10, 0x1

    .line 80
    if-eqz v4, :cond_5

    .line 81
    .line 82
    if-eq v4, v10, :cond_5

    .line 83
    .line 84
    if-eq v4, v5, :cond_3

    .line 85
    .line 86
    if-eq v4, v6, :cond_3

    .line 87
    .line 88
    const/4 v2, 0x4

    .line 89
    if-eq v4, v2, :cond_3

    .line 90
    .line 91
    const/4 v0, 0x5

    .line 92
    if-ne v4, v0, :cond_2

    .line 93
    .line 94
    :goto_0
    return-void

    .line 95
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 96
    .line 97
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    throw v0

    .line 105
    :cond_3
    iput-wide v7, v0, LR/v;->j:J

    .line 106
    .line 107
    invoke-virtual {v3}, Le/f;->b()J

    .line 108
    .line 109
    .line 110
    iget-object v0, v1, LR/p;->h:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 111
    .line 112
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-eqz v1, :cond_4

    .line 121
    .line 122
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    check-cast v1, LR/l;

    .line 127
    .line 128
    iget-object v2, v1, LR/l;->l:LR/z;

    .line 129
    .line 130
    iget-object v3, v1, LR/l;->m:Ljava/util/concurrent/Executor;

    .line 131
    .line 132
    new-instance v4, LR/k;

    .line 133
    .line 134
    const/4 v5, 0x2

    .line 135
    invoke-direct {v4, v1, v2, v5}, LR/k;-><init>(LR/l;LR/z;I)V

    .line 136
    .line 137
    .line 138
    invoke-interface {v3, v4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 139
    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_4
    invoke-static {v9}, Lr/k;->h(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    throw v9

    .line 146
    :cond_5
    iput-wide v7, v0, LR/v;->j:J

    .line 147
    .line 148
    invoke-virtual {v3}, Le/f;->b()J

    .line 149
    .line 150
    .line 151
    move-result-wide v3

    .line 152
    iget-object v5, v0, LR/v;->d:Ln0/d;

    .line 153
    .line 154
    invoke-virtual {v5, v3, v4}, Ln0/d;->e(J)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    check-cast v3, Lo/Y;

    .line 159
    .line 160
    if-nez v3, :cond_6

    .line 161
    .line 162
    goto :goto_3

    .line 163
    :cond_6
    sget-object v4, Lo/Y;->d:Lo/Y;

    .line 164
    .line 165
    invoke-virtual {v3, v4}, Lo/Y;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    if-nez v4, :cond_7

    .line 170
    .line 171
    iget-object v4, v0, LR/v;->h:Lo/Y;

    .line 172
    .line 173
    invoke-virtual {v3, v4}, Lo/Y;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v4

    .line 177
    if-nez v4, :cond_7

    .line 178
    .line 179
    iput-object v3, v0, LR/v;->h:Lo/Y;

    .line 180
    .line 181
    new-instance v0, Lo/m;

    .line 182
    .line 183
    invoke-direct {v0}, Lo/m;-><init>()V

    .line 184
    .line 185
    .line 186
    iget v4, v3, Lo/Y;->a:I

    .line 187
    .line 188
    iput v4, v0, Lo/m;->t:I

    .line 189
    .line 190
    iget v4, v3, Lo/Y;->b:I

    .line 191
    .line 192
    iput v4, v0, Lo/m;->u:I

    .line 193
    .line 194
    const-string v4, "video/raw"

    .line 195
    .line 196
    invoke-static {v4}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    iput-object v4, v0, Lo/m;->m:Ljava/lang/String;

    .line 201
    .line 202
    new-instance v4, Lo/n;

    .line 203
    .line 204
    invoke-direct {v4, v0}, Lo/n;-><init>(Lo/m;)V

    .line 205
    .line 206
    .line 207
    iput-object v4, v1, LR/p;->i:Lo/n;

    .line 208
    .line 209
    iget-object v0, v1, LR/p;->h:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 210
    .line 211
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 216
    .line 217
    .line 218
    move-result v4

    .line 219
    if-eqz v4, :cond_7

    .line 220
    .line 221
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    check-cast v4, LR/l;

    .line 226
    .line 227
    iget-object v5, v4, LR/l;->l:LR/z;

    .line 228
    .line 229
    iget-object v7, v4, LR/l;->m:Ljava/util/concurrent/Executor;

    .line 230
    .line 231
    new-instance v8, LR/k;

    .line 232
    .line 233
    invoke-direct {v8, v4, v5, v3}, LR/k;-><init>(LR/l;LR/z;Lo/Y;)V

    .line 234
    .line 235
    .line 236
    invoke-interface {v7, v8}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 237
    .line 238
    .line 239
    goto :goto_2

    .line 240
    :cond_7
    :goto_3
    iget v0, v2, LR/r;->d:I

    .line 241
    .line 242
    if-eq v0, v6, :cond_8

    .line 243
    .line 244
    goto :goto_4

    .line 245
    :cond_8
    const/4 v10, 0x0

    .line 246
    :goto_4
    iput v6, v2, LR/r;->d:I

    .line 247
    .line 248
    iget-object v0, v2, LR/r;->k:Lr/q;

    .line 249
    .line 250
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 251
    .line 252
    .line 253
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 254
    .line 255
    .line 256
    move-result-wide v3

    .line 257
    invoke-static {v3, v4}, Lr/w;->J(J)J

    .line 258
    .line 259
    .line 260
    move-result-wide v3

    .line 261
    iput-wide v3, v2, LR/r;->f:J

    .line 262
    .line 263
    if-eqz v10, :cond_9

    .line 264
    .line 265
    iget-object v0, v1, LR/p;->l:Landroid/util/Pair;

    .line 266
    .line 267
    if-eqz v0, :cond_9

    .line 268
    .line 269
    iget-object v0, v1, LR/p;->h:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 270
    .line 271
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 276
    .line 277
    .line 278
    move-result v2

    .line 279
    if-eqz v2, :cond_9

    .line 280
    .line 281
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    check-cast v2, LR/l;

    .line 286
    .line 287
    iget-object v3, v2, LR/l;->l:LR/z;

    .line 288
    .line 289
    iget-object v4, v2, LR/l;->m:Ljava/util/concurrent/Executor;

    .line 290
    .line 291
    new-instance v5, LR/k;

    .line 292
    .line 293
    const/4 v6, 0x1

    .line 294
    invoke-direct {v5, v2, v3, v6}, LR/k;-><init>(LR/l;LR/z;I)V

    .line 295
    .line 296
    .line 297
    invoke-interface {v4, v5}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 298
    .line 299
    .line 300
    goto :goto_5

    .line 301
    :cond_9
    iget-object v0, v1, LR/p;->j:Lv/B;

    .line 302
    .line 303
    if-eqz v0, :cond_b

    .line 304
    .line 305
    iget-object v0, v1, LR/p;->i:Lo/n;

    .line 306
    .line 307
    if-nez v0, :cond_a

    .line 308
    .line 309
    new-instance v0, Lo/m;

    .line 310
    .line 311
    invoke-direct {v0}, Lo/m;-><init>()V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v0}, Lo/m;->a()Lo/n;

    .line 315
    .line 316
    .line 317
    :cond_a
    iget-object v0, v1, LR/p;->j:Lv/B;

    .line 318
    .line 319
    iget-object v1, v1, LR/p;->g:Lr/q;

    .line 320
    .line 321
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 322
    .line 323
    .line 324
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 325
    .line 326
    .line 327
    invoke-virtual {v0}, Lv/B;->d()V

    .line 328
    .line 329
    .line 330
    :cond_b
    invoke-static {v9}, Lr/k;->h(Ljava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    throw v9

    .line 334
    :cond_c
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 335
    .line 336
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 337
    .line 338
    .line 339
    throw v0
.end method
