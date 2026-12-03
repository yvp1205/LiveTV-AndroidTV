.class public final Lx/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:Lx/b;

.field public static final d:LS0/Z;

.field public static final e:LS0/e0;


# instance fields
.field public final a:Landroid/util/SparseArray;

.field public final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lx/b;

    .line 2
    .line 3
    sget-object v1, Lx/a;->d:Lx/a;

    .line 4
    .line 5
    invoke-static {v1}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Lx/b;-><init>(LS0/Z;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lx/b;->c:Lx/b;

    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x5

    .line 20
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const/4 v2, 0x6

    .line 25
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    filled-new-array {v0, v1, v2}, [Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v3, 0x3

    .line 34
    invoke-static {v3, v0}, LS0/r;->b(I[Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v3, v0}, LS0/I;->h(I[Ljava/lang/Object;)LS0/Z;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lx/b;->d:LS0/Z;

    .line 42
    .line 43
    new-instance v0, LH/p;

    .line 44
    .line 45
    const/4 v3, 0x4

    .line 46
    invoke-direct {v0, v3}, LH/p;-><init>(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1, v2}, LH/p;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    const/16 v1, 0x11

    .line 53
    .line 54
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v0, v1, v2}, LH/p;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    const/4 v1, 0x7

    .line 62
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v0, v1, v2}, LH/p;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    const/16 v1, 0x1e

    .line 70
    .line 71
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const/16 v3, 0xa

    .line 76
    .line 77
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-virtual {v0, v1, v3}, LH/p;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    const/16 v1, 0x12

    .line 85
    .line 86
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v0, v1, v2}, LH/p;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    const/16 v1, 0x8

    .line 94
    .line 95
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v0, v2, v1}, LH/p;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v1, v1}, LH/p;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    const/16 v2, 0xe

    .line 106
    .line 107
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-virtual {v0, v2, v1}, LH/p;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0}, LH/p;->b()LS0/e0;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    sput-object v0, Lx/b;->e:LS0/e0;

    .line 119
    .line 120
    return-void
.end method

