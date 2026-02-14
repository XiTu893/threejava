/*
 * ThreeJava - Java version of three.js
 * Copyright (C) 2026 28491599@qq.com
 * Project: https://github.com/XiTu893/threejava
 */
package org.threejava.loaders;

import org.threejava.textures.Texture;

public class TextureLoader extends Loader {
    
    public TextureLoader() {
        super();
    }
    
    @Override
    public void load(String url, LoadCallback callback) {
        // Simple implementation - in a real 3D engine, this would load the texture from the URL
        // For now, we'll just create a placeholder texture
        Texture texture = new Texture();
        texture.setUrl(resolvePath(url));
        
        // Simulate loading completion
        if (callback != null) {
            callback.onLoad(texture);
        }
    }
    
    // Overloaded method for convenience
    public Texture load(String url) {
        final Texture[] result = new Texture[1];
        
        load(url, new LoadCallback() {
            @Override
            public void onLoad(Object object) {
                result[0] = (Texture) object;
            }
            
            @Override
            public void onProgress(Object xhr) {
            }
            
            @Override
            public void onError(Object error) {
            }
        });
        
        return result[0];
    }
}
