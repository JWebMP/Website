async function showBadge() {
    const container = document.getElementById('fragment');
    try {
        const guest = await TeaVM.wasmGC.load('/fixture.wasm', {
            installImports(imports) {
                imports.guicedHost = { start: () => -1 };
            }
        });
        guest.exports.main([]);
        container.innerHTML = guest.exports.renderBadge('Tea & <leaf>', true);
    } catch (error) {
        container.textContent = 'The WebAssembly renderer could not load. Check that your browser supports Wasm GC and reload the page.';
        console.error(error);
    }
}
showBadge();