.method public constructor <init>(LS0/Z;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/util/SparseArray;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lx/b;->a:Landroid/util/SparseArray;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    move v1, v0

    .line 13
    :goto_0
    iget v2, p1, LS0/Z;->m:I

    .line 14
    .line 15
    if-ge v1, v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1, v1}, LS0/Z;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lx/a;

    .line 22
    .line 23
    iget-object v3, p0, Lx/b;->a:Landroid/util/SparseArray;

    .line 24
    .line 25
    iget v4, v2, Lx/a;->a:I

    .line 26
    .line 27
    invoke-virtual {v3, v4, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move p1, v0

    .line 34
    :goto_1
    iget-object v1, p0, Lx/b;->a:Landroid/util/SparseArray;

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-ge v0, v1, :cond_1

    .line 41
    .line 42
    iget-object v1, p0, Lx/b;->a:Landroid/util/SparseArray;

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Lx/a;

    .line 49
    .line 50
    iget v1, v1, Lx/a;->b:I

    .line 51
    .line 52
    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    add-int/lit8 v0, v0, 0x1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    iput p1, p0, Lx/b;->b:I

    .line 60
    .line 61
    return-void
.end method

.method public static a(I[I)LS0/Z;
    .locals 4

    .line 1
    invoke-static {}, LS0/I;->i()LS0/F;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    new-array p1, v1, [I

    .line 9
    .line 10
    :cond_0
    :goto_0
    array-length v2, p1

    .line 11
    if-ge v1, v2, :cond_1

    .line 12
    .line 13
    aget v2, p1, v1

    .line 14
    .line 15
    new-instance v3, Lx/a;

    .line 16
    .line 17
    invoke-direct {v3, v2, p0}, Lx/a;-><init>(II)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v3}, LS0/C;->a(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-virtual {v0}, LS0/F;->f()LS0/Z;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public static b(Landroid/content/Context;Landroid/content/Intent;Lo/c;Le1/b;)Lx/b;
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    const-string v3, "audio"

    .line 9
    .line 10
    move-object/from16 v4, p0

    .line 11
    .line 12
    invoke-virtual {v4, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    check-cast v3, Landroid/media/AudioManager;

    .line 20
    .line 21
    const/16 v5, 0x21

    .line 22
    .line 23
    const/4 v6, 0x0

    .line 24
    if-eqz p3, :cond_0

    .line 25
    .line 26
    move-object/from16 v8, p3

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    sget v7, Lr/w;->a:I

    .line 30
    .line 31
    const/4 v8, 0x0

    .line 32
    if-lt v7, v5, :cond_2

    .line 33
    .line 34
    :try_start_0
    invoke-virtual/range {p2 .. p2}, Lo/c;->a()Le1/b;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    iget-object v7, v7, Le1/b;->k:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v7, Landroid/media/AudioAttributes;

    .line 41
    .line 42
    invoke-static {v3, v7}, La1/b;->g(Landroid/media/AudioManager;Landroid/media/AudioAttributes;)Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v7
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result v9

    .line 50
    if-eqz v9, :cond_1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    new-instance v8, Le1/b;

    .line 54
    .line 55
    invoke-interface {v7, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    check-cast v7, Landroid/media/AudioDeviceInfo;

    .line 60
    .line 61
    const/16 v9, 0x1c

    .line 62
    .line 63
    invoke-direct {v8, v7, v9}, Le1/b;-><init>(Ljava/lang/Object;I)V

    .line 64
    .line 65
    .line 66
    :catch_0
    :cond_2
    :goto_0
    sget v7, Lr/w;->a:I

    .line 67
    .line 68
    const-string v9, "android.hardware.type.automotive"

    .line 69
    .line 70
    const/16 v10, 0x17

    .line 71
    .line 72
    sget-object v11, Lx/b;->e:LS0/e0;

    .line 73
    .line 74
    const/16 v12, 0xc

    .line 75
    .line 76
    const/4 v13, 0x1

    .line 77
    if-lt v7, v5, :cond_9

    .line 78
    .line 79
    invoke-static {v4}, Lr/w;->I(Landroid/content/Context;)Z

    .line 80
    .line 81
    .line 82
    move-result v14

    .line 83
    if-nez v14, :cond_3

    .line 84
    .line 85
    if-lt v7, v10, :cond_9

    .line 86
    .line 87
    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 88
    .line 89
    .line 90
    move-result-object v14

    .line 91
    invoke-virtual {v14, v9}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 92
    .line 93
    .line 94
    move-result v14

    .line 95
    if-eqz v14, :cond_9

    .line 96
    .line 97
    :cond_3
    invoke-virtual/range {p2 .. p2}, Lo/c;->a()Le1/b;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iget-object v0, v0, Le1/b;->k:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v0, Landroid/media/AudioAttributes;

    .line 104
    .line 105
    invoke-static {v3, v0}, La1/b;->p(Landroid/media/AudioManager;Landroid/media/AudioAttributes;)Ljava/util/List;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    new-instance v1, Lx/b;

    .line 110
    .line 111
    new-instance v3, Ljava/util/HashMap;

    .line 112
    .line 113
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 114
    .line 115
    .line 116
    new-instance v4, Ljava/util/HashSet;

    .line 117
    .line 118
    filled-new-array {v12}, [I

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    invoke-static {v5}, La/a;->a([I)Ljava/util/List;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    invoke-direct {v4, v5}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v3, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    if-ge v6, v2, :cond_7

    .line 137
    .line 138
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    invoke-static {v2}, Lw/g;->c(Ljava/lang/Object;)Landroid/media/AudioProfile;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-static {v2}, Lw/g;->b(Landroid/media/AudioProfile;)I

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    if-ne v4, v13, :cond_4

    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_4
    invoke-static {v2}, Lw/g;->t(Landroid/media/AudioProfile;)I

    .line 154
    .line 155
    .line 156
    move-result v4

    .line 157
    invoke-static {v4}, Lr/w;->F(I)Z

    .line 158
    .line 159
    .line 160
    move-result v5

    .line 161
    if-nez v5, :cond_5

    .line 162
    .line 163
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    invoke-virtual {v11, v5}, LS0/e0;->containsKey(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v5

    .line 171
    if-nez v5, :cond_5

    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_5
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    invoke-virtual {v3, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v5

    .line 182
    if-eqz v5, :cond_6

    .line 183
    .line 184
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    check-cast v4, Ljava/util/Set;

    .line 193
    .line 194
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 195
    .line 196
    .line 197
    invoke-static {v2}, Lw/g;->s(Landroid/media/AudioProfile;)[I

    .line 198
    .line 199
    .line 200
    move-result-object v2

    .line 201
    invoke-static {v2}, La/a;->a([I)Ljava/util/List;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    invoke-interface {v4, v2}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 206
    .line 207
    .line 208
    goto :goto_2

    .line 209
    :cond_6
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    new-instance v5, Ljava/util/HashSet;

    .line 214
    .line 215
    invoke-static {v2}, Lw/g;->s(Landroid/media/AudioProfile;)[I

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    invoke-static {v2}, La/a;->a([I)Ljava/util/List;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    invoke-direct {v5, v2}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v3, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    :goto_2
    add-int/lit8 v6, v6, 0x1

    .line 230
    .line 231
    goto :goto_1

    .line 232
    :cond_7
    invoke-static {}, LS0/I;->i()LS0/F;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    invoke-virtual {v3}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 245
    .line 246
    .line 247
    move-result v3

    .line 248
    if-eqz v3, :cond_8

    .line 249
    .line 250
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v3

    .line 254
    check-cast v3, Ljava/util/Map$Entry;

    .line 255
    .line 256
    new-instance v4, Lx/a;

    .line 257
    .line 258
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v5

    .line 262
    check-cast v5, Ljava/lang/Integer;

    .line 263
    .line 264
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 265
    .line 266
    .line 267
    move-result v5

    .line 268
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    check-cast v3, Ljava/util/Set;

    .line 273
    .line 274
    invoke-direct {v4, v5, v3}, Lx/a;-><init>(ILjava/util/Set;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v0, v4}, LS0/C;->a(Ljava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    goto :goto_3

    .line 281
    :cond_8
    invoke-virtual {v0}, LS0/F;->f()LS0/Z;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    invoke-direct {v1, v0}, Lx/b;-><init>(LS0/Z;)V

    .line 286
    .line 287
    .line 288
    return-object v1

    .line 289
    :cond_9
    const/4 v14, 0x4

    .line 290
    if-lt v7, v10, :cond_e

    .line 291
    .line 292
    if-nez v8, :cond_a

    .line 293
    .line 294
    invoke-virtual {v3, v1}, Landroid/media/AudioManager;->getDevices(I)[Landroid/media/AudioDeviceInfo;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    goto :goto_4

    .line 299
    :cond_a
    new-array v3, v13, [Landroid/media/AudioDeviceInfo;

    .line 300
    .line 301
    iget-object v8, v8, Le1/b;->k:Ljava/lang/Object;

    .line 302
    .line 303
    check-cast v8, Landroid/media/AudioDeviceInfo;

    .line 304
    .line 305
    aput-object v8, v3, v6

    .line 306
    .line 307
    :goto_4
    new-instance v8, LS0/L;

    .line 308
    .line 309
    invoke-direct {v8, v14}, LS0/C;-><init>(I)V

    .line 310
    .line 311
    .line 312
    const/16 v15, 0x8

    .line 313
    .line 314
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 315
    .line 316
    .line 317
    move-result-object v15

    .line 318
    const/16 v16, 0x7

    .line 319
    .line 320
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 321
    .line 322
    .line 323
    move-result-object v13

    .line 324
    filled-new-array {v15, v13}, [Ljava/lang/Integer;

    .line 325
    .line 326
    .line 327
    move-result-object v13

    .line 328
    invoke-static {v1, v13}, LS0/r;->b(I[Ljava/lang/Object;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v8, v1}, LS0/C;->d(I)V

    .line 332
    .line 333
    .line 334
    iget-object v15, v8, LS0/C;->a:[Ljava/lang/Object;

    .line 335
    .line 336
    iget v12, v8, LS0/C;->b:I

    .line 337
    .line 338
    invoke-static {v13, v6, v15, v12, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 339
    .line 340
    .line 341
    iget v12, v8, LS0/C;->b:I

    .line 342
    .line 343
    add-int/2addr v12, v1

    .line 344
    iput v12, v8, LS0/C;->b:I

    .line 345
    .line 346
    const/16 v12, 0x1f

    .line 347
    .line 348
    if-lt v7, v12, :cond_b

    .line 349
    .line 350
    const/16 v12, 0x1a

    .line 351
    .line 352
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 353
    .line 354
    .line 355
    move-result-object v12

    .line 356
    const/16 v13, 0x1b

    .line 357
    .line 358
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 359
    .line 360
    .line 361
    move-result-object v13

    .line 362
    filled-new-array {v12, v13}, [Ljava/lang/Integer;

    .line 363
    .line 364
    .line 365
    move-result-object v12

    .line 366
    invoke-static {v1, v12}, LS0/r;->b(I[Ljava/lang/Object;)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v8, v1}, LS0/C;->d(I)V

    .line 370
    .line 371
    .line 372
    iget-object v13, v8, LS0/C;->a:[Ljava/lang/Object;

    .line 373
    .line 374
    iget v15, v8, LS0/C;->b:I

    .line 375
    .line 376
    invoke-static {v12, v6, v13, v15, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 377
    .line 378
    .line 379
    iget v12, v8, LS0/C;->b:I

    .line 380
    .line 381
    add-int/2addr v12, v1

    .line 382
    iput v12, v8, LS0/C;->b:I

    .line 383
    .line 384
    :cond_b
    if-lt v7, v5, :cond_c

    .line 385
    .line 386
    const/16 v1, 0x1e

    .line 387
    .line 388
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 389
    .line 390
    .line 391
    move-result-object v1

    .line 392
    invoke-virtual {v8, v1}, LS0/C;->a(Ljava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    :cond_c
    invoke-virtual {v8}, LS0/L;->f()LS0/M;

    .line 396
    .line 397
    .line 398
    move-result-object v1

    .line 399
    array-length v5, v3

    .line 400
    move v7, v6

    .line 401
    :goto_5
    if-ge v7, v5, :cond_e

    .line 402
    .line 403
    aget-object v8, v3, v7

    .line 404
    .line 405
    invoke-virtual {v8}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 406
    .line 407
    .line 408
    move-result v8

    .line 409
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 410
    .line 411
    .line 412
    move-result-object v8

    .line 413
    invoke-virtual {v1, v8}, LS0/D;->contains(Ljava/lang/Object;)Z

    .line 414
    .line 415
    .line 416
    move-result v8

    .line 417
    if-eqz v8, :cond_d

    .line 418
    .line 419
    sget-object v0, Lx/b;->c:Lx/b;

    .line 420
    .line 421
    return-object v0

    .line 422
    :cond_d
    add-int/lit8 v7, v7, 0x1

    .line 423
    .line 424
    goto :goto_5

    .line 425
    :cond_e
    new-instance v1, LS0/L;

    .line 426
    .line 427
    invoke-direct {v1, v14}, LS0/C;-><init>(I)V

    .line 428
    .line 429
    .line 430
    invoke-virtual {v1, v2}, LS0/C;->a(Ljava/lang/Object;)V

    .line 431
    .line 432
    .line 433
    sget v3, Lr/w;->a:I

    .line 434
    .line 435
    const/16 v5, 0x1d

    .line 436
    .line 437
    const/16 v7, 0xa

    .line 438
    .line 439
    if-lt v3, v5, :cond_13

    .line 440
    .line 441
    invoke-static {v4}, Lr/w;->I(Landroid/content/Context;)Z

    .line 442
    .line 443
    .line 444
    move-result v5

    .line 445
    if-nez v5, :cond_f

    .line 446
    .line 447
    if-lt v3, v10, :cond_13

    .line 448
    .line 449
    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 450
    .line 451
    .line 452
    move-result-object v3

    .line 453
    invoke-virtual {v3, v9}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 454
    .line 455
    .line 456
    move-result v3

    .line 457
    if-eqz v3, :cond_13

    .line 458
    .line 459
    :cond_f
    invoke-static {}, LS0/I;->i()LS0/F;

    .line 460
    .line 461
    .line 462
    move-result-object v0

    .line 463
    invoke-virtual {v11}, LS0/e0;->d()LS0/M;

    .line 464
    .line 465
    .line 466
    move-result-object v3

    .line 467
    invoke-virtual {v3}, LS0/D;->g()LS0/n0;

    .line 468
    .line 469
    .line 470
    move-result-object v3

    .line 471
    :cond_10
    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 472
    .line 473
    .line 474
    move-result v4

    .line 475
    if-eqz v4, :cond_12

    .line 476
    .line 477
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 478
    .line 479
    .line 480
    move-result-object v4

    .line 481
    check-cast v4, Ljava/lang/Integer;

    .line 482
    .line 483
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 484
    .line 485
    .line 486
    move-result v5

    .line 487
    sget v6, Lr/w;->a:I

    .line 488
    .line 489
    invoke-static {v5}, Lr/w;->o(I)I

    .line 490
    .line 491
    .line 492
    move-result v8

    .line 493
    if-ge v6, v8, :cond_11

    .line 494
    .line 495
    goto :goto_6

    .line 496
    :cond_11
    new-instance v6, Landroid/media/AudioFormat$Builder;

    .line 497
    .line 498
    invoke-direct {v6}, Landroid/media/AudioFormat$Builder;-><init>()V

    .line 499
    .line 500
    .line 501
    const/16 v8, 0xc

    .line 502
    .line 503
    invoke-virtual {v6, v8}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 504
    .line 505
    .line 506
    move-result-object v6

    .line 507
    invoke-virtual {v6, v5}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 508
    .line 509
    .line 510
    move-result-object v5

    .line 511
    const v6, 0xbb80

    .line 512
    .line 513
    .line 514
    invoke-virtual {v5, v6}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 515
    .line 516
    .line 517
    move-result-object v5

    .line 518
    invoke-virtual {v5}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 519
    .line 520
    .line 521
    move-result-object v5

    .line 522
    invoke-virtual/range {p2 .. p2}, Lo/c;->a()Le1/b;

    .line 523
    .line 524
    .line 525
    move-result-object v6

    .line 526
    iget-object v6, v6, Le1/b;->k:Ljava/lang/Object;

    .line 527
    .line 528
    check-cast v6, Landroid/media/AudioAttributes;

    .line 529
    .line 530
    invoke-static {v5, v6}, Lio/flutter/plugin/platform/o;->r(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;)Z

    .line 531
    .line 532
    .line 533
    move-result v5

    .line 534
    if-eqz v5, :cond_10

    .line 535
    .line 536
    invoke-virtual {v0, v4}, LS0/C;->a(Ljava/lang/Object;)V

    .line 537
    .line 538
    .line 539
    goto :goto_6

    .line 540
    :cond_12
    invoke-virtual {v0, v2}, LS0/C;->a(Ljava/lang/Object;)V

    .line 541
    .line 542
    .line 543
    invoke-virtual {v0}, LS0/F;->f()LS0/Z;

    .line 544
    .line 545
    .line 546
    move-result-object v0

    .line 547
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 548
    .line 549
    .line 550
    invoke-virtual {v1, v0}, LS0/C;->c(Ljava/lang/Iterable;)V

    .line 551
    .line 552
    .line 553
    new-instance v0, Lx/b;

    .line 554
    .line 555
    invoke-virtual {v1}, LS0/L;->f()LS0/M;

    .line 556
    .line 557
    .line 558
    move-result-object v1

    .line 559
    invoke-static {v1}, La/a;->R(Ljava/util/Collection;)[I

    .line 560
    .line 561
    .line 562
    move-result-object v1

    .line 563
    invoke-static {v7, v1}, Lx/b;->a(I[I)LS0/Z;

    .line 564
    .line 565
    .line 566
    move-result-object v1

    .line 567
    invoke-direct {v0, v1}, Lx/b;-><init>(LS0/Z;)V

    .line 568
    .line 569
    .line 570
    return-object v0

    .line 571
    :cond_13
    invoke-virtual {v4}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 572
    .line 573
    .line 574
    move-result-object v2

    .line 575
    const-string v3, "use_external_surround_sound_flag"

    .line 576
    .line 577
    invoke-static {v2, v3, v6}, Landroid/provider/Settings$Global;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    .line 578
    .line 579
    .line 580
    move-result v3

    .line 581
    const/4 v4, 0x1

    .line 582
    if-ne v3, v4, :cond_14

    .line 583
    .line 584
    const/4 v4, 0x1

    .line 585
    goto :goto_7

    .line 586
    :cond_14
    move v4, v6

    .line 587
    :goto_7
    if-nez v4, :cond_16

    .line 588
    .line 589
    sget-object v3, Lr/w;->c:Ljava/lang/String;

    .line 590
    .line 591
    const-string v5, "Amazon"

    .line 592
    .line 593
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 594
    .line 595
    .line 596
    move-result v5

    .line 597
    if-nez v5, :cond_16

    .line 598
    .line 599
    const-string v5, "Xiaomi"

    .line 600
    .line 601
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 602
    .line 603
    .line 604
    move-result v3

    .line 605
    if-eqz v3, :cond_15

    .line 606
    .line 607
    goto :goto_8

    .line 608
    :cond_15
    const/4 v3, 0x1

    .line 609
    goto :goto_9

    .line 610
    :cond_16
    :goto_8
    const-string v3, "external_surround_sound_enabled"

    .line 611
    .line 612
    invoke-static {v2, v3, v6}, Landroid/provider/Settings$Global;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    .line 613
    .line 614
    .line 615
    move-result v2

    .line 616
    const/4 v3, 0x1

    .line 617
    if-ne v2, v3, :cond_17

    .line 618
    .line 619
    sget-object v2, Lx/b;->d:LS0/Z;

    .line 620
    .line 621
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 622
    .line 623
    .line 624
    invoke-virtual {v1, v2}, LS0/C;->c(Ljava/lang/Iterable;)V

    .line 625
    .line 626
    .line 627
    :cond_17
    :goto_9
    if-eqz v0, :cond_19

    .line 628
    .line 629
    if-nez v4, :cond_19

    .line 630
    .line 631
    const-string v2, "android.media.extra.AUDIO_PLUG_STATE"

    .line 632
    .line 633
    invoke-virtual {v0, v2, v6}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 634
    .line 635
    .line 636
    move-result v2

    .line 637
    if-ne v2, v3, :cond_19

    .line 638
    .line 639
    const-string v2, "android.media.extra.ENCODINGS"

    .line 640
    .line 641
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getIntArrayExtra(Ljava/lang/String;)[I

    .line 642
    .line 643
    .line 644
    move-result-object v2

    .line 645
    if-eqz v2, :cond_18

    .line 646
    .line 647
    invoke-static {v2}, La/a;->a([I)Ljava/util/List;

    .line 648
    .line 649
    .line 650
    move-result-object v2

    .line 651
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 652
    .line 653
    .line 654
    invoke-virtual {v1, v2}, LS0/C;->c(Ljava/lang/Iterable;)V

    .line 655
    .line 656
    .line 657
    :cond_18
    new-instance v2, Lx/b;

    .line 658
    .line 659
    invoke-virtual {v1}, LS0/L;->f()LS0/M;

    .line 660
    .line 661
    .line 662
    move-result-object v1

    .line 663
    invoke-static {v1}, La/a;->R(Ljava/util/Collection;)[I

    .line 664
    .line 665
    .line 666
    move-result-object v1

    .line 667
    const-string v3, "android.media.extra.MAX_CHANNEL_COUNT"

    .line 668
    .line 669
    invoke-virtual {v0, v3, v7}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 670
    .line 671
    .line 672
    move-result v0

    .line 673
    invoke-static {v0, v1}, Lx/b;->a(I[I)LS0/Z;

    .line 674
    .line 675
    .line 676
    move-result-object v0

    .line 677
    invoke-direct {v2, v0}, Lx/b;-><init>(LS0/Z;)V

    .line 678
    .line 679
    .line 680
    return-object v2

    .line 681
    :cond_19
    new-instance v0, Lx/b;

    .line 682
    .line 683
    invoke-virtual {v1}, LS0/L;->f()LS0/M;

    .line 684
    .line 685
    .line 686
    move-result-object v1

    .line 687
    invoke-static {v1}, La/a;->R(Ljava/util/Collection;)[I

    .line 688
    .line 689
    .line 690
    move-result-object v1

    .line 691
    invoke-static {v7, v1}, Lx/b;->a(I[I)LS0/Z;

    .line 692
    .line 693
    .line 694
    move-result-object v1

    .line 695
    invoke-direct {v0, v1}, Lx/b;-><init>(LS0/Z;)V

    .line 696
    .line 697
    .line 698
    return-object v0
.end method

.method public static c(Landroid/content/Context;Lo/c;Le1/b;)Lx/b;
    .locals 2

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    const-string v1, "android.media.action.HDMI_AUDIO_PLUG"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p0, v1, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {p0, v0, p1, p2}, Lx/b;->b(Landroid/content/Context;Landroid/content/Intent;Lo/c;Le1/b;)Lx/b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public final d(Lo/c;Lo/n;)Landroid/util/Pair;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    iget-object v2, v1, Lo/n;->n:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v3, v1, Lo/n;->k:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v2, v3}, Lo/C;->c(Ljava/lang/String;Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    sget-object v4, Lx/b;->e:LS0/e0;

    .line 21
    .line 22
    invoke-virtual {v4, v3}, LS0/e0;->containsKey(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    goto/16 :goto_8

    .line 29
    .line 30
    :cond_0
    const/4 v3, 0x7

    .line 31
    const/4 v5, 0x6

    .line 32
    const/16 v6, 0x8

    .line 33
    .line 34
    const/16 v7, 0x12

    .line 35
    .line 36
    if-ne v2, v7, :cond_1

    .line 37
    .line 38
    invoke-virtual {v0, v7}, Lx/b;->e(I)Z

    .line 39
    .line 40
    .line 41
    move-result v8

    .line 42
    if-nez v8, :cond_1

    .line 43
    .line 44
    move v2, v5

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    if-ne v2, v6, :cond_2

    .line 47
    .line 48
    invoke-virtual {v0, v6}, Lx/b;->e(I)Z

    .line 49
    .line 50
    .line 51
    move-result v8

    .line 52
    if-eqz v8, :cond_3

    .line 53
    .line 54
    :cond_2
    const/16 v8, 0x1e

    .line 55
    .line 56
    if-ne v2, v8, :cond_4

    .line 57
    .line 58
    invoke-virtual {v0, v8}, Lx/b;->e(I)Z

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    if-nez v8, :cond_4

    .line 63
    .line 64
    :cond_3
    move v2, v3

    .line 65
    :cond_4
    :goto_0
    invoke-virtual {v0, v2}, Lx/b;->e(I)Z

    .line 66
    .line 67
    .line 68
    move-result v8

    .line 69
    if-nez v8, :cond_5

    .line 70
    .line 71
    goto/16 :goto_8

    .line 72
    .line 73
    :cond_5
    iget-object v8, v0, Lx/b;->a:Landroid/util/SparseArray;

    .line 74
    .line 75
    invoke-virtual {v8, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v8

    .line 79
    check-cast v8, Lx/a;

    .line 80
    .line 81
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    iget v9, v8, Lx/a;->b:I

    .line 85
    .line 86
    iget-object v10, v8, Lx/a;->c:LS0/M;

    .line 87
    .line 88
    iget v11, v1, Lo/n;->C:I

    .line 89
    .line 90
    const/4 v12, 0x1

    .line 91
    const/4 v13, 0x0

    .line 92
    const/16 v14, 0xa

    .line 93
    .line 94
    const/4 v15, -0x1

    .line 95
    if-eq v11, v15, :cond_b

    .line 96
    .line 97
    if-ne v2, v7, :cond_6

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_6
    iget-object v1, v1, Lo/n;->n:Ljava/lang/String;

    .line 101
    .line 102
    const-string v4, "audio/vnd.dts.uhd;profile=p2"

    .line 103
    .line 104
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-eqz v1, :cond_7

    .line 109
    .line 110
    sget v1, Lr/w;->a:I

    .line 111
    .line 112
    const/16 v4, 0x21

    .line 113
    .line 114
    if-ge v1, v4, :cond_7

    .line 115
    .line 116
    if-le v11, v14, :cond_13

    .line 117
    .line 118
    goto/16 :goto_8

    .line 119
    .line 120
    :cond_7
    if-nez v10, :cond_8

    .line 121
    .line 122
    if-gt v11, v9, :cond_a

    .line 123
    .line 124
    move v13, v12

    .line 125
    goto :goto_1

    .line 126
    :cond_8
    invoke-static {v11}, Lr/w;->q(I)I

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    if-nez v1, :cond_9

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_9
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-virtual {v10, v1}, LS0/D;->contains(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v13

    .line 141
    :cond_a
    :goto_1
    if-nez v13, :cond_13

    .line 142
    .line 143
    goto/16 :goto_8

    .line 144
    .line 145
    :cond_b
    :goto_2
    iget v1, v1, Lo/n;->D:I

    .line 146
    .line 147
    if-eq v1, v15, :cond_c

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_c
    const v1, 0xbb80

    .line 151
    .line 152
    .line 153
    :goto_3
    iget v7, v8, Lx/a;->a:I

    .line 154
    .line 155
    if-eqz v10, :cond_d

    .line 156
    .line 157
    goto :goto_6

    .line 158
    :cond_d
    sget v8, Lr/w;->a:I

    .line 159
    .line 160
    const/16 v9, 0x1d

    .line 161
    .line 162
    if-lt v8, v9, :cond_11

    .line 163
    .line 164
    move v9, v14

    .line 165
    :goto_4
    if-lez v9, :cond_10

    .line 166
    .line 167
    invoke-static {v9}, Lr/w;->q(I)I

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    if-nez v4, :cond_e

    .line 172
    .line 173
    goto :goto_5

    .line 174
    :cond_e
    new-instance v8, Landroid/media/AudioFormat$Builder;

    .line 175
    .line 176
    invoke-direct {v8}, Landroid/media/AudioFormat$Builder;-><init>()V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v8, v7}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 180
    .line 181
    .line 182
    move-result-object v8

    .line 183
    invoke-virtual {v8, v1}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 184
    .line 185
    .line 186
    move-result-object v8

    .line 187
    invoke-virtual {v8, v4}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 188
    .line 189
    .line 190
    move-result-object v4

    .line 191
    invoke-virtual {v4}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    invoke-virtual/range {p1 .. p1}, Lo/c;->a()Le1/b;

    .line 196
    .line 197
    .line 198
    move-result-object v8

    .line 199
    iget-object v8, v8, Le1/b;->k:Ljava/lang/Object;

    .line 200
    .line 201
    check-cast v8, Landroid/media/AudioAttributes;

    .line 202
    .line 203
    invoke-static {v4, v8}, Lio/flutter/plugin/platform/o;->r(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;)Z

    .line 204
    .line 205
    .line 206
    move-result v4

    .line 207
    if-eqz v4, :cond_f

    .line 208
    .line 209
    goto :goto_6

    .line 210
    :cond_f
    :goto_5
    add-int/lit8 v9, v9, -0x1

    .line 211
    .line 212
    goto :goto_4

    .line 213
    :cond_10
    move v9, v13

    .line 214
    goto :goto_6

    .line 215
    :cond_11
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 220
    .line 221
    .line 222
    move-result-object v7

    .line 223
    invoke-virtual {v4, v1}, LS0/e0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    if-eqz v1, :cond_12

    .line 228
    .line 229
    move-object v7, v1

    .line 230
    :cond_12
    check-cast v7, Ljava/lang/Integer;

    .line 231
    .line 232
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 233
    .line 234
    .line 235
    move-result v9

    .line 236
    :goto_6
    move v11, v9

    .line 237
    :cond_13
    sget v1, Lr/w;->a:I

    .line 238
    .line 239
    const/16 v4, 0x1c

    .line 240
    .line 241
    if-gt v1, v4, :cond_15

    .line 242
    .line 243
    if-ne v11, v3, :cond_14

    .line 244
    .line 245
    move v5, v6

    .line 246
    goto :goto_7

    .line 247
    :cond_14
    const/4 v3, 0x3

    .line 248
    if-eq v11, v3, :cond_16

    .line 249
    .line 250
    const/4 v3, 0x4

    .line 251
    if-eq v11, v3, :cond_16

    .line 252
    .line 253
    const/4 v3, 0x5

    .line 254
    if-ne v11, v3, :cond_15

    .line 255
    .line 256
    goto :goto_7

    .line 257
    :cond_15
    move v5, v11

    .line 258
    :cond_16
    :goto_7
    const/16 v3, 0x1a

    .line 259
    .line 260
    if-gt v1, v3, :cond_17

    .line 261
    .line 262
    const-string v1, "fugu"

    .line 263
    .line 264
    sget-object v3, Lr/w;->b:Ljava/lang/String;

    .line 265
    .line 266
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    move-result v1

    .line 270
    if-eqz v1, :cond_17

    .line 271
    .line 272
    if-ne v5, v12, :cond_17

    .line 273
    .line 274
    const/4 v5, 0x2

    .line 275
    :cond_17
    invoke-static {v5}, Lr/w;->q(I)I

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    if-nez v1, :cond_18

    .line 280
    .line 281
    :goto_8
    const/4 v1, 0x0

    .line 282
    return-object v1

    .line 283
    :cond_18
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    invoke-static {v2, v1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 292
    .line 293
    .line 294
    move-result-object v1

    .line 295
    return-object v1
.end method

.method public final e(I)Z
    .locals 1

    .line 1
    sget v0, Lr/w;->a:I

    .line 2
    .line 3
    iget-object v0, p0, Lx/b;->a:Landroid/util/SparseArray;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->indexOfKey(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-ltz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    goto :goto_3

    .line 5
    :cond_0
    instance-of v1, p1, Lx/b;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    goto :goto_4

    .line 11
    :cond_1
    check-cast p1, Lx/b;

    .line 12
    .line 13
    iget-object v1, p1, Lx/b;->a:Landroid/util/SparseArray;

    .line 14
    .line 15
    sget v3, Lr/w;->a:I

    .line 16
    .line 17
    iget-object v3, p0, Lx/b;->a:Landroid/util/SparseArray;

    .line 18
    .line 19
    if-nez v3, :cond_4

    .line 20
    .line 21
    if-nez v1, :cond_3

    .line 22
    .line 23
    :cond_2
    move v1, v0

    .line 24
    goto :goto_2

    .line 25
    :cond_3
    :goto_0
    move v1, v2

    .line 26
    goto :goto_2

    .line 27
    :cond_4
    if-nez v1, :cond_5

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_5
    sget v4, Lr/w;->a:I

    .line 31
    .line 32
    const/16 v5, 0x1f

    .line 33
    .line 34
    if-lt v4, v5, :cond_6

    .line 35
    .line 36
    invoke-static {v3, v1}, LE/s;->v(Landroid/util/SparseArray;Landroid/util/SparseArray;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    goto :goto_2

    .line 41
    :cond_6
    invoke-virtual {v3}, Landroid/util/SparseArray;->size()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-eq v4, v5, :cond_7

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_7
    move v5, v2

    .line 53
    :goto_1
    if-ge v5, v4, :cond_2

    .line 54
    .line 55
    invoke-virtual {v3, v5}, Landroid/util/SparseArray;->keyAt(I)I

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    invoke-virtual {v3, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    invoke-virtual {v1, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-static {v7, v6}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    if-nez v6, :cond_8

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_8
    add-int/lit8 v5, v5, 0x1

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :goto_2
    if-eqz v1, :cond_9

    .line 78
    .line 79
    iget v1, p0, Lx/b;->b:I

    .line 80
    .line 81
    iget p1, p1, Lx/b;->b:I

    .line 82
    .line 83
    if-ne v1, p1, :cond_9

    .line 84
    .line 85
    :goto_3
    return v0

    .line 86
    :cond_9
    :goto_4
    return v2
.end method

.method public final hashCode()I
    .locals 5

    .line 1
    sget v0, Lr/w;->a:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    iget-object v2, p0, Lx/b;->a:Landroid/util/SparseArray;

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    invoke-static {v2}, LE/s;->b(Landroid/util/SparseArray;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    const/16 v0, 0x11

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    :goto_0
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-ge v3, v4, :cond_1

    .line 22
    .line 23
    mul-int/lit8 v0, v0, 0x1f

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Landroid/util/SparseArray;->keyAt(I)I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    add-int/2addr v4, v0

    .line 30
    mul-int/2addr v4, v1

    .line 31
    invoke-virtual {v2, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Ljava/util/Objects;->hashCode(Ljava/lang/Object;)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    add-int/2addr v0, v4

    .line 40
    add-int/lit8 v3, v3, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    :goto_1
    mul-int/2addr v0, v1

    .line 44
    iget v1, p0, Lx/b;->b:I

    .line 45
    .line 46
    add-int/2addr v0, v1

    .line 47
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "AudioCapabilities[maxChannelCount="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Lx/b;->b:I

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", audioProfiles="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lx/b;->a:Landroid/util/SparseArray;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, "]"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method
