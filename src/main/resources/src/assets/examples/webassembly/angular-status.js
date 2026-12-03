function showLoadError() {
    const component = document.querySelector('guiced-fixture');
    if (component && !component.querySelector('output')) {
        component.textContent = 'The Angular example could not start. Check that your browser supports Wasm GC and reload the page.';
    }
}
window.addEventListener('unhandledrejection', showLoadError);
window.addEventListener('error', showLoadError, true);
